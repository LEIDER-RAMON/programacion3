/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package programacion3;

import Clases.persona;

/**
 *
 * @author Estudiantes
 */
public class Programacion3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //llamado contructor sin argumentos
        persona p = new persona ();
        p.setCedula(1142915505);
        System.out.println("el valor asignado actualmente ala cedula es:"+p.getCedula());
           //llamado constructor con argumentos
        
        persona p2 = new persona (1142915505,"leider");
        
        
        
    }
    
}
