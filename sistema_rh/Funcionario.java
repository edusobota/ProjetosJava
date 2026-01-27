package sistema_rh;
public class Funcionario {

    private String nome;
    private int id;
    private double salario;
    public static int numeroDeFuncionarios = 0;

    public Funcionario(String nome, int id, double salario){
        this.nome = nome;
        this.id = id;
        this.salario = salario;
        numeroDeFuncionarios++;
    }

    public void setSalario(double salario){
        this.salario = salario;
    }

    public static void imprimirTotalFuncionarios(){
        System.out.println("O número de funcionarios é: " + numeroDeFuncionarios);
    }

    public String getNome(){
        return this.nome;
    }
    public int getId(){
        return this.id;
    }
    public double getSalario(){
        return this.salario;
    }

    @Override
    public String toString(){
        return "\nID: " + id + "\nNome: " + nome + "\nSalario: R$: " + salario;
    }
}