package com.literalura.model;

public class Libro {
    private String titulo;
    private String autor;
    private String idioma;
    private int descargas;

    public Libro(String titulo, String autor, String idioma, int descargas) {
        this.titulo = titulo;
        this.autor = autor;
        this.idioma = idioma;
        this.descargas = descargas;
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getIdioma() { return idioma; }
    public int getDescargas() { return descargas; }
}
