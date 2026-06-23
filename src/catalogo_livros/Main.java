package catalogo_livros;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ArvoreLivro arvore = new ArvoreLivro();
        popularArvore(arvore);

        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro(scanner);

            switch (opcao) {
                case 1:
                    inserirLivro(scanner, arvore);
                    break;
                case 2:
                    buscarNaArvore(scanner, arvore);
                    break;
                case 3:
                    removerLivro(scanner, arvore);
                    break;
                case 4:
                    arvore.emOrdem();
                    break;
                case 5:
                    arvore.preOrdem();
                    break;
                case 6:
                    arvore.posOrdem();
                    break;
                case 0:
                    System.out.println("Encerrando o programa...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
            System.out.println();
        } while (opcao != 0);

        scanner.close();
    }

    private static void popularArvore(ArvoreLivro arvore) {
        arvore.inserir(new Livro("Dom Casmurro", "Machado de Assis", 1899));
        arvore.inserir(new Livro("O Cortiço", "Aluísio Azevedo", 1890));
        arvore.inserir(new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 1881));
        arvore.inserir(new Livro("Iracema", "José de Alencar", 1865));
        arvore.inserir(new Livro("Vidas Secas", "Graciliano Ramos", 1938));
        arvore.inserir(new Livro("Capitães da Areia", "Jorge Amado", 1937));
        arvore.inserir(new Livro("A Hora da Estrela", "Clarice Lispector", 1977));
        arvore.inserir(new Livro("Triste Fim de Policarpo Quaresma", "Lima Barreto", 1911));
        System.out.println("Árvore populada com 8 livros iniciais!\n");
    }

    private static void exibirMenu() {
        System.out.println("===== CATÁLOGO DE LIVROS =====");
        System.out.println("1 - Inserir livro");
        System.out.println("2 - Buscar livro por título");
        System.out.println("3 - Remover livro");
        System.out.println("4 - Exibir em-ordem");
        System.out.println("5 - Exibir pré-ordem");
        System.out.println("6 - Exibir pós-ordem");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void inserirLivro(Scanner scanner, ArvoreLivro arvore) {
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Autor: ");
        String autor = scanner.nextLine();
        System.out.print("Ano de publicação: ");
        int ano = lerInteiro(scanner);

        arvore.inserir(new Livro(titulo, autor, ano));
        System.out.println("Livro inserido com sucesso!");
    }

    private static void buscarNaArvore(Scanner scanner, ArvoreLivro arvore) {
        System.out.print("Digite o título a buscar: ");
        String titulo = scanner.nextLine();

        Livro encontrado = arvore.buscar(titulo);
        if (encontrado != null) {
            System.out.println("Livro encontrado: " + encontrado);
        } else {
            System.out.println("Livro não encontrado na árvore.");
        }
    }

    private static void removerLivro(Scanner scanner, ArvoreLivro arvore) {
        System.out.print("Digite o título do livro a remover: ");
        String titulo = scanner.nextLine();
        arvore.remover(titulo);
    }

    private static int lerInteiro(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Por favor, digite um número válido: ");
            }
        }
    }
}