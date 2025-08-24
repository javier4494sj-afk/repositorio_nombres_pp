
package proyecto.parcial;

import java.util.Scanner;

public class ProyectoParcial {
    public static void main(String[] args) {
        // Declaración de variables
        String empleado;
        double ht, th, sb, d, sn;

        // Creando el objeto lectura
        Scanner lectura = new Scanner(System.in);

        // Entrada de datos
        System.out.print("Nombre de empleado: ");
        empleado = lectura.next();

        System.out.print("Horas trabajadas: ");
        ht = lectura.nextDouble();

        System.out.print("Tarifa por hora: ");
        th = lectura.nextDouble();

        // Proceso de datos
        sb = ht * th;       // sueldo bruto
        d = sb * 0.13;      // descuento (13%)
        sn = sb - d;        // sueldo neto

        // Salida de datos
        System.out.println("Sueldo bruto: " + sb);
        System.out.println("Descuento: " + d);
        System.out.println("Sueldo neto: " + sn);

        // Cerrar scanner
        lectura.close();
    }
}
