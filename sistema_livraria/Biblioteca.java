public class Biblioteca {
    public static void main(String[] args) {
        Autor jonas = new Autor("Jonas", "12345678901");
        Autor mateus = new Autor("Mateus", "0987654320");

        Estante estante = new Estante();

        Livro orka = new Livro("Orka", jonas, 25);
        Livro mahlet = new Livro("Mahlet", jonas, 75);
        Livro metamorfose = new Livro("Metamorfose", mateus, 100);

        // Testando limite da estante
        estante.guardar(new Livro[]{orka, orka, mahlet, metamorfose, metamorfose, orka});

        // Testando validações de preço
        orka.setPreco(-100);
        System.out.println("Preço pós tentativa de negativo: " + orka.getPreco());

        // Testando sobrecarga de métodos
        mahlet.atualizarPreco(23); // Porcentagem (Desconto)
        System.out.println("Preço com desconto: " + mahlet.getPreco());

        metamorfose.atualizarPreco(27.0); // Valor fixo

        // Testando varargs
        orka.venderLivros(2);
        metamorfose.venderLivros(3);

        // Relatório final
        estante.gerarRelatorio();
    }
}