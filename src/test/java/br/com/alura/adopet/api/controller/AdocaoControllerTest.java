package br.com.alura.adopet.api.controller;

import br.com.alura.adopet.api.service.AdocaoService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@WebMvcTest(AdocaoController.class)

@AutoConfigureMockMvc
class AdocaoControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockBean
    private AdocaoService service;

    @Test
    @DisplayName("Deveria devolver 22 para solicitaões ")
    void shouldReturn200() throws Exception {
        //arrange
        String json = """
                {
                    "idPet": 1,
                    "idTutor": 1,
                    "motivo": "kkkk"
                }
                """;


        //act
        var response = mvc.perform(
                post("/adocoes")
                        .content(json)
                        .contentType(MediaType.APPLICATION_JSON)

        ).andReturn().getResponse();

        //Assery
        Assertions.assertEquals(200, response.getStatus());
    }

    @Test
    @DisplayName("Deveria devolver 400 para solicitaões com erros")
    void shouldReturn400WhenError() throws Exception {
        //arrange
        String json = "{}";


        //act
        var response = mvc.perform(
              post("/adocoes")
                      .content(json)
                      .contentType(MediaType.APPLICATION_JSON)

        ).andReturn().getResponse();

        //Assery
        Assertions.assertEquals(400, response.getStatus());
    }

}