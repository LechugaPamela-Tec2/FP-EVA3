/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_promblemaaa_5;

import java.util.Scanner;

/**
 *
 * @author lujan
 */
public class EVA3_PROMBLEMAAA_5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //PROBLEMA 5
        // 5 CIUDADES
        // 7 DIAS
        
        Scanner captu= new Scanner(System.in);
        
        String[] ciudades = {"CHIHUAHUA","JUAREZ","DELICIAS","CUAUHTEMOC","PARRAL"};
        double[][] temperaturas = new double[5][7];
        double[] promedios = new double[5];
        
        
        for (int i = 0; i < ciudades.length; i++) {
            System.out.println("--" + ciudades[i] + "---");
            double suma = 0;
            for (int j = 0; j < 7; j++) {
                System.out.println("TEMPERATURA " + (j+1) + ": ");
                temperaturas[i][j] = captu.nextDouble();
                suma += temperaturas[i][j];
                
            }
            promedios[i] = suma / 7;
        }
        System.out.println("******PROMEDIOS DE TEMPERARURA*******");
        for (int i = 0; i < ciudades.length; i++) {
            System.out.println("CUIDAD:   PROMEDIO:    ", ciudades[i], promedios[i]);
            
        }
        System.out.println("");
    }
    
}
