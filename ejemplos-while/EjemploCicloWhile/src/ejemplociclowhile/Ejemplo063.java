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

        boolean bandera = true;

        while (bandera == true) {
            System.out.println("Estoy en el ciclo");

            String salir;
            System.out.println("Desea salir del ciclo. Ingrese  SI.");
            salir = entrada.nextLine();
            if (salir.equals("SI")) {
                bandera = false;
            }
        }

    }

}
/* 
Al ingresar -100 hace que el valor de bandera se convierta de "true" a "false" 
al realizar esto al regresar a la linea 27 "while" al ver el valor -100 sale 
del ciclo
*/