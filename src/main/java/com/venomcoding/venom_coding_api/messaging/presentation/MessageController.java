package com.venomcoding.venom_coding_api.messaging.presentation;

import com.venomcoding.venom_coding_api.infrastructure.config.SecurityUtils;
import com.venomcoding.venom_coding_api.messaging.application.MessageService;
import com.venomcoding.venom_coding_api.messaging.application.dto.MessageCreateDTO;
import com.venomcoding.venom_coding_api.messaging.application.dto.UserMessageReadDTO;
import com.venomcoding.venom_coding_api.messaging.domain.Message;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/venom/messages")
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }



    /**
     * Creates a new direct message from the currently authenticated user
     * to one or more specific recipients.
     *
     * <p>This endpoint is intended for normal system users who want to send
     * a targeted message (e.g., a review request, collaboration note,
     * or internal discussion message) to another user or small set of users.</p>
     *
     * <p><b>Who uses this:</b> Any authenticated user.</p>
     * <p><b>When it's used:</b> For private messaging or user-to-user notifications.</p>
     *
     * @param dto the message creation payload, including title, body, and optional recipient list
     * @return the created {@link Message} entity
     * @throws IllegalArgumentException if the current user cannot be resolved
     */
    // @PreAuthorize("hasAnyRole('" + SecurityUtils.ROLE_ADMIN + "')")
    @PostMapping("/send")
    public ResponseEntity<Message> create(@Valid @RequestBody MessageCreateDTO dto) {
        String currentUserEmail = SecurityUtils.getCurrentUserEmail()
                .orElseThrow(() -> new IllegalArgumentException("Current user email not found"));

        Message saved = messageService.createAndDispatch(dto, currentUserEmail);
        return ResponseEntity.ok(saved);
    }

    /**
     * Retrieves the full inbox for the currently authenticated user.
     *
     * <p>The inbox includes:</p>
     * <ul>
     *     <li>Direct messages sent specifically to the user</li>
     *     <li>System or broadcast messages visible to all users</li>
     *     <li>Unread, read, and active messages (but not dismissed)</li>
     * </ul>
     *
     * <p><b>Who uses this:</b> Any logged-in user.</p>
     * <p><b>When it's used:</b> Whenever the UI loads the user's inbox drawer or notifications panel.</p>
     *
     * @return list of {@link UserMessageReadDTO} representing the user’s inbox messages
     * @throws IllegalArgumentException if current user is not resolvable
     */
    @GetMapping("/inbox")
    public List<UserMessageReadDTO> inbox() {
        String currentUserEmail = SecurityUtils.getCurrentUserEmail()
                .orElseThrow(() -> new IllegalArgumentException("Current user email not found"));

        return messageService.getInboxForUser(currentUserEmail);
    }

    /**
     * Marks a specific message as "read" for the current user.
     *
     * <p>This does not affect other users’ copies of the same message.</p>
     *
     * <p><b>Who uses this:</b> Any authenticated user.</p>
     * <p><b>When it's used:</b> When the user opens or views a message in the UI.</p>
     *
     * @param userMessageId ID of the user-specific message record ({@code user_message.id})
     * @return empty 200 OK response on success
     * @throws IllegalArgumentException if the message does not belong to the current user
     */
    @PostMapping("/{userMessageId}/read")
    public ResponseEntity<Void> markRead(@PathVariable Long userMessageId) {
        String currentUserEmail = SecurityUtils.getCurrentUserEmail()
                .orElseThrow(() -> new IllegalArgumentException("Current user email not found"));

        messageService.markAsRead(userMessageId, currentUserEmail);
        return ResponseEntity.ok().build();
    }

    /**
     * Dismisses (hides) a specific message for the current user.
     *
     * <p>Dismissed messages no longer appear in the inbox,
     * but the underlying message remains for auditing purposes.</p>
     *
     * <p><b>Who uses this:</b> Any authenticated user.</p>
     * <p><b>When it's used:</b> For clearing notifications or removing irrelevant messages.</p>
     *
     * @param userMessageId ID of the user-specific message record ({@code user_message.id})
     * @return empty 200 OK response on success
     * @throws IllegalArgumentException if the message does not belong to the current user
     */
    @PostMapping("/{userMessageId}/dismiss")
    public ResponseEntity<Void> dismiss(@PathVariable Long userMessageId) {
        String currentUserEmail = SecurityUtils.getCurrentUserEmail()
                .orElseThrow(() -> new IllegalArgumentException("Current user email not found"));

        messageService.dismiss(userMessageId, currentUserEmail);
        return ResponseEntity.ok().build();
    }

    /**
     * Retrieves the total number of unread messages for the current user.
     *
     * <p>The UI typically displays this value as a notification badge
     * on a navigation item or message bell icon.</p>
     *
     * <p>Counts include:</p>
     * <ul>
     *     <li>Unread direct messages</li>
     *     <li>Unread system/broadcast messages</li>
     * </ul>
     *
     * <p><b>Who uses this:</b> Any authenticated user.</p>
     * <p><b>When it's used:</b> Each time the UI loads the navigation bar or refreshes notifications.</p>
     *
     * @return number of unread messages for the current user
     * @throws IllegalArgumentException if user cannot be resolved
     */
    @GetMapping("/inbox/unread-count")
    public long unreadCount() {
        String currentUserEmail = SecurityUtils.getCurrentUserEmail()
                .orElseThrow(() -> new IllegalArgumentException("Current user email not found"));

        return messageService.getUnreadCount(currentUserEmail);
    }

    @GetMapping("/inbox/unread-count-by-type")
    public ResponseEntity<Map<String, Long>>  unreadCountByType() {
        String currentUserEmail = SecurityUtils.getCurrentUserEmail()
                .orElseThrow(() -> new IllegalArgumentException("Current user email not found"));

        long messages = messageService.getUnreadMessageCount(currentUserEmail);
        long alerts = messageService.getUnreadAlertCount(currentUserEmail);

        return ResponseEntity.ok(Map.of(
                "messages", messages,
                "alerts", alerts
        ));
    }


    @GetMapping("/inbox/unread")
    public List<UserMessageReadDTO> unreadMessages() {
        String currentUserEmail = SecurityUtils.getCurrentUserEmail()
                .orElseThrow(() -> new IllegalArgumentException("Current user email not found"));

        return messageService.getUnreadMessagesForUser(currentUserEmail);
    }
}
