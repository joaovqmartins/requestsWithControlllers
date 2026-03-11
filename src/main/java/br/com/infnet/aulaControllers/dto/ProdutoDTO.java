package br.com.infnet.aulaControllers.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
public class ProdutoDTO {
    private String nome;
    private List<Integer> notas;
    private List<SubProdutoDTO> subproduto;


}
