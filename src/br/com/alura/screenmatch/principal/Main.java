package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.exceptions.TitleNotFoundException;
import br.com.alura.screenmatch.modelos.Titulo;
import br.com.alura.screenmatch.service.FavoritosService;
import br.com.alura.screenmatch.service.OmdbService;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        OmdbService service = new OmdbService();
        FavoritosService favoritos = new FavoritosService(service);
        Scanner sc = new Scanner(System.in);

        System.out.println("******************************************");
        System.out.println("       BEM-VINDO AO SCREEN MATCH 🎬       ");
        System.out.println("******************************************");

        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1 - Buscar e adicionar filme/série aos favoritos");
            System.out.println("0 - Sair e gerar arquivo JSON");
            System.out.print("Escolha uma opção: ");

            try {
                String input = sc.nextLine();
                opcao = Integer.parseInt(input);

                if (opcao == 1) {
                    System.out.print("\nDigite o nome da obra: ");
                    String buscaNome = sc.nextLine();

                    try {
                        Titulo busca = service.buscarPorTitulo(buscaNome);
                        System.out.println("\nEncontrado: " + busca);

                        System.out.print("Deseja adicionar aos favoritos? (S/N): ");
                        String confirmar = sc.nextLine();

                        if (confirmar.equalsIgnoreCase("s")) {
                            favoritos.adicionarAosFavoritos(busca);
                            System.out.println("✅ Adicionado com sucesso!");
                        } else {
                            System.out.println("Ok, não adicionado.");
                        }
                    } catch (TitleNotFoundException e) {
                        System.out.println("❌ Erro: " + e.getMessage());
                    }
                } else if (opcao != 0) {
                    System.out.println("Opção inválida!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido.");
            } catch (Exception e) {
                System.out.println("Ocorreu um erro inesperado: " + e.getMessage());
            }
        }

        System.out.println("\n------------------------------------------");
        System.out.println("Gerando o seu arquivo de favoritos...");
        Thread.sleep(1500);

        try {
            favoritos.gerarArquivoDeFilmesFavoritos();
            System.out.println("✨ Arquivo 'favorite.json' gerado com sucesso!");
        } catch (IOException e) {
            System.out.println("⚠️ Erro ao salvar o arquivo: " + e.getMessage());
        }

        System.out.println("Obrigado por usar o Screen Match. Até logo!");
        sc.close();
    }
}