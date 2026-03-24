import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Prestamo {
    private LocalDate fechaSolicitud;
    private LocalDate fechaDevolucion;
    private List<Material> material;
    private Persona persona;

    public Prestamo(LocalDate fechaSolicitud, Persona persona) {
        this.fechaSolicitud = fechaSolicitud;
        this.fechaDevolucion = fechaSolicitud.plusDays(1);
        this.material = new ArrayList<>();
        this.persona = persona;
    }

    public LocalDate getFechaSolicitud() { return fechaSolicitud; }
    public LocalDate getFechaDevolucion() { return fechaDevolucion; }

    public void prestarMaterial(Material m) {
        if (material.size() < 3) { // límite
            if (m.getEstado().equals("Disponible")) {
                m.setEstado("Prestado");
                material.add(m);
            } else {
                System.out.println("Material no disponible");
            }
        } else {
            System.out.println("No puedes prestar más de 3 materiales");
        }
    }

    public void devolverMaterial(Material m) {
        if (material.contains(m)) {
            m.setEstado("Disponible");
            material.remove(m);
        }
    }

    public String mostrarInformacion() {
        return toString();
    }

    @Override
    public String toString() {
        return "Prestamo de: " + persona.getNombre() +
                "\nFecha: " + fechaSolicitud +
                "\nMateriales: " + material;
    }
}