public class Revista extends Material {
    private int numeroEdicion;
    private String mesPublicacion;

    public Revista(String codigo, String titulo, String autor,
                   int anioPublicacion, int numeroPaginas, String estado,
                   int numeroEdicion, String mesPublicacion) {
        super(codigo, titulo, autor, anioPublicacion, numeroPaginas, estado);
        this.numeroEdicion = numeroEdicion;
        this.mesPublicacion = mesPublicacion;
    }

    public int getNumeroEdicion() { return numeroEdicion; }
    public String getMesPublicacion() { return mesPublicacion; }

    @Override
    public String toString() {
        return super.toString() + "\n - Revista: Edición " + numeroEdicion;
    }
}