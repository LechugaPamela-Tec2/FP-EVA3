/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_problema_2;

import java.util.Scanner;

/**
 *
 * @author lujan
 */
public class EVA3_PROBLEMA_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //PROBLEMA 2
        /* LLENAR UN ARREGLO DE 10 ELEMENTIS CON VALORES ALEATORIOS. IMPRIMIR EL MAS
        PEQUEÑO Y EL MAS GRANDE
        */
        
        
        int[] valores= new int[10];
        Scanner captu= new Scanner(System.in);
        int mayor = valores[0];
        int menor = valores[0];
        
        int valor;
        
        for (int i = 0; i < valores.length; i++) {
            valores[i] = (int)(Math.random()* 10);
        }
        System.out.println("ARREGLO: ");
        for (int i = 0; i < valores.length; i++) {
            System.out.println(valores [i] + " ");
            
        }
        System.out.println("");
        /*
        EL IF LO UTILZE PARA SACAR LOS MAYORES Y MENORES, SI EL VALORES ES MAYOR O 
        SI ES EL VALOR ES MENOR
        */
        for (int i = 0; i < valores.length; i++) {
            if(valores[i] > mayor){
                mayor = valores[i];
            }
            if(valores[i] < menor){
                menor = valores[i];
            }
            
        }
        System.out.println("VALOR MAS GRANDE:" + mayor);
        System.out.println("VALOR MAS PEQUEÑO: " + menor);
        
    }
    
}
