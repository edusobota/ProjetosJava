package exercicios.oficina.sistema_cinema;

public class Filme {
    
    private String nome;
    private double preco;
    private int faixaEtaria = 0;

    public Filme(String nome, int faixaEtaria, double preco) {
        this.nome = nome;
        this.faixaEtaria = faixaEtaria;
        this.preco = preco;
    }

    public void cartaz() {
        String texto = Cinema.converterClassificacao(this.faixaEtaria);
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        System.out.println("Filme: " + this.nome);
        System.out.println("Faixa etaria: " + texto);
        System.out.println("Valor R$: " + this.preco);
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
    }

    public void setFilme(String novoFilme) {
        this.nome = novoFilme;
    }

    public String getFilme() {
        return this.nome;
    }

    public void setFaixaEtaria(int idade) {
        this.faixaEtaria = idade;
    }

    public int getFaixaEtaria() {
        return this.faixaEtaria;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public double getPreco() {
        return this.preco;
    }
}