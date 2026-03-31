import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.Month;

public class DemoVeterinaria {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<PacienteMascota> lista = new ArrayList<>();

        System.out.println("=== INGRESO DE PACIENTES ===");

        for (Especie esp : Especie.values()) {
            System.out.println("\nIngrese datos para un paciente " + esp);

            System.out.print("Nombre mascota: ");
            String nombreMascota = sc.nextLine();

            System.out.print("Peso ideal: ");
            int peso = sc.nextInt();
            sc.nextLine();

            System.out.print("Nombre dueño: ");
            String duenio = sc.nextLine();


            int anioActual = LocalDate.now().getYear();
            LocalDate fechaVacuna = null;

            switch (esp) {
                case CANINO:
                    fechaVacuna = LocalDate.of(anioActual, Month.APRIL, 15);
                    break;
                case FELINO:
                    fechaVacuna = LocalDate.of(anioActual, Month.MAY, 10);
                    break;
                case EXOTICO:
                    fechaVacuna = LocalDate.of(anioActual, Month.JUNE, 5);
                    break;
            }

            PacienteMascota p = new PacienteMascota(nombreMascota, esp, peso, duenio, fechaVacuna);

            lista.add(p);
        }


        int opcion;
        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Listar pacientes");
            System.out.println("2. Dias para vacuna");
            System.out.println("3. Actualizar nombre red");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.println("\n=== LISTA DE PACIENTES ===");
                    for (PacienteMascota p : lista) {
                        System.out.println(p); // usa toString
                    }
                    break;

                case 2:
                    System.out.println("\n=== DIAS PARA VACUNA ===");
                    for (PacienteMascota p : lista) {
                        System.out.println("Mascota: " + p.getNombremascota());
                        System.out.println("Dias restantes: " + p.DiasParaVacuna());
                    }
                    break;

                case 3:
                    PacienteMascota.ActualizarNombreRed("Letirinaria");
                    System.out.println("Nombre actualizado a Letirinaria");
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion invalida");
            }

        } while (opcion != 0);

    }
}