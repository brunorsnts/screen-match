package br.com.alura.screenmatch.service;

import br.com.alura.screenmatch.modelos.Titulo;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FavoritosService {

    private final OmdbService omdbService;
    private final Gson gson = new GsonBuilder()
            .setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE)
            .setPrettyPrinting()
            .create();
    private List<Titulo> favoritos = new ArrayList<>();


    public FavoritosService(OmdbService omdbService) {
        this.omdbService = omdbService;
    }

    public void adicionarAosFavoritos(Titulo titulo) {
        favoritos.add(titulo);
    }

    public void gerarArquivoDeFilmesFavoritos() throws IOException {
        File file = new File("favorite.json");
        FileWriter writer = new FileWriter(file);
        writer.write(gson.toJson(favoritos));
        writer.close();
    }
}
