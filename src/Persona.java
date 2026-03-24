public class Persona {
    private String nombre;
    private String identificacion;
    private int celular;
    private String direccion;

    public Persona(String nombre, String identificacion, int celular, String direccion) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.celular = celular;
        this.direccion = direccion;
    }

    public String getNombre() { return nombre; }
    public String getIdentificacion() { return identificacion; }
    public int getCelular() { return celular; }
    public String getDireccion() { return direccion; }

    @Override
    public String toString() {
        return nombre + " - " + identificacion;
    }
}