package com.venomcoding.venom_coding_api.messaging.application;

import com.venomcoding.venom_coding_api.accessrequest.domain.AccessRequest;
import com.venomcoding.venom_coding_api.messaging.application.dto.MessageCreateDTO;
import com.venomcoding.venom_coding_api.messaging.application.dto.UserMessageReadDTO;
import com.venomcoding.venom_coding_api.messaging.domain.Message;
import com.venomcoding.venom_coding_api.messaging.domain.MessageSeverity;
import com.venomcoding.venom_coding_api.messaging.domain.MessageType;
import com.venomcoding.venom_coding_api.messaging.domain.UserMessage;
import com.venomcoding.venom_coding_api.messaging.repository.MessageRepository;
import com.venomcoding.venom_coding_api.messaging.repository.UserMessageRepository;
import com.venomcoding.venom_coding_api.user.domain.User;
import com.venomcoding.venom_coding_api.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    private final UserMessageRepository userMessageRepository;
    private final UserRepository userRepository;

    public MessageService(MessageRepository messageRepository, UserMessageRepository userMessageRepository, UserRepository userRepository) {
        this.messageRepository = messageRepository;
        this.userMessageRepository = userMessageRepository;
        this.userRepository = userRepository;
    }



    @Transactional
    public Message createAndDispatch(MessageCreateDTO dto, String createdByEmail) {
        User createdBy = userRepository.findOneByEmailIgnoreCase(createdByEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found with email " + createdByEmail));

        Message m = new Message();
        m.setTitle(dto.getTitle());
        m.setContent(dto.getContent());
        m.setMessageType(dto.getMessageType());
        m.setSeverity(dto.getSeverity());
        m.setGlobal(dto.isGlobal());
        m.setTargetRole(dto.getTargetRole());
        m.setCreatedBy(createdBy);
        m.setCreatedAt(LocalDateTime.now());

        if (dto.getTargetUserPublicId() != null) {
            User targetUser = userRepository.findOneByPublicId(dto.getTargetUserPublicId())
                    .orElseThrow(() -> new IllegalArgumentException("Target user not found with id " + dto.getTargetUserPublicId()));
            m.setTargetUser(targetUser);
        }

        Message saved = messageRepository.save(m);

        if (saved.isGlobal()) {
            List<User> allUsers = userRepository.findAll();
            for (User u : allUsers) {
                createUserMessage(saved, u);
            }
        } else if (saved.getTargetUser() != null) {
            createUserMessage(saved, saved.getTargetUser());
        } else if (saved.getTargetRole() != null && !saved.getTargetRole().isBlank()) {
            List<User> admins = userRepository.findDistinctByAuthorities_Name(saved.getTargetRole());
            for (User u : admins) {
                createUserMessage(saved, u);
            }
        }

        return saved;
    }

    @Transactional
    public Message dispatchAccessRequestMessage(AccessRequest accessRequest, String createdByEmail){

        MessageCreateDTO dto = new MessageCreateDTO();
        dto.setTitle("New access request");
        dto.setContent("""
            A new access request has been submitted. Please review the details below:
            User Name: %s
            Email: %s
            Organisation: %s
            
            Access Details:
            Access type: %s
            Intended use: %s
            Reason for access: %s
            
            Access Period: %s %s
            
            Declaration:
            Information Confirmed Accurate: %s
            """.formatted(
                    nullSafe(accessRequest.getFullName()),
                nullSafe(accessRequest.getEmail()),
                nullSafe(accessRequest.getOrganisation()),
                nullSafe(accessRequest.getAccessType()),
                nullSafe(accessRequest.getIntendedUse()),
                nullSafe(accessRequest.getReason()),
                accessRequest.getAccessStartDate(),
                accessRequest.getAccessEndDate() != null ? "to " + accessRequest.getAccessEndDate() : "Ongoing",
                accessRequest.isConfirmed() ? "Yes" : "No"

    ));
        dto.setMessageType(MessageType.ACCESS_REQUEST);
        dto.setSeverity(MessageSeverity.INFO);
        dto.setGlobal(false);
        dto.setTargetRole("ROLE_ADMIN");
        dto.setTargetUserPublicId(null);

        Message created = createAndDispatch(dto, createdByEmail);
        created.setAccessRequestId(accessRequest.getId());

        created = messageRepository.save(created);

        return created;
    }

    private String nullSafe(String v) {
        return v == null || v.isBlank() ? "—" : v;
    }


    private void createUserMessage(Message message, User user) {
        UserMessage um = new UserMessage();
        um.setMessage(message);
        um.setUser(user);
        userMessageRepository.save(um);
    }

    @Transactional(readOnly = true)
    public List<UserMessageReadDTO> getInboxForUser(String currentUserEmail) {
        User user = userRepository.findOneByEmailIgnoreCase(currentUserEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id " + currentUserEmail));

        return userMessageRepository.findByUserAndDismissedFalseOrderByCreatedAtDesc(user).stream()
                .map(this::toReadDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public void markAsRead(Long userMessageId, String currentUserEmail) {
        User user = userRepository.findOneByEmailIgnoreCase(currentUserEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id " + currentUserEmail));

        UserMessage um = userMessageRepository.findById(userMessageId)
                .orElseThrow(() -> new IllegalArgumentException("UserMessage not found with id " + userMessageId));

        if (!um.getUser().getId().equals(user.getId())) {
            throw new IllegalArgumentException("Cannot mark messages for another user");
        }

        if (!um.isRead()) {
            um.setRead(true);
            um.setReadAt(LocalDateTime.now());
        }
    }

    @Transactional
    public void dismiss(Long userMessageId, String currentUserEmail) {
        User user = userRepository.findOneByEmailIgnoreCase(currentUserEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id " + currentUserEmail));

        UserMessage um = userMessageRepository.findById(userMessageId)
                .orElseThrow(() -> new IllegalArgumentException("UserMessage not found with id " + userMessageId));

        if (!um.getUser().getId().equals(user.getId())) {
            throw new IllegalArgumentException("Cannot dismiss messages for another user");
        }

        if (!um.isDismissed()) {
            um.setDismissed(true);
            um.setDismissedAt(LocalDateTime.now());
        }
    }

    @Transactional(readOnly = true)
    public long getUnreadCount(String currentUserEmail) {
        User user = userRepository.findOneByEmailIgnoreCase(currentUserEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id " + currentUserEmail));

        return userMessageRepository.countByUserAndReadFalseAndDismissedFalse(user);
    }

    @Transactional(readOnly = true)
    public long getUnreadMessageCount(String currentUserEmail) {
        User user = userRepository.findOneByEmailIgnoreCase(currentUserEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id " + currentUserEmail));

        return userMessageRepository.countByUserAndReadFalseAndDismissedFalseAndMessage_MessageTypeNot(user, MessageType.ALERT);
    }

    @Transactional(readOnly = true)
    public long getUnreadAlertCount(String currentUserEmail) {
        User user = userRepository.findOneByEmailIgnoreCase(currentUserEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id " + currentUserEmail));

        return userMessageRepository.countByUserAndReadFalseAndDismissedFalseAndMessage_MessageType(user, MessageType.ALERT);
    }

    @Transactional(readOnly = true)
    public List<UserMessageReadDTO> getUnreadMessagesForUser(String email) {
        User user = userRepository.findOneByEmailIgnoreCase(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found with email " + email));

        List<UserMessage> unread = userMessageRepository
                .findByUserAndReadFalseAndDismissedFalseOrderByCreatedAtDesc(user);

        return unread.stream()
                .map(this::toReadDto)
                .toList();
    }

    private UserMessageReadDTO toReadDto(UserMessage um) {
        UserMessageReadDTO dto = new UserMessageReadDTO();
        dto.setId(um.getId());
        dto.setMessageId(um.getMessage().getId());
        dto.setTitle(um.getMessage().getTitle());
        dto.setContent(um.getMessage().getContent());
        dto.setMessageType(um.getMessage().getMessageType());
        dto.setSeverity(um.getMessage().getSeverity());
        dto.setRead(um.isRead());
        dto.setDismissed(um.isDismissed());
        dto.setCreatedAt(um.getCreatedAt());
        dto.setReadAt(um.getReadAt());
        dto.setDismissedAt(um.getDismissedAt());

        dto.setAccessRequestId(um.getMessage().getAccessRequestId());

        return dto;
    }
}
