package com.example.crud_mvc.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "post")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "{post.titulo.notblank}")
    @Size(min = 3, max = 200, message = "{post.titulo.size}")
    @Column(nullable = false, length = 200)
    private String titulo;

    @NotBlank(message = "{post.descripcion.notblank}")
    @Column(columnDefinition = "CLOB")
    private String descripcion;

    // Relación: Muchos 'Posts' pueden pertenecer a un (1) 'Usuario'
    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;
}