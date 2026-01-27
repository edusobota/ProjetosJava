package sistema_rh;
public class SistemaRH {
    
    public static void main(String[] args){

        Autenticavel clienteVip = new ClienteVip("Maria", "12345");
        Autenticavel gerente = new Gerente("Oswaldo", 10100, 7849, 1200);

        Autenticavel[] listaLogin = new Autenticavel[2];
        listaLogin[0] = clienteVip;
        listaLogin[1] = gerente;

       for(int i = 0; i < listaLogin.length; i++){
            System.out.println("Autenticação realizada: " + listaLogin[i].autenticar("12345"));
        }
       
       Funcionario.imprimirTotalFuncionarios();
    }
}