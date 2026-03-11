package br.com.infnet.aulaControllers.dto;

import java.time.LocalDate;

public record FiltroRequest(String nome, String fabricante, Long quantidade) {
}
