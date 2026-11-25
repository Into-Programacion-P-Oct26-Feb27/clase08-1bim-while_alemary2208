/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ejemplociclowhile;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejemplo051 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        int limite = 3;
        int contador = 1;
        double suma_total = 0;

        double promedio_final;
        double calificacion;
        
        String nombre_Estudiante;
        String apellido_Estudiante;
        
        System.out.println("Ingrese las notas de los estudiantes de su "
                + "materia");
        
        System.out.println("Ingrese el nombre del Estudiante: ");
        nombre_Estudiante = entrada.nextLine();
        
        System.out.println("Ingrese el apellido del Estudiante: ");
        apellido_Estudiante = entrada.nextLine();
        
        String cadena_final = "Las notas ingresadas son:\n";
        
        cadena_final = String.format("%sEl nombre del Estudiante es:%s\n",
                cadena_final, nombre_Estudiante);
        cadena_final = String.format("%sEl apellido del Estudiante es:%s\n",
                cadena_final, apellido_Estudiante);
        
        while (contador <= limite) {
            System.out.printf("Ingrese calificación "
                    + "número %d\n", contador);
            calificacion = entrada.nextDouble();
            cadena_final = String.format("%s%.1f\n",
                cadena_final, calificacion);
            suma_total = suma_total + calificacion;
            // contador
            contador = contador + 1;
        }

        cadena_final = String.format("%sLa suma de notas es:%.1f\n",
                cadena_final, suma_total);

        promedio_final = suma_total / limite;

        cadena_final = String.format("%sPromedio es: %.2f\n",
                cadena_final, promedio_final);
        
        

        System.out.printf("%s\n", cadena_final);

    }
}
/*
La variable "cadena_final" recibe los resultados de la suma, el promedio
y las notas que ingresamos ya calculados y los convierte 
en texto para darles formato.
*/