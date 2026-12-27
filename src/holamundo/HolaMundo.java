/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package holamundo;

/**
 *
 * @author hp
 */
public class HolaMundo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //mi primer proyecto
        
        Estudiante a1= new Estudiante();
        a1.nombre="Nerly";
        a1.apellido="Zambrano";
        a1.cedula=11111;
       
        a1 .imprimir();
        
        Estudiante a2= new Estudiante();
        a2.nombre="Vanessa";
        a2.apellido="Loor";
        a2.cedula=22222222;
        
        a2.imprimir();
        a2.imprimirCedula();
        
        Maestro m1=new Maestro();
    }
    
    
    
}
