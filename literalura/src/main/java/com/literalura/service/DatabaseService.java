package com.literalura.service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseService {

    private static final String URL = "jdbc:postgresql://localhost:5432/literalura";
    private static final String USER = "literalura_user";
    private static final String PASSWORD = "root";

    // Método para conectar
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Guardar libro en la base de datos
    public void guardarLibro(String titulo, String autor, String idioma, int descargas) {
        String sql = "INSERT INTO libros (titulo, autor, idioma, descargas) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, titulo);
            stmt.setString(2, autor);
            stmt.setString(3, idioma);
            stmt.setInt(4, descargas);

            stmt.executeUpdate();
            System.out.println("📚 Libro guardado: " + titulo);

        } catch (SQLException e) {
            System.out.println("❌ Error al guardar libro: " + e.getMessage());
        }
    }

    // Listar todos los libros
    public List<String> listarLibros() {
        List<String> libros = new ArrayList<>();
        String sql = "SELECT titulo, autor, idioma, descargas FROM libros";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String libro = String.format("Título: %s | Autor: %s | Idioma: %s | Descargas: %d",
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getString("idioma"),
                        rs.getInt("descargas"));
                libros.add(libro);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al listar libros: " + e.getMessage());
        }
        return libros;
    }
}
