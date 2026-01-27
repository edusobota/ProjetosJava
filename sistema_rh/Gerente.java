package sistema_rh;
public class Gerente extends Funcionario implements Autenticavel {

    private double bonus;
    private String senhaSecreta = "12345";

    public Gerente(String nome, int id, double salario, double bonus){
        super(nome, id, salario);
        this.bonus = bonus;
    }

    public double getBonus(){
        return this.bonus;  
    }

    @Override
    public String toString(){
        return super.toString() + "\nBonus R$: " + bonus;
    }

    @Override
    public boolean autenticar(String senha){
        return senha.equals(senhaSecreta);
    }
}