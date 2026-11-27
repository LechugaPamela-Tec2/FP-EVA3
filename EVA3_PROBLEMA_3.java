/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_problema_3;

/**
 *
 * @author lujan
 */
public class EVA3_PROBLEMA_3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        /* CREAR UNA MATRIZ DE 5 X 5, LLENARLA CON VALORES ALEATORIOS. IMPRIMIR
        DE MANERA NORMAL Y LUEGO EN MANERA INVERSO.
        [3][5]      [9][7]
        [7][9] -->  [5][3]
        
        */
        
        int[][] matriz = new int[5][5];
        
        
        //5x5
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                matriz[i][j] = (int)(Math.random() * 10);
                
                
            }
            
        }
        System.out.println("MATRIZ NORMALECHON: ");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.println("[" + matriz[i][j] + "]");
                
            }
            System.out.println("");
            
        }
        System.out.println("MATRIZ INVERSA: ");
        for (int i = 4; i >=0 ; i--) {
            for (int j = 4; j >=0; j--) {
                System.out.println("[" + matriz[i][j] + "]");
                
            }
            System.out.println("");
            
        }
    }
    
}
