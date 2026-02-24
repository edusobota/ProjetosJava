package exercicios.oficina.sistema_cinema;

public class Ingresso {

    private Filme filme;
    private Cliente cliente;
    private String assento;
    private double valor;

    public Ingresso(Cliente cliente, Filme filme, String assento, double valor) {
        this.filme = filme;
        this.cliente = cliente;
        this.assento = assento;
        this.valor = valor;
    }

    public void imprimir() {
        String texto = Cinema.converterClassificacao(filme.getFaixaEtaria());

        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        System.out.println("       " + Cinema.getNomeFantasia());
        System.out.println("Filme: " + filme.getFilme());
        System.out.println("Classificação: " + texto);
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Assento: " + assento);
        System.out.println("Valor R$: " + valor);
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
    }
}