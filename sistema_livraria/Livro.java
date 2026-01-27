public class Livro {
    private String nome;
    private double preco;
    private Autor autor;

    {
        System.out.println("--- Novo livro sendo catalogado ---");
    }

    public Livro(String nome, Autor autor) {
        this(nome, autor, 0);
    }

    public Livro(String nome, Autor autor, double preco) {
        this.nome = nome;
        this.autor = autor;
        this.setPreco(preco);
    }

    public void venderLivros(int... quantidades) {
        int totalLivrosVendidos = 0;

        for (int qtd : quantidades) {
            totalLivrosVendidos += qtd;
        }

        if (totalLivrosVendidos <= 3 || totalLivrosVendidos == 10) {
            double valorFinal = totalLivrosVendidos * this.preco;

            System.out.println("Venda realizada!");
            System.out.println("Livro: " + this.nome);
            System.out.println("Total de livros comprados: " + totalLivrosVendidos);
            System.out.println("Valor total a pagar R$: " + valorFinal);
            System.out.println("\n");
        } else {
            System.out.println("Só serão aceitas vendas de 1, 2, 3 ou 10 livros de uma vez!");
        }
    }

    public void atualizarPreco(double novoValor) {
        this.setPreco(novoValor);
    }

    public void atualizarPreco(int porcentagem) {
        double soma = 0;
        soma = (porcentagem * this.preco) / 100;
        setPreco(this.preco - soma);
    }

    public double getPreco() {
        return this.preco;
    }

    public void setPreco(double novoValor) {
        if (novoValor > 0) {
            this.preco = novoValor;
        }
    }

    public String getNome() {
        return this.nome;
    }

    public Autor getAutor() {
        return this.autor;
    }
}