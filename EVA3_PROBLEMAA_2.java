/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_problemaa_2;

/**
 *
 * @author lujan
 */
public class EVA3_PROBLEMAA_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //PROBLEMA 2- PEQUEÑO Y GRANDE 
        int[] valores = new int[10];
        
        for (int i = 0; i < 10; i++) {
            valores[i] = (int)(Math.random()* 100);
            
        }
        System.out.println("ARREGLO: ");
        for (int i = 0; i < 10; i++) {
            System.out.println(valores[i]+" ");
            
        }
        System.out.println("");
        int min = valores[0];
        int max = valores[0];
        for (int i = 0; i < 10; i++) {
            System.out.println("EL MÁS PEQUEÑO: " + min);
            System.out.println("EL MÁS GRANDE: " + max);
        }
    }
    
}
