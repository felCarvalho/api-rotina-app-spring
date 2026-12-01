package com.rotina.app.user.dto;

import java.time.Instant;
import java.util.UUID;

public record UserResponseDTO(String name, UUID id, Instant createdAt, Instant updatedAt, Instant deletedAt ) {
}
