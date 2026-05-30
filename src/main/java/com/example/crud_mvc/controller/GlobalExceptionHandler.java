package com.example.crud_mvc.controller;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    public String manejarErrorBaseDatos(DataIntegrityViolationException ex, Model model) {
        model.addAttribute("titulo", "Error de base de datos");
        model.addAttribute("mensaje", "No se pudo realizar la operacion porque existen datos relacionados.");
        return "error/error";
    }

    @ExceptionHandler(Exception.class)
    public String manejarErrorGeneral(Exception ex, Model model) {
        model.addAttribute("titulo", "Error inesperado");
        model.addAttribute("mensaje", "Ocurrio un problema en la aplicacion.");
        return "error/error";
    }
}
