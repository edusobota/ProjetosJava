package sistema_midia;

public abstract class Midia {

    private String titulo;
    private String diretor;

    public Midia(String titulo, String diretor){
        this.titulo = titulo;
        this.diretor = diretor;
    }

    public String getDiretor(){
        return this.diretor;
    }

    public String getTitulo(){
        return this.titulo;
    }

    public abstract void reproduzir();
}