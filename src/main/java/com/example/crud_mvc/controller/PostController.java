package com.example.crud_mvc.controller;

import com.example.crud_mvc.model.Post;
import com.example.crud_mvc.service.PostService;
import com.example.crud_mvc.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/post")
public class PostController {

    private final PostService postService;
    private final UsuarioService usuarioService; 

    @Autowired
    public PostController(PostService postService, UsuarioService usuarioService) {
        this.postService = postService;
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("posts", postService.readAll());
        
        model.addAttribute("usuarios", usuarioService.readAll());
        model.addAttribute("post", new Post());
        
        return "post/listpost"; 
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("post") Post post,
                       BindingResult result,
                       Model model) {

        if (result.hasErrors()) {
            model.addAttribute("posts", postService.readAll());
            
            model.addAttribute("usuarios", usuarioService.readAll());
            return "post/listpost";
        }

        try {
            if (post.getId() == null) {
                postService.create(post);
            } else {
                postService.update(post);
            }
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("error", "No se pudo guardar el post. Verifique los datos.");
            model.addAttribute("posts", postService.readAll());
            model.addAttribute("usuarios", usuarioService.readAll());
            return "post/listpost";
        }

        return "redirect:/post";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, Model model) {
        try {
            postService.delete(id);
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("error", "No se puede eliminar el post en este momento.");
            model.addAttribute("posts", postService.readAll());
            model.addAttribute("usuarios", usuarioService.readAll());
            model.addAttribute("post", new Post());
            return "post/listpost";
        }

        return "redirect:/post";
    }
}