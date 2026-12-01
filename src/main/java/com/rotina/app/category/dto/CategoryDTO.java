package com.rotina.app.category.dto;

import java.time.Instant;

public record CategoryDTO(String title, String description, Instant createdAt, Instant upadtedAt, Instant deletedAt) {
}
