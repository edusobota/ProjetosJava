import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Banco {

    public static void main(String[] args) {

        ContaPoupanca conta1 = new ContaPoupanca("Eduardo", 1366);
        ContaCorrente conta2 = new ContaCorrente("Pedro", 7070, 10);

        ArrayList<Conta> usuarios = new ArrayList<>();
        usuarios.add(conta1);
        usuarios.add(conta2);

        for (int i = 0; i < usuarios.size(); i++) {
            Conta contaAtual = usuarios.get(i);
            contaAtual.depositar(1000);

            try {
                System.out.println("Tentando Sacar 1500 na conta com 1000 \n");
                contaAtual.sacar(1500);
                System.out.println("Sucesso!");
            } catch (Exception e) {
                System.out.println("Não foi possível sacar!");
            }

            if (usuarios.get(i) instanceof Autenticacao) {
                Autenticacao contaAutenticada = (Autenticacao) usuarios.get(i);
                System.out.println("Autenticação: " + contaAutenticada.autenticar("21"));
            }
        }

        salvarDados(usuarios);
    }

    public static void salvarDados(ArrayList<Conta> listaContas) {
        try {
            FileWriter escritor = new FileWriter("Contas.txt");

            for (int i = 0; i < listaContas.size(); i++) {
                String linha = "";
                Conta contaAtual = listaContas.get(i);

                if (contaAtual instanceof ContaPoupanca) {
                    linha = "POUPANÇA;";
                } else {
                    linha = "CORRENTE;";
                }

                linha += contaAtual.getTitular() + ";" + contaAtual.getNumero() + ";" + contaAtual.getSaldo();
                escritor.write(linha + "\n");
            }
            
            escritor.close(); 
            System.out.println("Arquivo salvo com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
    } 
}