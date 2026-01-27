package sistema_midia;

public class Filme extends Midia implements ConteudoSensivel {

    private String senhaFilme = "admin";
    private String duracao;
    private String genero;

    public Filme(String titulo, String diretor, String duracao, String genero){
        super(titulo, diretor);
        this.duracao = duracao;
        this.genero = genero;
    }

    @Override
    public boolean autenticar(String senha){
        return senhaFilme.equals(senha);
    }

    public String getDuracao(){
        return this.duracao;
    }

    public String getGenero(){
        return this.genero;
    }

    @Override
    public void reproduzir(){
        System.out.println("Exibindo: [" + getTitulo() + "] Diretor: [" + getDiretor() + "] Duração: [" + duracao + "] Gênero: [" + genero + "].");
    }   
}