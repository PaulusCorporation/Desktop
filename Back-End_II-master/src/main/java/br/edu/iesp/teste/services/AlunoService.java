package br.edu.iesp.teste.services;

import br.edu.iesp.teste.dto.DadosCadastroAluno;
import br.edu.iesp.teste.entities.Aluno;
import br.edu.iesp.teste.repositories.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;

public class AlunoService {
    @Autowired
    public AlunoRepository repository;

    public void cadastrar (DadosCadastroAluno dados) {
        repository.save(new Aluno(dados));
    }
}
