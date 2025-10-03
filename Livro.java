public class Livro {
    String titulo, autor;
    int paginas;

    public Livro(String autor, String titulo, int paginas){
    this.autor = autor;
    this.paginas = paginas;
    this.titulo = titulo;
    }

    public Livro(String titulo){
        this.titulo = titulo;
    }

    public void mostrarInfo(){
        System.out.println("Titulo: " + titulo + "\nAutor: " + autor + "\nPáginas: " + paginas);
    }
}