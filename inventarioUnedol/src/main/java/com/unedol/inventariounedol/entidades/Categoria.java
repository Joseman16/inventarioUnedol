
package com.unedol.inventariounedol.entidades;


public class Categoria {
    private int contador = 1;
    private int id;
    private String nombre;
    
    public Categoria(){
        
    }
    
    public Categoria(String nombre){
        this.id = contador++;
        this.nombre = nombre;
    }
    
    public Categoria(int id, String nombre){
        this.id = contador++;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String categoria(){
        return "{id: "+id+"}, {nombre: "+nombre+"}";
    }

    @Override
    public String toString() {
        return "Categoria{" + "id=" + id + ", nombre=" + nombre + '}';
    }
    
    
}
