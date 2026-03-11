package br.com.infnet.aulaControllers.controllers;


import br.com.infnet.aulaControllers.dto.FiltroRequest;
import br.com.infnet.aulaControllers.dto.ProdutoDTO;
import br.com.infnet.aulaControllers.dto.ProdutoRecord;
import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {


    @GetMapping
    public String listar() {
        return "Listando todos os produtos.";
    }

    @GetMapping("/filtro")
    public String filtro(@RequestParam(value = "nome", required = false, defaultValue = "relogio") String nome,
                         @RequestParam("fabricante") String fabricante,
                         @RequestParam("data") LocalDate data) {
        return "Filtrando: " + nome + " " + fabricante + " " + data;
    }

    @GetMapping("/filtro/com-record")
    public String filtro(FiltroRequest request) {
        return "Filtrando: " + request.nome() + " " + request.fabricante() + " " + request.quantidade();
    }

    @GetMapping("/{id}")
    public String getById(@PathVariable Long id) {
        return "PathVariable " + id;
    }

    @PostMapping
    public String salvarProduto(@RequestBody ProdutoDTO produto) {
        return "Salvando o produto " + produto ;
    }

    @PostMapping("/com-record")
    public String salvarProduto(@Valid @RequestBody ProdutoRecord produto) {
        return "Salvando o produto " + produto ;
    }

    @PutMapping("/{id}")
    public String atualizar(@PathVariable long id, @RequestBody ProdutoRecord ProdutoDTO) {
        return "Atualizando o produto " + id + ":::: " + ProdutoDTO;
    }

    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable Long id) {
        return "Deletando " + id;
    }

}