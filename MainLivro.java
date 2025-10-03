public class MainLivro {
    public static void main(String[] args) {
        Livro livro = new Livro("Piratas do Caribe");
        Livro livro1 = new Livro("Cass Nuns", "No fim do mundo", 200);

        livro.mostrarInfo();

        System.out.println();

        livro1.mostrarInfo();
    }
}
