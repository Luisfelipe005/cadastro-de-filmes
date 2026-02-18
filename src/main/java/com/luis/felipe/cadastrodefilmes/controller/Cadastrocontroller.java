package com.luis.felipe.cadastrodefilmes.controller;

import com.luis.felipe.cadastrodefilmes.model.Filme;
import com.luis.felipe.cadastrodefilmes.service.Cadastroservice;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Filmes")
public class Cadastrocontroller {

    private final Cadastroservice cadastroservice;

    public Cadastrocontroller(Cadastroservice cadastroservice) {
        this.cadastroservice = cadastroservice;
    }

    @GetMapping()
    public List<Filme> getFilmes(){
        return cadastroservice.getFilmes();
    }

    @GetMapping("/titulo")
    public List<Filme> getFilmesPorNome(@PathVariable String titulo){
        return cadastroservice.buscaFilmePorTitulo(titulo);
    }

    @PostMapping
    public Filme criaFilme(@RequestBody Filme filme){
        return cadastroservice.criaFilme(filme);
    }

    @PutMapping("/{id}")
    public Filme atualizaById(@RequestBody Filme filme,@PathVariable Long id){
        return cadastroservice.atualizaById(filme,id);
    }

    @PatchMapping("/{id}")
    public void marcaAssitido(@PathVariable Long id){
       cadastroservice.marcaAssitido(id);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id){
        cadastroservice.deleteById(id);
    }


}
