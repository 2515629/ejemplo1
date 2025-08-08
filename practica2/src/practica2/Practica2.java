/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica2;

/**
 *
 * @author eduar
 */
public class Practica2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int x = 0;
        Cancion y = new Cancion();
        
        System.out.println(y.getAlbum());
        System.out.println(y.getArtista());
        System.out.println(y.getTitulo());
        System.out.println(y.getGenero());
        
        //asignacion de valores
        y.setAlbum("Donde están los ladrones");
        y.setArtista("Shakira");
        y.setTitulo("Inevitable");
        y.setGenero("POP");
        
        System.out.println(y.getAlbum());
        System.out.println(y.getArtista());
        System.out.println(y.getTitulo());
        System.out.println(y.getGenero());
        
        Cancion z = new Cancion("Evolve","Imagine Dragons");
// imprimir valores iniciales 
        System.out.println(z.getAlbum());
        System.out.println(z.getArtista());
        System.out.println(z.getTitulo());
        System.out.println(z.getGenero());
    }
    
}
