public abstract class Conta {

    private String titular;
    private int numero;
    protected double saldo;

    public Conta(String titular, int numero){
        this.titular = titular;
        this.numero = numero;
        this.saldo = 0.0;
    }

    public String getTitular(){
        return this.titular;
    }

    public int getNumero(){
        return this.numero;
    }
    
    public double getSaldo(){
        return this.saldo;
    }

    @Override
    public String toString() {
        return "Conta " + numero + " - Titular: " + titular + " (Saldo: R$ " + saldo + ")";
    }

    public void depositar(double valor){
        this.saldo += valor;
    }

    public abstract void sacar(double valor);
}