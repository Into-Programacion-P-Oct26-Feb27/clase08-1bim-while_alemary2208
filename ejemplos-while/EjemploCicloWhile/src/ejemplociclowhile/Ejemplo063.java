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
public class Ejemplo063 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        String pais;
        String capital;
        boolean bandera = true;
        String reporte = "";
        
        
        while (bandera == true) {
            System.out.println("Ingrese el nombre del Pais:");
            pais = entrada.nextLine();
            System.out.println("Ingrese el nombre de la capital:");
            capital = entrada.nextLine();
        
            reporte = String.format("%s%s\t%s\n", reporte, pais, capital);

            String salir;
            System.out.println("Desea salir del ciclo. SI / NO.");
            salir = entrada.nextLine();
            if (salir.equals("SI")) {
                bandera = false;
            }
             
            System.out.printf("%s\n", reporte);
            } 
        }

    }


/* 
Al ingresar -100 hace que el valor de bandera se convierta de "true" a "false" 
al realizar esto al regresar a la linea 27 "while" al ver el valor -100 sale 
del ciclo
*/