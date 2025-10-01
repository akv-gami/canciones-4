package com.jesusvilla.modelos;

import java.util.Date;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name = "canciones")
public class Cancion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El título no puede estar vacío.")
    @Size(min = 5, message = "El título debe tener al menos 5 caracteres.")
    @Column(nullable = false)
    private String titulo;

    @NotBlank(message = "El artista no puede estar vacío.")
    @Size(min = 3, message = "El artista debe tener al menos 3 caracteres.")
    @Column(nullable = false)
    private String artista;

    @NotBlank(message = "El álbum no puede estar vacío.")
    @Size(min = 3, message = "El álbum debe tener al menos 3 caracteres.")
    private String album;

    @NotBlank(message = "El género no puede estar vacío.")
    @Size(min = 3, message = "El género debe tener al menos 3 caracteres.")
    private String genero;

    @NotBlank(message = "El idioma no puede estar vacío.")
    @Size(min = 3, message = "El idioma debe tener al menos 3 caracteres.")
    private String idioma;

    @Column(updatable = false)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date createdAt;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date updatedAt;

    // Constructor vacío (requerido por JPA)
    public Cancion() {}

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    // Callbacks para manejar automáticamente las fechas
    @PrePersist
    protected void onCreate() {
        this.createdAt = new Date();
        this.updatedAt = new Date(); // también asignamos updatedAt al crear
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = new Date();
    }
}