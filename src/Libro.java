public class Libro extends Material {
    private String genero;
    private String editorial;

    public Libro(String codigo, String titulo, String autor,
                 int anioPublicacion, int numeroPaginas, String estado,
                 String genero, String editorial) {
        super(codigo, titulo, autor, anioPublicacion, numeroPaginas, estado);
        this.genero = genero;
        this.editorial = editorial;
    }

    public String getGenero() { return genero; }
    public String getEditorial() { return editorial; }

    @Override
    public String toString() {
        return super.toString() + "\n - Libro: " + genero;
    }
}