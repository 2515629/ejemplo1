/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica1;

import static java.lang.System.out;

/**
 *
 * @author eduar
 */
public class Practica1 {
    

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int x = 0;
        Alumno y = new Alumno();
        System.out.println(y.getMatricula());
        System.out.println(y.getNombre());
        System.out.println(y.getApellidoPaterno());
        System.out.println(y.getCarrera());
        System.out.println(y.getEdad());
      
       //Asignacion de valores a los atributos del objeto y
        y.setMatricula("vege93");
        y.setNombre("Eduardo");
        y.setApellidoPaterno("Velazquez");
        y.setCarrera("Sistemas COmputacionales");
        y.setEdad(31);
        
        System.out.println(y.getMatricula());
        System.out.println(y.getNombre());
        System.out.println(y.getApellidoPaterno());
        System.out.println(y.getCarrera());
        System.out.println(y.getEdad());
        
        Alumno z = new Alumno("Alejandro","bdjfsjfhis");
        //imprimir valores iniciales al crearse el objeto y 
        System.out.println(z.getMatricula());
        System.out.println(z.getNombre());
        System.out.println(z.getApellidoPaterno());
        System.out.println(z.getCarrera());
        System.out.println(z.getEdad());
    }
    
}
