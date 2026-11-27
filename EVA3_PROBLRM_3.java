/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_problrm_3;

/**
 *
 * @author lujan
 */
public class EVA3_PROBLRM_3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        //PROBLEMA 3
        //MATRIZ 5X5 NORMAL Y INBVERSA
        
        int[][] matriz= new int[5][5];
        
        
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                matriz[i][j] = (int)(Math.random()* 10);
            }
       
        }
        System.out.println("MATRIZ NORMAL: ");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.println("[" + matriz[i][j] + "]");
                
            }
            System.out.println("");
            
        }
        System.out.println("MATRIZ INVERSA");
        for (int i = 0; i >= 0; i--) {
            for (int j = 0; j >= 0; j--) {
                System.out.println("[" + matriz[i][j] + "]");
                
            }
            System.out.println("");
        }
    }
    
}
