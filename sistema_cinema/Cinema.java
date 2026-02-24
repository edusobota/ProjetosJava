package exercicios.oficina.sistema_cinema;

public class Cinema {
    
    private static String nomeFantasia = "Cinema Greenwood";

    static {
        System.out.println("--- Sistema Iniciando ---");
        System.out.println("Carregando configurações...");
    }

    public static String converterClassificacao(int idade) {
        if (idade == 0) return "Livre";
        return idade + " anos";
    }

    public static void setNomeFantasia(String nome) {
        Cinema.nomeFantasia = nome;
    }

    public static String getNomeFantasia() {
        return Cinema.nomeFantasia;
    }
}