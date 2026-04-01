package br.edu.iesp.teste.controller;

import br.edu.iesp.teste.dto.DadosCadastroAluno;
import br.edu.iesp.teste.services.AlunoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("alunos")

public class AlunoController {
    @Autowired
    public AlunoService service;


    @PostMapping
public void cadastrar(@RequestBody
                      DadosCadastroAluno dados){
        service.cadastrar(dados);


}

}
