public class ContaCorrente extends Conta implements Autenticacao {

    private String senha = "12345";
    private double limite;

    public ContaCorrente(String titular, int numero, double limite){
        super(titular, numero);
        this.limite = limite;
    }

    @Override
    public boolean autenticar(String senha){
        return this.senha.equals(senha);
    }

    public void setLimite(double limite){
        this.limite = limite;
    }

    @Override
    public void sacar(double valor){
        if(valor <= this.saldo + limite){
            this.saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado, saldo R$ " + this.saldo);
            
        } else {
            throw new RuntimeException("Saque negado, pois seu saldo é: " + this.saldo + " e seu limite R$ " + limite);
        }
    }
}