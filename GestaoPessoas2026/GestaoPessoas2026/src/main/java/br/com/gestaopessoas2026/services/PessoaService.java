package br.com.gestaopessoas2026.services;

import br.com.gestaopessoas2026.model.Pessoa;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PessoaService {

    private final List<Pessoa> pessoas = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong(0);

    public PessoaService() {
        Pessoa p1 = new Pessoa();
        p1.setId(contador.incrementAndGet());
        p1.setNome("Maria");
        p1.setSobrenome("Silva");
        p1.setEndereco("Rua das Flores, 100");
        p1.setGenero("Feminino");
        pessoas.add(p1);

        Pessoa p2 = new Pessoa();
        p2.setId(contador.incrementAndGet());
        p2.setNome("João");
        p2.setSobrenome("Santos");
        p2.setEndereco("Av. Paulista, 200");
        p2.setGenero("Masculino");
        pessoas.add(p2);
    }

    public Pessoa buscarPorId(String id) {
        Long idLong = Long.parseLong(id);
        return pessoas.stream()
                .filter(p -> p.getId().equals(idLong))
                .findFirst()
                .orElse(null);
    }

    public List<Pessoa> buscarTodas() {
        return pessoas;
    }

    public Pessoa criar(Pessoa pessoa) {
        pessoa.setId(contador.incrementAndGet());
        pessoas.add(pessoa);
        return pessoa;
    }

    public Pessoa atualizar(Pessoa pessoa) {
        for (int i = 0; i < pessoas.size(); i++) {
            if (pessoas.get(i).getId().equals(pessoa.getId())) {
                pessoas.set(i, pessoa);
                return pessoa;
            }
        }
        return null;
    }

    public void deletar(String id) {
        Long idLong = Long.parseLong(id);
        pessoas.removeIf(p -> p.getId().equals(idLong));
    }
}
