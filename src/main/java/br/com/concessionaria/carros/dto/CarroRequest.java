package br.com.concessionaria.carros.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Dados recebidos no corpo das requisições POST e PUT.
 * O ID não faz parte da entrada: ele é gerado pelo banco de dados.
 */
public record CarroRequest(

        @NotBlank(message = "A marca é obrigatória")
        @Size(max = 50, message = "A marca deve ter no máximo 50 caracteres")
        String marca,

        @NotBlank(message = "O modelo é obrigatório")
        @Size(max = 50, message = "O modelo deve ter no máximo 50 caracteres")
        String modelo,

        @NotNull(message = "O ano de fabricação é obrigatório")
        @Min(value = 1886, message = "Ano de fabricação inválido")
        @Max(value = 2100, message = "Ano de fabricação inválido")
        Integer anoFabricacao,

        @NotNull(message = "O ano modelo é obrigatório")
        @Min(value = 1886, message = "Ano modelo inválido")
        @Max(value = 2100, message = "Ano modelo inválido")
        Integer anoModelo,

        @NotBlank(message = "A motorização é obrigatória")
        @Size(max = 50, message = "A motorização deve ter no máximo 50 caracteres")
        String motorizacao
) {
}
