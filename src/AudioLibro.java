public class AudioLibro extends Material {
    private int duracion;
    private String narrador;
    private String formato;

    public AudioLibro(String codigo, String titulo, String autor,
                      int anioPublicacion, int numeroPaginas, String estado,
                      int duracion, String narrador, String formato) {
        super(codigo, titulo, autor, anioPublicacion, numeroPaginas, estado);
        this.duracion = duracion;
        this.narrador = narrador;
        this.formato = formato;
    }

    public int getDuracion() { return duracion; }
    public String getNarrador() { return narrador; }
    public String getFormato() { return formato; }

    @Override
    public String toString() {
        return super.toString() + "\n - Audiolibro: " + duracion + " min";
    }
}