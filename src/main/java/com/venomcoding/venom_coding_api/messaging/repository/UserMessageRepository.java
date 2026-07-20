package com.venomcoding.venom_coding_api.messaging.repository;

import com.venomcoding.venom_coding_api.messaging.domain.MessageType;
import com.venomcoding.venom_coding_api.messaging.domain.UserMessage;
import com.venomcoding.venom_coding_api.user.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserMessageRepository extends JpaRepository<UserMessage, Long> {

    List<UserMessage> findByUserAndDismissedFalseOrderByCreatedAtDesc(User user);
    long countByUserAndReadFalseAndDismissedFalse(User user);
    long countByUserAndReadFalseAndDismissedFalseAndMessage_MessageTypeNot(User user, MessageType messageType);
    long countByUserAndReadFalseAndDismissedFalseAndMessage_MessageType(User user, MessageType messageType);
    List<UserMessage> findByUserAndReadFalseAndDismissedFalseOrderByCreatedAtDesc(User user);

    boolean existsByIdAndUser_Id(Long id, Long userId);

    Optional<UserMessage> findByIdAndUser_Id(Long id, Long userId);


}
