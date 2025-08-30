public class Libro {

    String titulo;
    String autor;
    int numPaginas;

    public Libro(String titulo, String autor, int numPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numPaginas = numPaginas;
    }

    public String descripcion() {
        return "Título: " + titulo + ", Autor: " + autor + ", Páginas: " + numPaginas;
    }
}
