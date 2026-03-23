package com.marciodev.skillhub_api.dto;

public record LoginRequest(
        String email,
        String senha
) {
}
