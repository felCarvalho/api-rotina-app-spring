package com.rotina.app.task.dto;

import com.rotina.app.shared.Enum.EnumStatusTask;

import java.time.Instant;

public record TaskDTO(String title, Enum<EnumStatusTask> Status , String description, Instant createdAt, Instant updatedAt, Instant deletedAt) {
}
