package com.literalura.repository;

import com.literalura.model.Libro;
import com.literalura.service.DatabaseService;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibroRepository {
    private DatabaseService db;

    public LibroRepository(DatabaseService db) {
        this.db = db;
    }

    public void guardarLibro(Libro libro) {
        String sql = "INSERT INTO libros (titulo, autor, idioma, descargas) VALUES (?, ?, ?, ?)";

        try (Connection conn = db.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, libro.getTitulo());
            stmt.setString(2, libro.getAutor());
            stmt.setString(3, libro.getIdioma());
            stmt.setInt(4, libro.getDescargas());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al guardar libro: " + e.getMessage());
        }
    }

    public List<Libro> listarLibros() {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT titulo, autor, idioma, descargas FROM libros";

        try (Connection conn = db.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Libro(
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getString("idioma"),
                        rs.getInt("descargas")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar libros: " + e.getMessage());
        }
        return lista;
    }
}
