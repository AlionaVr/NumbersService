package com.example.numbers.dto;

import com.example.numbers.entity.StoredNumber;
import jakarta.validation.constraints.NotNull;

public record StoredNumberDto(
        @NotNull(message = "value must not be null")
        Integer value
) {

    public StoredNumberDto(StoredNumber entity) {
        this(entity.getValue());
    }
}
