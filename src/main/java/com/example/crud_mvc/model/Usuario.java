package com.example.crud_mvc.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "{usuario.nombres.notblank}")
    @Size(min = 3, max = 100, message = "{usuario.nombres.size}")
    private String nombres;
    
    @NotBlank(message = "{usuario.username.notblank}")
    @Size(min = 3, max = 50, message = "{usuario.username.size}")
    @jakarta.persistence.Column(unique = true, nullable = false, length = 50)
    private String username;

    @NotBlank(message = "{usuario.clave.notblank}")
    @Size(min = 6, max = 255, message = "{usuario.clave.size}")
    @jakarta.persistence.Column(nullable = false)
    private String clave;
    
}
