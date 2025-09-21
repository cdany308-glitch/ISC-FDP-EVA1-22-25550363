/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva1_22_acceso_tabla;

import java.util.Scanner;

/**
 *
 * @author acer
 */
public class EVA1_22_ACCESO_TABLA {
             final static String ACCES_USU = "DANIEL";
             final static String ACCES_CONTRA= "1945";
    
    public static void main(String[] args) {
        String usuario, contraseña;
        Scanner captu = new Scanner(System.in);
        
        System.out.println("*****CONTROL DE ACCESO*****");
        System.out.println("MINECRAFT");
        System.out.println("usuario:");
        usuario = captu.nextLine();
        System.out.println("contraseña:");
        contraseña = captu.nextLine();
        
        if (usuario.equals(ACCES_USU)&&contraseña.equals(ACCES_CONTRA)){
            System.out.println("ACCESO CONTENIDO");
            }else{
            System.out.println("ACCESO DENEGADO");
        }
    }
    
}
