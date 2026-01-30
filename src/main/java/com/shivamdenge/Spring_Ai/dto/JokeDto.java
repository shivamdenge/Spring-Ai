package com.shivamdenge.Spring_Ai.dto;

public record JokeDto(
        String text,
        String category,
        Double laughScore,
        Boolean isNSFW
) {
}
