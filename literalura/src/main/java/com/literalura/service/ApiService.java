package com.literalura.service;

import com.literalura.model.Libro;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiService {
    public Libro buscarLibro(String titulo) {
        String url = "https://gutendex.com/books?search=" + titulo.replace(" ", "%20");
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            JSONObject json = new JSONObject(response.body());
            JSONArray results = json.getJSONArray("results");

            if (results.isEmpty()) {
                System.out.println("⚠ No se encontró el libro.");
                return null;
            }

            JSONObject libroJson = results.getJSONObject(0);
            String nombre = libroJson.getString("title");
            String autor = libroJson.getJSONArray("authors").getJSONObject(0).getString("name");
            String idioma = libroJson.getJSONArray("languages").getString(0);
            int descargas = libroJson.getInt("download_count");

            return new Libro(nombre, autor, idioma, descargas);

        } catch (IOException | InterruptedException e) {
            System.out.println("❌ Error en la API: " + e.getMessage());
        }
        return null;
    }
}
