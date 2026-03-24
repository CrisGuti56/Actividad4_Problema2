public class Material {
    private String codigo;
    private String titulo;
    private String autor;
    private int anioPublicacion;
    private int numeroPaginas;
    private String estado;

    public Material(String codigo, String titulo, String autor,
                    int anioPublicacion, int numeroPaginas, String estado) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.numeroPaginas = numeroPaginas;
        this.estado = estado;
    }

    public String getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAnioPublicacion() { return anioPublicacion; }
    public int getNumeroPaginas() { return numeroPaginas; }
    public String getEstado() { return estado; }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return titulo + " (" + estado + ")";
    }
}