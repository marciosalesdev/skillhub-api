package com.marciodev.skillhub_api.dto;

public record RegisterRequest(
        String nome,
        String email,
        String senha) {
}
