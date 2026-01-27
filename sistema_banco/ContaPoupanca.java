public class ContaPoupanca extends Conta  {

    public ContaPoupanca(String titular, int numero){
        super(titular, numero);
    }
    
    @Override
    public void sacar(double valor){
        if(valor <= this.saldo){
           this.saldo -= valor;
           System.out.println("Saque de R$: " + valor + " realizado, em conta possui R$: " + this.saldo + "\n");
        } else {
            throw new RuntimeException("Saldo insuficiente para saque de R$ " + valor + "\n");
        }
    }
}