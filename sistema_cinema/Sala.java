package exercicios.oficina.sistema_cinema;

public class Sala {

    private String[][] assentos = new String[5][5];

    public void inicializar() {
        for (int i = 0; i < assentos.length; i++) {
            String[] letra = {"A", "B", "C", "D", "E"};

            for (int j = 0; j < assentos[i].length; j++) {
                this.assentos[i][j] = "[" + letra[i] + (j + 1) + "]";
            }
        }
    }

    public void mostrarMapa() {
        for (int i = 0; i < assentos.length; i++) {
            for (int j = 0; j < assentos[i].length; j++) {
                System.out.print(this.assentos[i][j]);
            }
            System.out.println();
        }
    }

    public Ingresso reservarAssento(String assentoEscolhido, Cliente cliente, Filme filme) {
        if (validaIdade(cliente, filme) == false) {
            return null;
        }

        String assento = formataAssento(assentoEscolhido);
        boolean encontrado = false;

        for (int i = 0; i < assentos.length; i++) {
            for (int j = 0; j < assentos[i].length; j++) {
                if (this.assentos[i][j].equals(assento)) {
                    encontrado = true;
                    return finalizaVendas(cliente, filme, assento, i, j);
                }
            }
        }
        if (!encontrado) {
            System.out.println("Assento indisponível ou inválido.");
            return null;
        }
        return null;
    }

    public Ingresso reservarAssento(String assentoEscolhido, Cliente cliente, Filme filme, boolean ehMeia) {
        if (validaIdade(cliente, filme) == false) return null;

        String assento = formataAssento(assentoEscolhido);
        boolean encontrado = false;

        for (int i = 0; i < assentos.length; i++) {
            for (int j = 0; j < assentos[i].length; j++) {
                if (this.assentos[i][j].equals(assento)) {
                    encontrado = true;
                    return finalizaVendas(cliente, filme, assento, i, j, ehMeia);
                }
            }
        }
        if (!encontrado) {
            System.out.println("Assento indisponível ou inválido.");
            return null;
        }
        return null;
    }

    public boolean validaIdade(Cliente cliente, Filme filme) {
        if (cliente.getIdade() >= filme.getFaixaEtaria()) {
            return true;
        }
        return false;
    }

    public String formataAssento(String assentoEscolhido) {
        String assento = assentoEscolhido.toUpperCase();
        String assentoFormatado = "[" + assento + "]";
        return assentoFormatado;
    }

    public double calculaPreco(int fileira, double preco) {
        switch (fileira) {
            case 0:
            case 1:
                return preco + (preco * 0.5); // VIP
            default:
                return preco;
        }
    }


    public Ingresso finalizaVendas(Cliente cliente, Filme filme, String assento, int i, int j) {
        double precoFinal = calculaPreco(i, filme.getPreco());
        this.assentos[i][j] = "[X ]";
        return new Ingresso(cliente, filme, assento, precoFinal);
    }

    public Ingresso finalizaVendas(Cliente cliente, Filme filme, String assento, int i, int j, boolean ehMeia) {
        double precoFinalMeia = calculaPreco(i, filme.getPreco());

        if (ehMeia) {
            precoFinalMeia = precoFinalMeia / 2;
        }

        this.assentos[i][j] = "[X ]";
        return new Ingresso(cliente, filme, assento, precoFinalMeia);
    }
}