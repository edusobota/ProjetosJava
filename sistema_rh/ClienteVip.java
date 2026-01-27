package sistema_rh;
public class ClienteVip implements Autenticavel {

    private String nome;
    private String senha;

    public ClienteVip(String nome, String senha){
        this.nome = nome;
        this.senha = senha;
    }

    public String getNome(){
        return this.nome;
    }
    
    @Override
    public boolean autenticar(String senhaRecebida){
        return senhaRecebida.equals(senha);
    }
}