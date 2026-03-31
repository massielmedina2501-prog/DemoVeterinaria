import java.time.LocalDate;
import java.time.Month;
import java.time.temporal.ChronoUnit;

public class PacienteMascota {

    private String nombremascota;
    Especie especie;
    private int pesoideal;
    private String nombredueno;
    private LocalDate fechaproximavacuna;
    private static String NombreRedVeterinaria = "VetPlus";

    int anioActual = LocalDate.now().getYear();
    LocalDate fechaCaninos = LocalDate.of(anioActual, Month.APRIL, 15);
    LocalDate fechaFelinos = LocalDate.of(anioActual, Month.MAY, 10);
    LocalDate fechaExoticos = LocalDate.of(anioActual, Month.JUNE, 5);


    public PacienteMascota(String nombremascota, Especie especie, int pesoideal, String nombredueno, LocalDate fechaproximavacuna) {
        this.nombremascota = nombremascota;
        this.especie = especie;
        this.pesoideal = pesoideal;
        this.nombredueno = nombredueno;
        this.fechaproximavacuna = fechaproximavacuna;
    }


    public int DiasParaVacuna() {
        long dias = ChronoUnit.DAYS.between(LocalDate.now(), this.fechaproximavacuna);
        return (int) dias;
    }

    public static void ActualizarNombreRed(String Nuevonombre){
        NombreRedVeterinaria = Nuevonombre;
    }

    public String getNombremascota() {
        return nombremascota;
    }

    public String toString() {
        return "Mascota: " + nombremascota +
                ", Especie: " + especie +
                ", Peso ideal: " + pesoideal +
                ", Dueño: " + nombredueno +
                ", Proxima vacuna: " + fechaproximavacuna +
                ", Red: " + NombreRedVeterinaria;
    }
}
