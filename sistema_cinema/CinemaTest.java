package exercicios.oficina.sistema_cinema;

public class CinemaTest {
    public static void main(String[] args) {

        System.out.println(Cinema.getNomeFantasia());

        Filme filme = new Filme("Matrix", 16, 20.00);

        Sala sala = new Sala();

        sala.inicializar();
        sala.mostrarMapa();

        Cliente crianca = new Cliente("Enzo", 10);
        sala.reservarAssento("A1", crianca, filme); 
    
        Cliente adulto1 = new Cliente("Edu", 30);
        Ingresso i1 = sala.reservarAssento("A3", adulto1, filme); 
        if (i1 != null) i1.imprimir();
      
        Cliente adulto2 = new Cliente("John", 40);
        Ingresso i2 = sala.reservarAssento("E1", adulto2, filme);
        if (i2 != null) i2.imprimir();

        sala.reservarAssento("A3", adulto2, filme);

    
        sala.mostrarMapa();
    }
}