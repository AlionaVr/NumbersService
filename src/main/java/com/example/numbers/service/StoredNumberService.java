package com.example.numbers.service;

import com.example.numbers.dto.StoredNumberDto;
import com.example.numbers.entity.StoredNumber;
import com.example.numbers.repository.StoredNumberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StoredNumberService {

    private final StoredNumberRepository storedNumberRepository;

    @Transactional
    public List<StoredNumberDto> saveNumberAndGetSorted(Integer value) {
        StoredNumber entity = new StoredNumber();
        entity.setValue(value);
        storedNumberRepository.save(entity);

        return storedNumberRepository.findAllByOrderByValueAsc()
                .stream()
                .map(StoredNumberDto::new)
                .toList();

    }
}
