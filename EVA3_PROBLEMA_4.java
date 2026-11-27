/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_problema_4;

import java.util.Scanner;

/**
 *
 * @author lujan
 */
public class EVA3_PROBLEMA_4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        /*
        PROBLEMA 4 
        CAPTURAR LA ASISTENCIA DIRIA DE 3 ESTUDIANTES DURANTE UN SEMANA
        (LUNES A VIERNES), LA ASISTENCIA SE INDICA CON UN 1 (UNO), LA INASISTENCIA
        CON 0 (CERO), PARA CADA ESSTUDIANTE INDICAR LA CANTIDAD DE ASISTENCIAS E INASISTENCIAS.
        */
        
        Scanner captu = new Scanner(System.in);
        int[][] asistencia = new int[3][5];
        
        
        System.out.println("------TABLA DE ASISTENCIAS E INASISTENCIAS---------");
        for (int i = 0; i < 3; i++) {
            System.out.println("ESTUDIANTE " + (i +1)+ ":");
            for (int j = 0; j < 5; j++) {
                System.out.println("DIA" + (j+1) + " (1= ASIS, 0= INASIS): ");
                asistencia[i][j] = captu.nextInt();
                
                
            }
            
        }
    }
    
}
