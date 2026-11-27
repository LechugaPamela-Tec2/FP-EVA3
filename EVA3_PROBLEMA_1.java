/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_problema_1;

import java.util.Scanner;

/**
 *
 * @author lujan
 */
public class EVA3_PROBLEMA_1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //PROBLEMA 1
        /* LLENAR UN ARREGLO DE 10 ELEMENTOS CON VALORES ALEATORIOS
        (ENTRE 0 Y 9). SOLICITAR UN VALOR AL USUARIO Y MOSTRARLE CUANTAS VECESES
        EL VALOR SE REPITE DENTRO DEL ARREGLO
        
        */
        
        int[] arreglo= new int[10];
        Scanner captu= new Scanner(System.in);
        
        int valor;
         
        for (int i = 0; i < arreglo.length; i++) {
            arreglo[i] = (int)(Math.random()* 10);
             
         
        }
        
        for (int i = 0; i < 10; i++) {
             System.out.println("[" + arreglo[i] + "]");
        }
        do{
            System.out.println("INGRESA UN VALOR DEL 0 AL 9: ");
            valor = captu.nextInt();
            captu.nextLine();
            
            int conta = 0;
             for (int i = 0; i < arreglo.length; i++) {
                if(valor == arreglo[i]){
                    conta++;
                 System.out.println("EL VALOR " + valor + "SE REPITE " + conta + " VECES EL ARREGLO");
                 
                 break;
                }   
             }
        }while(true);
        
    }
    
}
