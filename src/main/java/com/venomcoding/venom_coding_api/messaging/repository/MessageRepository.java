package com.venomcoding.venom_coding_api.messaging.repository;

import com.venomcoding.venom_coding_api.messaging.domain.Message;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<Message,Long> {
}
