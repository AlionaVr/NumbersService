package com.example.numbers.controller;

import com.example.numbers.dto.StoredNumberDto;
import com.example.numbers.service.StoredNumberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/numbers")
@RequiredArgsConstructor
public class StoredNumberController {

    private final StoredNumberService storedNumberService;

    @PostMapping
    public List<StoredNumberDto> addNumber(@Valid @RequestBody StoredNumberDto request) {
        return storedNumberService.saveNumberAndGetSorted(request.value());
    }
}
