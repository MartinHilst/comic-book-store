package com.github.martinhilst.comic_book_store.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.martinhilst.comic_book_store.dto.quadrinho.QuadrinhoRequestCreate;
import com.github.martinhilst.comic_book_store.dto.quadrinho.QuadrinhoRequestUpdate;
import com.github.martinhilst.comic_book_store.dto.quadrinho.QuadrinhoResponse;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

import java.math.BigDecimal;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test") // Usa o application-test.properties
@TestMethodOrder(MethodOrderer.OrderAnnotation.class) // Garante a ordem dos testes
public class ControllerQuadrinhoIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    // ID estático para ser usado entre os testes
    private static Long quadrinhoId; 

    @Test
    @Order(1) // POST
    public void testCreateQuadrinho() throws Exception {
        QuadrinhoRequestCreate dto = new QuadrinhoRequestCreate();
        dto.setNome("Homem-Aranha #1");
        dto.setEditora("Marvel");

        MvcResult result = mockMvc.perform(post("/api/v2/quadrinhos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", notNullValue()))
                .andExpect(jsonPath("$.nome", is("Homem-Aranha #1")))
                .andExpect(jsonPath("$.valor", is(1500.0))) // Valor padrão do toModel
                .andReturn();
        
        // Salva o ID para os próximos testes
        String jsonResponse = result.getResponse().getContentAsString();
        QuadrinhoResponse response = objectMapper.readValue(jsonResponse, QuadrinhoResponse.class);
        quadrinhoId = response.getId();
    }

    @Test
    @Order(2) // GET by ID
    public void testFindById() throws Exception {
        mockMvc.perform(get("/api/v2/quadrinhos/" + quadrinhoId)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(quadrinhoId.intValue())))
                .andExpect(jsonPath("$.nome", is("Homem-Aranha #1")));
    }

    @Test
    @Order(3) // PUT
    public void testUpdateQuadrinho() throws Exception {
        QuadrinhoRequestUpdate dto = new QuadrinhoRequestUpdate();
        dto.setValor(new BigDecimal("2500.0")); // Altera o valor

        mockMvc.perform(put("/api/v2/quadrinhos/" + quadrinhoId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.valor", is(2500.0)));
    }

    @Test
    @Order(4) // GET All (para verificar o update)
    public void testFindAll() throws Exception {
        mockMvc.perform(get("/api/v2/quadrinhos")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome", is("Homem-Aranha #1")))
                .andExpect(jsonPath("$[0].valor", is(2500.0)));
    }

    @Test
    @Order(5) // DELETE
    public void testDeleteQuadrinho() throws Exception {
        mockMvc.perform(delete("/api/v2/quadrinhos/" + quadrinhoId))
                .andExpect(status().isNoContent());
    }

    @Test
    @Order(6) // GET by ID (para confirmar o delete)
    public void testFindByIdAfterDelete() throws Exception {
        mockMvc.perform(get("/api/v2/quadrinhos/" + quadrinhoId)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }
}