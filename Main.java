import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        System.out.println("==========================================");
        System.out.println("   SISTEMA DE VEHICULOS - ZEA MATHIAS   ");
        System.out.println("==========================================\n");

        while (opcion != 4) {

            System.out.println("Selecciona un vehiculo:");
            System.out.println("1. Auto    (max 300 km/h)");
            System.out.println("2. Moto    (max 300 km/h)");
            System.out.println("3. Avion   (max 1000 km/h)");
            System.out.println("4. Salir");
            System.out.print("\nIngresa tu opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            if (opcion == 4) {
                System.out.println("\nHasta luego! ");
                break;
            }

            if (opcion < 1 || opcion > 4) {
                System.out.println(" Opcion invalida, intenta de nuevo.\n");
                continue;
            }

            System.out.print("Ingresa la marca: ");
            String marca = scanner.nextLine();

            System.out.print("Ingresa la velocidad maxima (km/h): ");
            int velocidad = scanner.nextInt();
            scanner.nextLine();

            // Validacion de velocidad por tipo de vehiculo
            if (opcion == 1 && (velocidad <= 0 || velocidad > 300)) {
                System.out.println(" Un Auto debe tener entre 1 y 300 km/h.\n");
                continue;
            }

            if (opcion == 2 && (velocidad <= 0 || velocidad > 300)) {
                System.out.println(" Una Moto debe tener entre 1 y 300 km/h.\n");
                continue;
            }

            if (opcion == 3 && (velocidad <= 0 || velocidad > 1000)) {
                System.out.println(" Un Avion debe tener entre 1 y 1000 km/h.\n");
                continue;
            }

            // Polimorfismo en accion
            Vehiculo v = null;

            switch (opcion) {
                case 1:
                    v = new Auto(marca, velocidad);
                    break;
                case 2:
                    v = new Moto(marca, velocidad);
                    break;
                case 3:
                    v = new Avion(marca, velocidad);
                    break;
            }

            System.out.println("\n--- Informacion del vehiculo ---");
            v.mostrarInfo();
            v.mover();
            v.tipoCombustible();
            System.out.println("================================\n");
        }

        scanner.close();
    }
}
