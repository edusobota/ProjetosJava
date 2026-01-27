package sistema_midia;

public class Musica extends Midia implements ConteudoSensivel {

    private String senhaMusica = "admin";
    private String duracao;

    public Musica(String titulo, String diretor, String duracao){
        super(titulo, diretor);
        this.duracao = duracao;
    }

    @Override
    public boolean autenticar(String senha){
        return senhaMusica.equals(senha);
    }

    public String getDuracao(){
        return this.duracao;
    }

    @Override
    public void reproduzir(){
        System.out.println("Reproduzindo: [" + getTitulo() + "] Diretor: [" + getDiretor() + "] Duração: [" + duracao + "].");
    }
}