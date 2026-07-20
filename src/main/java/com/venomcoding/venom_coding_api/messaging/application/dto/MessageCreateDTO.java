package com.venomcoding.venom_coding_api.messaging.application.dto;

import com.venomcoding.venom_coding_api.messaging.domain.MessageSeverity;
import com.venomcoding.venom_coding_api.messaging.domain.MessageType;

import java.util.UUID;

public class MessageCreateDTO {

    private String title;
    private String content;
    private MessageType messageType;
    private MessageSeverity severity;
    private boolean global;
    private UUID targetUserPublicId;
    private String targetRole;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public MessageType getMessageType() {
        return messageType;
    }

    public void setMessageType(MessageType messageType) {
        this.messageType = messageType;
    }

    public MessageSeverity getSeverity() {
        return severity;
    }

    public void setSeverity(MessageSeverity severity) {
        this.severity = severity;
    }

    public boolean isGlobal() {
        return global;
    }

    public void setGlobal(boolean global) {
        this.global = global;
    }

    public UUID getTargetUserPublicId() {
        return targetUserPublicId;
    }

    public void setTargetUserPublicId(UUID targetUserPublicId) {
        this.targetUserPublicId = targetUserPublicId;
    }

    public String getTargetRole() {
        return targetRole;
    }

    public void setTargetRole(String targetRole) {
        this.targetRole = targetRole;
    }
}
