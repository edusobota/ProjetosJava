package sistema_midia;

import java.util.ArrayList;
import java.util.List;

public class SistemaMidia {

    public static void main(String[] args){
        
        Filme filme1 = new Filme("Se Beber, Não Case", "William Robins", "2h", "Comédia");
        Filme filme2 = new Filme("A Divina Comédia", "Robert Segan", "1h43", "Histórico");
        Musica musica1 = new Musica("Patlamaya Devam", "Isyan Tetick", "2m23");

        List<Midia> meuArmazenamento = new ArrayList<>();

        meuArmazenamento.add(filme1);
        meuArmazenamento.add(filme2);
        meuArmazenamento.add(musica1);

        for(int i = 0; i < meuArmazenamento.size(); i++){

            if(meuArmazenamento.get(i) instanceof ConteudoSensivel){

                ConteudoSensivel teste = (ConteudoSensivel) meuArmazenamento.get(i);

                System.out.println("Acesso autorizado: " + teste.autenticar("admin"));
            }
            
            meuArmazenamento.get(i).reproduzir();
        }
    }
}