package com.example.numbers.controller;

import com.example.numbers.dto.StoredNumberDto;
import com.example.numbers.service.StoredNumberService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = StoredNumberController.class)
class StoredNumberControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StoredNumberService storedNumberService;

    @Test
    void addNumber_shouldReturnSortedList() throws Exception {
        List<StoredNumberDto> response = List.of(
                new StoredNumberDto(1),
                new StoredNumberDto(2),
                new StoredNumberDto(3)
        );
        when(storedNumberService.saveNumberAndGetSorted(2)).thenReturn(response);

        mockMvc.perform(post("/numbers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"value\":2}"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$[0].value").value(1))
                .andExpect(jsonPath("$[1].value").value(2))
                .andExpect(jsonPath("$[2].value").value(3));
    }

    @Test
    void addNumber_withNullValue_shouldReturnBadRequest() throws Exception {
        mockMvc.perform(post("/numbers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"value\":null}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void addNumber_withMissingValue_shouldReturnBadRequest() throws Exception {
        mockMvc.perform(post("/numbers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void addNumber_withEmptyBody_shouldReturnBadRequest() throws Exception {
        mockMvc.perform(post("/numbers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(""))
                .andExpect(status().isBadRequest());
    }
}
