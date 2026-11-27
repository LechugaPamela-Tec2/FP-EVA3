/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_22_areas;

import java.util.Scanner;

/**
 *
 * @author lujan
 */
public class EVA3_22_AREAS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        /*
        1. CIRCULO
        2. RECTANGULO
        3. TRIÁNGULO
        
        
        CALCULAR AREAS, USAR METODOS PARA EL CALCULO DEL AREA DE CADA FIGURA. SOLICITAR LOS
        DATOS LA USUARIO (FIGURA Y VARIABLES DE LA FORMULA --> ÁREA, BASE, ETC)
        
        */
        String[] menu = {"circulo","Rectangulo","Triangulo","Salir"};
        int valor;
        do{
            System.out.println("******MENÚ FÓRMULAS********");
            imprimr(menu);
             valor = capturarEntero("SELECCIONA LA OPCION");
             switch(valor){
                 case 1://circulo
                     circulo();
                 case 2://rectangulo
                     rectangulo();
                     break;
                 
             }
            
        }while(valor != 4);
        
        
        
    }
    public static double imprimr(String[] arreglo){
        for (int i = 0; i < arreglo.length; i++) {
            System.out.println( (i+1) +". " + arreglo[i]);
            
        }
        System.out.println("");
    }
    public static double capturarDouble(String mensaje ){
        Scanner captu = new Scanner(System.in);
        System.out.println(mensaje);
        double valor = captu.nextDouble();
        return valor;
        
    }
    public static void circulo(){
        System.out.println("******CALCUÑAR AREA DEL CIRCULO++****");
        double radio = capturarDouble("CAPTURA EL RADIO DEL CIRCULO");
        double area = Math.PI + Math.pow(radio,2);
        System.out.println("EL AREA DEL CIRCULO ES:" + area);
    }
     public static void rectangulo(){
        System.out.println("******CALCUÑAR AREA DEL CIRCULO++****");
        double base = capturarDouble("CAPTURA EL BASE DEL RECTANGULO");
        double altura = capturarDouble("CAPTURA EL BASE DEL RECTANGULO");
        double area = base * altura;
        System.out.println("EL AREA DEL CIRCULO ES:" + area);
    
}
