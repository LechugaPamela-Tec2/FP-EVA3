/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_21_temperaturas;

import java.util.Scanner;

/**
 *
 * @author lujan
 */
public class EVA3_21_TEMPERATURAS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        double centi = capturarTemp("CAPTURA LOS GRADOS CENTIGRADOS"); 
        
        //USO EL VALOR, PERO NO LO GUARDO
        System.out.println(centi + "C° =" + convertirCaf(centi) + "°F" );
        System.out.println(centi + "°F =" + convertirFac(centi) + "k°");
        
        double fare = capturarTemp("CAPTURA LOS GRADOS FARE"); 
        
  
        
        System.out.println(fare + "°F =" + convertirFac(fare) + "C°");
        
        
        
        
        
        
    }
    public static double convertirCaf(double centi){
        double resu = centi * 1.8 + 32;
        return resu;
        
    }
    public static double convertirFac(double fahrenheit){
        double resu = (fahrenheit - 32) / 1.8;
        return resu;
    } 
    public static double convertirCaK(double centi){
        double resu =  centi + 273.15;
        return resu;
    }
    public static double capturarTemp(String mensaje){
        Scanner captu = new Scanner(System.in);
        System.out.println(mensaje);
        double valor = captu.nextDouble();
        return  valor;
    }
}
