package proyecto.parcial;

import java.util.Scanner;

public class ProyectoParcial {
    public static void main(String[] args) {
        // Declaración de variables
        String empleado, seguro;
        double ht, th, sb, d, sn;

        // Creando el objeto lectura
        Scanner lectura = new Scanner(System.in);

        // Entrada de datos
        System.out.print("Nombre del empleado: ");
        lectura.nextLine(); // Limpia buffer
        empleado = lectura.nextLine();

        System.out.print("Horas trabajadas: ");
        ht = lectura.nextDouble();

        System.out.print("Tarifa por hora: ");
        th = lectura.nextDouble();

        lectura.nextLine(); // Limpia buffer
        System.out.print("Tipo de seguro (EPS / SIS): ");
        seguro = lectura.nextLine();

        // Proceso de datos
        sb = ht * th;       // sueldo bruto
        d = sb * 0.13;      // descuento (13%)
        sn = sb - d;        // sueldo neto

        // Salida de datos
        System.out.println("\n--- Resultados ---");
        System.out.printf("Empleado: %s%n", empleado);
        System.out.printf("Sueldo bruto: %.2f%n", sb);
        System.out.printf("Descuento: %.2f%n", d);
        System.out.printf("Sueldo neto: %.2f%n", sn);
        System.out.printf("Tipo de Seguro: %s%n", seguro);

        // Cerrar scanner
        lectura.close();
    }
}