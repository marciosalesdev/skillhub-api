package com.marciodev.skillhub_api.dto;

public record JwtResponse(
        String acessoToken,
        String refreshTokenToken
) {}
