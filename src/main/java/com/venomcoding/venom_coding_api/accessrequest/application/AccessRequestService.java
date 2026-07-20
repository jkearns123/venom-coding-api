package com.venomcoding.venom_coding_api.accessrequest.application;

import com.venomcoding.venom_coding_api.accessrequest.domain.AccessRequest;
import com.venomcoding.venom_coding_api.accessrequest.domain.AccessRequestDocument;
import com.venomcoding.venom_coding_api.accessrequest.domain.AccessRequestStatus;
import com.venomcoding.venom_coding_api.accessrequest.repository.AccessRequestRepository;
import com.venomcoding.venom_coding_api.messaging.application.MessageService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class AccessRequestService {
    private final AccessRequestRepository accessRequestRepository;
    private final MessageService messageService;

    public AccessRequestService(AccessRequestRepository accessRequestRepository, MessageService messageService) {
        this.accessRequestRepository = accessRequestRepository;
        this.messageService = messageService;
    }

    public AccessRequest create(AccessRequest request) {
        return accessRequestRepository.save(request);
    }

    public AccessRequest createFromDto(AccessRequestCreateDTO dto,
                                       AccessRequestDocument document,
                                       UUID userPublicId) {

        AccessRequest accessRequest = new AccessRequest();
        accessRequest.setFullName(dto.fullName());
        accessRequest.setEmail(dto.email());
        accessRequest.setOrganisation(dto.organisation());
        accessRequest.setIntendedUse(dto.intendedUse());
        accessRequest.setAccessType(dto.accessType());
        accessRequest.setReason(dto.reason());
        accessRequest.setAccessStartDate(dto.accessStartDate());
        accessRequest.setAccessEndDate(dto.accessEndDate());
        accessRequest.setConfirmed(dto.confirmed());

        accessRequest.setSupportingDocument(document);
        accessRequest.setUserPublicId(userPublicId);

        AccessRequest saved = accessRequestRepository.save(accessRequest);

        messageService.dispatchAccessRequestMessage(saved, dto.email());

        // status + createdAt are set in @PrePersist
        return saved;
    }

    @Transactional(readOnly = true)
    public List<AccessRequest> findAll() {
        return accessRequestRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
    }

    @Transactional(readOnly = true)
    public AccessRequest getById(Long id) {
        return accessRequestRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "AccessRequest with id %d not found".formatted(id)
                ));
    }

    @Transactional(readOnly = true)
    public List<AccessRequest> getByUserPublicId(UUID userPublicId) {
        return accessRequestRepository.findByUserPublicIdOrderByCreatedAtDesc(userPublicId);
    }

    @Transactional(readOnly = true)
    public List<AccessRequest> getByStatus(AccessRequestStatus status) {
        return accessRequestRepository.findByStatusOrderByCreatedAtDesc(status);
    }

    @Transactional(readOnly = true)
    public List<AccessRequest> getByEmail(String email) {
        return accessRequestRepository.findByEmailIgnoreCaseOrderByCreatedAtDesc(email);
    }

    @Transactional(readOnly = true)
    public AccessRequestDocument getDocumentForRequest(Long requestId) {
        AccessRequest request = getById(requestId);
        AccessRequestDocument doc = request.getSupportingDocument();
        if (doc == null) {
            throw new EntityNotFoundException(
                    "No supporting document for AccessRequest id %d".formatted(requestId)
            );
        }
        return doc;
    }

    public AccessRequest updateStatus(Long id, AccessRequestStatus newStatus) {
        AccessRequest request = getById(id);
        request.setStatus(newStatus);
        // no explicit save() needed if inside @Transactional,
        // but we can be explicit if you prefer:
        return accessRequestRepository.save(request);
    }

    @Transactional(readOnly = true)
    public DocumentDownloadDTO getDocumentDownloadForRequest(Long requestId) {
        AccessRequest request = getById(requestId);

        AccessRequestDocument doc = request.getSupportingDocument();
        if (doc == null) {
            throw new EntityNotFoundException(
                    "No supporting document for AccessRequest id %d".formatted(requestId)
            );
        }
        byte[] bytes = doc.getData();

        String fileName = (doc.getFileName() != null && !doc.getFileName().isBlank())
                ? doc.getFileName()
                : "supporting-document";

        String contentType = (doc.getContentType() != null && !doc.getContentType().isBlank())
                ? doc.getContentType()
                : "application/octet-stream";

        long size = (doc.getSizeBytes() != null) ? doc.getSizeBytes() : bytes.length;

        return new DocumentDownloadDTO(fileName, contentType, size, bytes);
    }
}
