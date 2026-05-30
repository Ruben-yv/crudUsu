package com.example.crud_mvc.controller;

import com.example.crud_mvc.model.Usuario;
import com.example.crud_mvc.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {

    private final UsuarioService usuarioService;

    @Autowired
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("usuarios", usuarioService.readAll());
        model.addAttribute("usuario", new Usuario());
        return "usuario/listusu"; 
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("usuario") Usuario usuario,
                       BindingResult result,
                       Model model) {

        if (result.hasErrors()) {
            model.addAttribute("usuarios", usuarioService.readAll());
            return "usuario/listusu";
        }

        try {
            if (usuario.getId() == null) {
                usuarioService.create(usuario);
            } else {
                usuarioService.update(usuario);
            }
        } catch (DataIntegrityViolationException e) {
      
            model.addAttribute("error", "No se pudo guardar el usuario. Verifique que el username no esté duplicado.");
            model.addAttribute("usuarios", usuarioService.readAll());
            return "usuario/listusu";
        }

        return "redirect:/usuario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, Model model) {
        try {
            usuarioService.delete(id);
        } catch (DataIntegrityViolationException e) {
            
            model.addAttribute("error", "No se puede eliminar el usuario porque tiene posts relacionados.");
            model.addAttribute("usuarios", usuarioService.readAll());
            model.addAttribute("usuario", new Usuario());
            return "usuario/listusu";
        }

        return "redirect:/usuario";
    }
}