package br.edu.iesp.teste.entities;

import br.edu.iesp.teste.dto.DadosCadastroAluno;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity(name = "Aluno")
@Table(name = "alunos")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;

    public Aluno(DadosCadastroAluno dados) {
        this.nome = dados.nome();
    }
}
