package com.atividade.desafio.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import com.atividade.desafio.model.Livro;

@Service
public class LivroService {
    
    List<Livro> livros = new ArrayList<>();
        private long nextId = 1L;

    public List<Livro> buscaTodos(){
        return livros;
    }

    public Livro buscaPorId(Long id){
        Livro result = livros.stream().filter(l -> l.getId().equals(id)).findFirst().orElseThrow(null);
        return result;
    }

    public void salvar(Livro livro){
       if(livro.getId() == null){
            livro.setId(nextId++);
            livros.add(livro);
        }
        else
        {
            delete(livro.getId());
            livros.add(livro);
        }
    }
    
    public void delete(Long id){
        livros.removeIf(p -> p.getId().equals(id));
    }
}
