package com.atividade.desafio.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

import org.springframework.ui.Model;
import com.atividade.desafio.model.Livro;
import com.atividade.desafio.service.LivroService;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@Controller
public class LivroController {
    
    @Autowired
    private LivroService livroService;

    @GetMapping("/")
    public String buscarLivros(Model model){
        List<Livro> livros = livroService.buscaTodos();
        model.addAttribute("livros", livros);
        return "catalogo";
    }

    @GetMapping("/cadastro")
    public String cadastraLivro(
        Model model
    ){
        model.addAttribute("livro", new Livro());
        return "cadastro";
    }

    @PostMapping("/cadastro")
    public String salvaLivro(Livro livro) {
        livroService.salvar(livro);
        
        return "redirect:/";
    }
    
    @GetMapping("/livro/{id}")
    public String consultaLivroPorId(@PathVariable Long id, Model model) {
        
        Livro livro = livroService.buscaPorId(id);
        model.addAttribute("livro", livro);
        return "detalhe";
    }

    @PostMapping("/livro/excluir/{id}")
    public String deleteProduct(
        @PathVariable Long id
    ){
        livroService.delete(id);
        return "redirect:/";
    }
}
