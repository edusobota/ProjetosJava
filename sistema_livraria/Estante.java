public class Estante {
    private Livro[] livrosArmazenados = new Livro[5];

    public void guardar(Livro[] livros) {
        for (Livro novoLivro : livros) {
            boolean guardado = false;

            for (int i = 0; i < livrosArmazenados.length; i++) {
                if (this.livrosArmazenados[i] == null) {
                    this.livrosArmazenados[i] = novoLivro;
                    System.out.println(novoLivro.getNome() + " | Guardado na posição " + (i + 1));
                    guardado = true;
                    break;
                }
            }

            if (!guardado) {
                System.out.println("Erro ao guardar, a estante está cheia para o livro: " + novoLivro.getNome());
            }
        }
    }

    public void gerarRelatorio() {
        System.out.println("Livros cadastrados: \n");

        for (Livro livros : livrosArmazenados) {
            if (livros != null) {
                System.out.println("Titulo: " + livros.getNome());
                System.out.println("Preço R$: " + livros.getPreco());

                if (livros.getAutor() != null) {
                    System.out.println("Autor: " + livros.getAutor().getNome());
                    System.out.println("\n");
                }
            }
        }
    }
}