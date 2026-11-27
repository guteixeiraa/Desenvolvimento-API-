package br.com.concessionaria.carros;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CarroControllerTest {

    private static final String GOLF = """
            {
              "marca": "Volkswagen",
              "modelo": "Golf",
              "anoFabricacao": 2020,
              "anoModelo": 2021,
              "motorizacao": "1.4 TSI"
            }
            """;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void deveExecutarCrudCompleto() throws Exception {
        // CREATE
        MvcResult resultado = mockMvc.perform(post("/carros")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(GOLF))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.marca").value("Volkswagen"))
                .andReturn();

        JsonNode criado = objectMapper.readTree(resultado.getResponse().getContentAsString());
        long id = criado.get("id").asLong();

        // READ (lista e por ID)
        mockMvc.perform(get("/carros"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());

        mockMvc.perform(get("/carros/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.modelo").value("Golf"));

        // UPDATE
        mockMvc.perform(put("/carros/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(GOLF.replace("1.4 TSI", "2.0 TSI GTI")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.motorizacao").value("2.0 TSI GTI"));

        // DELETE
        mockMvc.perform(delete("/carros/{id}", id))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/carros/{id}", id))
                .andExpect(status().isNotFound());
    }

    @Test
    void deveRetornar400QuandoDadosInvalidos() throws Exception {
        mockMvc.perform(post("/carros")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"marca\": \"\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.campos.marca").exists())
                .andExpect(jsonPath("$.campos.modelo").exists());
    }

    @Test
    void deveRetornar404AoExcluirCarroInexistente() throws Exception {
        mockMvc.perform(delete("/carros/{id}", 99999))
                .andExpect(status().isNotFound());
    }
}
