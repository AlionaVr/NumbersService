package com.example.numbers.service;

import com.example.numbers.dto.StoredNumberDto;
import com.example.numbers.entity.StoredNumber;
import com.example.numbers.repository.StoredNumberRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StoredNumberServiceTest {

    @Mock
    private StoredNumberRepository storedNumberRepository;

    @InjectMocks
    private StoredNumberService storedNumberService;

    @Test
    void saveNumberAndGetSorted_shouldSaveNumberAndReturnSortedDtos() {
        Integer newValue = 2;

        StoredNumber one = new StoredNumber();
        one.setValue(1);
        StoredNumber two = new StoredNumber();
        two.setValue(2);
        StoredNumber three = new StoredNumber();
        three.setValue(3);

        when(storedNumberRepository.findAllByOrderByValueAsc())
                .thenReturn(List.of(one, two, three));

        List<StoredNumberDto> result = storedNumberService.saveNumberAndGetSorted(newValue);

        ArgumentCaptor<StoredNumber> captor = ArgumentCaptor.forClass(StoredNumber.class);
        verify(storedNumberRepository).save(captor.capture());
        assertThat(captor.getValue().getValue()).isEqualTo(newValue);

        assertThat(result)
                .extracting(StoredNumberDto::value)
                .containsExactly(1, 2, 3);

        verify(storedNumberRepository, times(1)).findAllByOrderByValueAsc();
    }
}
