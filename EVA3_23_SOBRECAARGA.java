/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_23_sobrecaarga;

/**
 *
 * @author lujan
 */
public class EVA3_23_SOBRECAARGA {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        imprimir("HOLA MUNDO");
        imprimir("HOLA" ,"pamela");
        imprimir(1000);
        
        
    }
    //SOBRE CARGA DE METODOS 
                        //firma
    public static void imprimir(String mensaje){//imprimir(String)
        System.out.println(mensaje);
        
    }
    public static void imprimir(String mensaje, String mensaje2){//IMPRIMIR
            System.out.println(mensaje + " - " + mensaje2);
        
    }
    
    public static void imprimir(int mensaje){//IMPRIMIR(int)
            System.out.println(mensaje);
    }
}
