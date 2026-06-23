package catalogo_livros;

/**
 * Árvore Binária de Busca (BST) de livros.
 *
 * Regra de organização: para qualquer nó da árvore, todos os livros na
 * subárvore esquerda têm título "menor" (alfabeticamente) e todos os
 * livros na subárvore direita têm título "maior".
 */
public class ArvoreLivro {

    private No raiz;

    public ArvoreLivro() {
        this.raiz = null;
    }

    // ===================== INSERÇÃO =====================

    public void inserir(Livro livro) {
        raiz = inserirRecursivo(raiz, livro);
    }

    private No inserirRecursivo(No atual, Livro livro) {
        if (atual == null) {
            return new No(livro);
        }

        int comparacao = livro.compareTo(atual.livro);

        if (comparacao < 0) {
            atual.esquerda = inserirRecursivo(atual.esquerda, livro);
        } else if (comparacao > 0) {
            atual.direita = inserirRecursivo(atual.direita, livro);
        } else {
            System.out.println("Já existe um livro com o título \"" + livro.getTitulo() + "\". Insira outro.");
        }

        return atual;
    }

    // ===================== BUSCA =====================

    public Livro buscar(String titulo) {
        return buscarRecursivo(raiz, titulo);
    }

    private Livro buscarRecursivo(No atual, String titulo) {
        if (atual == null) {
            return null;
        }

        int comparacao = titulo.compareToIgnoreCase(atual.livro.getTitulo());

        if (comparacao == 0) {
            return atual.livro;
        } else if (comparacao < 0) {
            return buscarRecursivo(atual.esquerda, titulo);
        } else {
            return buscarRecursivo(atual.direita, titulo);
        }
    }

    // ===================== REMOÇÃO =====================

    public void remover(String titulo) {
        raiz = removerRecursivo(raiz, titulo);
    }

    private No removerRecursivo(No atual, String titulo) {
        if (atual == null) {
            System.out.println("Livro com título \"" + titulo + "\" não encontrado. Nada foi removido.");
            return null;
        }

        int comparacao = titulo.compareToIgnoreCase(atual.livro.getTitulo());

        if (comparacao < 0) {
            atual.esquerda = removerRecursivo(atual.esquerda, titulo);
        } else if (comparacao > 0) {
            atual.direita = removerRecursivo(atual.direita, titulo);
        } else {
            // Caso 1: nó folha.
            if (atual.esquerda == null && atual.direita == null) {
                return null;
            }
            // Caso 2: nó com apenas um filho.
            else if (atual.esquerda == null) {
                return atual.direita;
            } else if (atual.direita == null) {
                return atual.esquerda;
            }
            // Caso 3: nó com dois filhos.
            else {
                No sucessor = encontrarMenor(atual.direita);
                atual.livro = sucessor.livro;
                atual.direita = removerRecursivo(atual.direita, sucessor.livro.getTitulo());
            }
        }

        System.out.println("Livro com título \"" + titulo + "\" removido com sucesso.");
        return atual;
    }

    private No encontrarMenor(No no) {
        while (no.esquerda != null) {
            no = no.esquerda;
        }
        return no;
    }

    // ===================== PERCURSOS =====================

    public void emOrdem() {
        System.out.println("--- Percurso Em-Ordem (livros em ordem alfabética) ---");
        int[] posicao = {1};
        emOrdemRecursivo(raiz, posicao);
    }

    private void emOrdemRecursivo(No atual, int[] posicao) {
        if (atual != null) {
            emOrdemRecursivo(atual.esquerda, posicao);
            System.out.println(posicao[0] + "ª posição alfabética: " + atual.livro);
            posicao[0]++;
            emOrdemRecursivo(atual.direita, posicao);
        }
    }

    public void preOrdem() {
        System.out.println("--- Percurso Pré-Ordem (ordem de visita dos nós) ---");
        int[] ordemVisita = {1};
        preOrdemRecursivo(raiz, ordemVisita);
    }

    private void preOrdemRecursivo(No atual, int[] ordemVisita) {
        if (atual != null) {
            System.out.println(ordemVisita[0] + "º nó visitado: " + atual.livro);
            ordemVisita[0]++;
            preOrdemRecursivo(atual.esquerda, ordemVisita);
            preOrdemRecursivo(atual.direita, ordemVisita);
        }
    }

    public void posOrdem() {
        System.out.println("--- Percurso Pós-Ordem (ordem de visita dos nós) ---");
        int[] ordemVisita = {1};
        posOrdemRecursivo(raiz, ordemVisita);
    }

    private void posOrdemRecursivo(No atual, int[] ordemVisita) {
        if (atual != null) {
            posOrdemRecursivo(atual.esquerda, ordemVisita);
            posOrdemRecursivo(atual.direita, ordemVisita);
            System.out.println(ordemVisita[0] + "º nó visitado: " + atual.livro);
            ordemVisita[0]++;
        }
    }
}