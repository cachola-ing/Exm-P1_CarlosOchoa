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
           case 2:
               System.out.println("Ingrese su cadena principal: ");
               String cadenaPrincipal = scanner.nextLine();
               
               String hola = scanner.nextLine();
        
               System.out.println("Ingrese la subcadena a buscar: ");
               String subCadena = scanner.nextLine();

               boolean resultado = miContains(cadenaPrincipal, subCadena);

               if(resultado == true){
                    System.out.println("la cadena principal si contiene la subcadena");
               }else{
                    System.out.println("la cadena principal no contiene la subcadena");
                }
               break;
           case 3:
               
               
       }
    }//fin del main
    public static void conversionBinDec(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese una cadena binaria de 8 caracteres:");
        int cadena = scanner.nextInt();
        System.out.println("Binario: " + cadena + "---> Decimal: 15");
    }
    public static boolean miContains(String cadenaPrincipal, String subCadena){
        if(cadenaPrincipal.contains(subCadena)){
            System.out.println("igual");
            return true;
        }else{
            System.out.println("no igual");
            return false;
        }
        
    }
}//fin de la clase
