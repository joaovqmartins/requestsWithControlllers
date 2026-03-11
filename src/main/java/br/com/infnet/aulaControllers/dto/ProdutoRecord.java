package br.com.infnet.aulaControllers.dto;


import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record ProdutoRecord(@NotNull String nome, String fabricante, LocalDate data){


}
