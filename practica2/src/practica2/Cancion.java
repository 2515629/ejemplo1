/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica2;

/**
 *
 * @author eduar
 */
public class Cancion {
    private String Artista;
    private String Album;
    private String Titulo ;
    private String Genero; 

    public String getArtista() {
        return Artista;
    }

    public void setArtista(String Artista) {
        this.Artista = Artista;
    }

    public String getAlbum() {
        return Album;
    }

    public void setAlbum(String Album) {
        this.Album = Album;
    }

    public String getAño() {
        return Titulo;
    }

    public void setAño(String Año) {
        this.Titulo = Año;
    }

    public String getGenero() {
        return Genero;
    }

    public void setGenero(String Genero) {
        this.Genero = Genero;
    }

    public String getTitulo() {
        return Titulo;
    }

    public void setTitulo(String Titulo) {
        this.Titulo = Titulo;
    }
    public Cancion () {
    }
    
    public Cancion(String Album, String Artista){
        this.Album = Album; 
        this.Artista = Artista; 
    }
    }

