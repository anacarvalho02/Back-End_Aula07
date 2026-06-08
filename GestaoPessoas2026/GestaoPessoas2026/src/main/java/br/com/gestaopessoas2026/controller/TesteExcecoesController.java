package br.com.gestaopessoas2026.controller;

import br.com.gestaopessoas2026.exceptions.AcessoNaoAutorizadoException;
import br.com.gestaopessoas2026.exceptions.RequisicaoInvalidaException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/teste")
public class TesteExcecoesController {

    @GetMapping("/int/{v1}")
    public String testeErroInterno(@PathVariable String v1) {
        if (v1.equalsIgnoreCase("erro")) {
            throw new RuntimeException("Erro interno simulado para o valor: " + v1);
        }
        return "Valor recebido: " + v1;
    }

    @GetMapping("/bad/{v1}")
    public String testeBadRequest(@PathVariable String v1) {
        if (v1.equalsIgnoreCase("invalido")) {
            throw new RequisicaoInvalidaException("Requisição inválida para o valor: " + v1);
        }
        return "Valor recebido: " + v1;
    }

    @GetMapping("/nao/{v1}")
    public String testeNaoAutorizado(@PathVariable String v1) {
        if (v1.equalsIgnoreCase("proibido")) {
            throw new AcessoNaoAutorizadoException("Acesso não autorizado para o valor: " + v1);
        }
        return "Valor recebido: " + v1;
    }
}
