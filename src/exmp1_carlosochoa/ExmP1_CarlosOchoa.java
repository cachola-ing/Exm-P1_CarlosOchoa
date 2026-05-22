/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exmp1_carlosochoa;

import java.util.Scanner;

/**
 *
 * @author Carlos Antonio
 */
public class ExmP1_CarlosOchoa {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("===MENU===");
        System.out.println("1.Conversion de Binario a Decimal");
        System.out.println("2.Mi Contains()");
        System.out.println("3.Reemplazo de Palabras");
        System.out.println("Ingrese una opcion para continuar: ");
        
       int opcion = scanner.nextInt();
       switch(opcion){
           case 1:
               conversionBinDec();
               break;
       }
    }//fin del main
    public static void conversionBinDec(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese una cadena binaria de 8 caracteres:");
        int cadena = scanner.nextInt();
        System.out.println("Binario: " + cadena + "---> Decimal: 15");
    }
}//fin de la clase
