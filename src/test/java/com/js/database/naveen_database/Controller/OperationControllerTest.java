package com.js.database.naveen_database.Controller;



import com.js.database.naveen_database.Dto.OperationDto;
import com.js.database.naveen_database.Service.OperationService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OperationController.class)
public class OperationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private OperationService operationService;

    @Test
    void testGetOperationById_Success() throws Exception {
        OperationDto dto = new OperationDto(
                1L,
                "Heart Surgery",
                "John Doe",
                "Successful operation",
                101L
        );

        when(operationService.getOperationById(1L)).thenReturn(Optional.of(dto));

        mockMvc.perform(get("/operation/1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.operationid").value(1))
                .andExpect(jsonPath("$.operationname").value("Heart Surgery"))
                .andExpect(jsonPath("$.patientname").value("John Doe"))
                .andExpect(jsonPath("$.notes").value("Successful operation"))
                .andExpect(jsonPath("$.doctorId").value(101));

    }

    @Test
    void testGetOperationById_NotFound() throws Exception {
        when(operationService.getOperationById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/operation/99")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }
}