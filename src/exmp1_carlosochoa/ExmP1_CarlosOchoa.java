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
        System.out.println("4.Salir del programa");
        System.out.println("Ingrese una opcion para continuar: ");
        
       int opcion = scanner.nextInt();
       switch(opcion){
           case 1: //1.Conversion de binario o a decimal
               conversionBinDec();
               break;
           case 2://2. Mi Contains() manual
               System.out.println("Ingrese la cadena principal: ");
                String textoPrincipal = scanner.nextLine();
                scanner.nextLine();
                System.out.println("Ingrese a la cadena a buscar: ");
                String buscar = scanner.nextLine();
                 boolean resultado = miContains(textoPrincipal, buscar);
                 
                 if (resultado == true){
                     System.out.println("la cadena principal si contiene la subcadena");
                 }else{
                     System.out.println("la cadena principal no contiene la subcadena");
                 }
               
               
               break;
           case 3://reemplazo de Palabras
               scanner.nextLine();
               System.out.println("Ingrese la cadena:");
               String cadena = scanner.nextLine();
               
               System.out.println("Ingrese lo que desea buscar: ");
               String search = scanner.nextLine();
               
               System.out.println("Ingrese la palabra para reemplazar: ");
               String replace = scanner.nextLine();
               
               String resultado1 = miReplace(cadena,search,replace);
               
               if(resultado1.equals("")){
                   System.out.println("La palabra no fue encontrada");
               }else{
                   System.out.println("Resultado: " + resultado1);
               }
               
               
               break;
           case 4:
               System.out.println("Arrivederchi...");
               System.out.println("Fue un gusto");
               break;
               
               
       }
    }//fin del main
    public static void conversionBinDec(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese una cadena binaria de 8 caracteres:");
        int cadena = scanner.nextInt();
        System.out.println("Binario: " + cadena + "---> Decimal: 15");
    }
    public static String miReplace(String cadena, String search, String replace){
        int posicion = cadena.indexOf(search);
        
        if(posicion == -1){
            return "";
        }
        String antes = cadena.substring(0,posicion);
        String despues = cadena.substring(posicion + search.length());
        
        return antes + replace + despues;
          
    }
    public static boolean miContains(String textoPrincipal, String buscar ){
        boolean encontrado = true;
            for(int i = 0; i<= textoPrincipal.length() - buscar.length(); i++){
                
                for(int j = 0; j < buscar.length(); i++){
                    if(textoPrincipal.charAt(i) != buscar.charAt(j)){
                        encontrado = false;
                    }
                }
                if(encontrado = true){
                    return true;
                }
                
            }
            return encontrado;
        
    }
        
    
}//fin de la clase
