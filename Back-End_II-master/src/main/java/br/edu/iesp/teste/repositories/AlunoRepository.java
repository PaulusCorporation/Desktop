package br.edu.iesp.teste.repositories;

import br.edu.iesp.teste.entities.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository
     extends JpaRepository <Aluno, Long>{
}
