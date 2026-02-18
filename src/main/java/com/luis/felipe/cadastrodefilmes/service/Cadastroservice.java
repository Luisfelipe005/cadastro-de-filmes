package com.luis.felipe.cadastrodefilmes.service;

import com.luis.felipe.cadastrodefilmes.exception.Anonaocompativelexception;
import com.luis.felipe.cadastrodefilmes.exception.Filmenaoencontradoexception;
import com.luis.felipe.cadastrodefilmes.exception.RequisicaoInvalidaexception;
import com.luis.felipe.cadastrodefilmes.model.Filme;
import com.luis.felipe.cadastrodefilmes.repository.Cadastrorepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Cadastroservice {
    private final Cadastrorepository cadastrorepository;


    public Cadastroservice(Cadastrorepository cadastrorepository) {
        this.cadastrorepository = cadastrorepository;
    }

    /*Mostrar lista de filmes*/
    public List<Filme> getFilmes(){
        if(cadastrorepository.findAll().isEmpty()){
            throw new Filmenaoencontradoexception("Nenhum filme foi encontrado!");
        }
        return cadastrorepository.findAll();
    }

    /*Buscar filme pelo titulo*/
    public List<Filme> buscaFilmePorTitulo(String titulo){
        if(cadastrorepository.findByTituloContainsIgnoreCase(titulo).isEmpty()){
            throw new Filmenaoencontradoexception("Filme não encontrado!");
        }
        return cadastrorepository.findByTituloContainsIgnoreCase(titulo);
    }

    /*Cria filme*/
    public Filme criaFilme(Filme filme){
        if (filme.getTitulo().isEmpty()){
            throw new RequisicaoInvalidaexception("Por favor digite o titulo do filme!");
        } else if (filme.getData().getYear() < 1888) {
            throw new Anonaocompativelexception("Verifique se o ano é maior que 1888 e tente novamente!");
        }
        return cadastrorepository.save(filme);
    }

    public Filme atualizaById(Filme filme, Long id){
        Optional<Filme> optionalFilme = cadastrorepository.findById(id);
        if(!optionalFilme.isPresent()){
            throw new Filmenaoencontradoexception("Filme não encontrado!");
        }

        Filme filme1 = optionalFilme.get();

        if(filme.getTitulo().isEmpty()){
            throw new Filmenaoencontradoexception("Por favor digite o titulo do filme!");
        }else {
            filme1.setTitulo(filme.getTitulo());
        }

        filme1.setTitulo(filme.getTitulo());

        if (filme.getData().getYear() < 1888){
            throw new Anonaocompativelexception("Verifique se o ano é maior que 1888 e tente novamente!");
        }else {
            filme1.setData(filme.getData());
        }
        filme1.setDiretor(filme.getDiretor());
        filme1.setAssitido(filme.isAssitido());

        return cadastrorepository.save(filme1);
    }

    /*Marca/Desmarca assistido*/
    public void marcaAssitido(Long id){
        Optional<Filme> optionalFilme = cadastrorepository.findById(id);

        if(!optionalFilme.isPresent()){
            throw new Filmenaoencontradoexception("Filme não encontrado!");
        }

        if(optionalFilme.get().isAssitido()){
            optionalFilme.get().setAssitido(false);
        }else{
            optionalFilme.get().setAssitido(true);
        }

    }

    public void deleteById(Long id){
        cadastrorepository.deleteById(id);
    }
}
