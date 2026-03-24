import java.time.LocalDate;

public class MyApp {
    public static void main(String[] args) {

        // Creamos a una persona
        Persona persona1 = new Persona(
                "Cristian Gutierrez",
                "INE12345",
                551234567,
                "CDMX"
        );

        // Creamos materiales
        Libro libro1 = new Libro(
                "L001", "El Quijote", "Cervantes",
                1605, 500, "Disponible",
                "Novela", "Planeta"
        );

        Revista revista1 = new Revista(
                "R001", "National Geographic", "Varios",
                2024, 80, "Disponible",
                150, "Marzo"
        );

        AudioLibro audio1 = new AudioLibro(
                "A001", "Hábitos Atómicos", "James Clear",
                2018, 200, "Disponible",
                300, "Juan Pérez", "MP3"
        );

        // Creamos un préstamo
        Prestamo prestamo1 = new Prestamo(LocalDate.now(), persona1);

        // Prestamos materiales
        prestamo1.prestarMaterial(libro1);
        prestamo1.prestarMaterial(revista1);
        prestamo1.prestarMaterial(audio1);

        // Aqui intentaremos prestar un cuarto Material (debe fallar)
        Libro libro2 = new Libro(
                "L002", "1984", "Orwell",
                1949, 300, "Disponible",
                "Distopía", "Debolsillo"
        );
        prestamo1.prestarMaterial(libro2);

        // Mostramos la información del préstamo
        System.out.println("\n=== INFORMACIÓN DEL PRÉSTAMO ===");
        System.out.println(prestamo1.mostrarInformacion());

        // Devolvemos un material para ver su info
        prestamo1.devolverMaterial(libro1);

        // Mostramos el material después de devolver
        System.out.println("\n=== DESPUÉS DE DEVOLVER UN MATERIAL ===");
        System.out.println(prestamo1.mostrarInformacion());

        // Por ultimo vemos el estado del material
        System.out.println("\nEstado de libro1: " + libro1.getEstado());
    }
}
