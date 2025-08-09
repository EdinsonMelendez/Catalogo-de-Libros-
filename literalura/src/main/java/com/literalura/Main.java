package com.literalura;

import com.literalura.model.Libro;
import com.literalura.service.ApiService;
import com.literalura.service.DatabaseService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ApiService api = new ApiService();
        DatabaseService db = new DatabaseService();

        while (true) {
            System.out.println("\n📚 LITERALURA - Menú");
            System.out.println("1. Buscar y guardar libro");
            System.out.println("2. Listar libros guardados");
            System.out.println("3. Salir");
            System.out.print("Opción: ");
            int opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el título del libro: ");
                    String titulo = sc.nextLine();
                    Libro libro = api.buscarLibro(titulo);
                    if (libro != null) {
                        db.guardarLibro(libro.getTitulo(), libro.getAutor(), libro.getIdioma(), libro.getDescargas());
                    }
                    break;

                case 2:
                    for (String l : db.listarLibros()) {
                        System.out.println(l);
                    }
                    break;

                case 3:
                    System.out.println("👋 Saliendo...");
                    return;

                default:
                    System.out.println("❌ Opción inválida.");
            }
        }
    }
}
