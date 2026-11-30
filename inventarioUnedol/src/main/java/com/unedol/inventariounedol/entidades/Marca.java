
package com.unedol.inventariounedol.entidades;

public class Marca {
    private int contador = 1;
    private int id;
    private String nombre;
    
    public Marca(){
        
    }
    
    public Marca(String nombre){
        this.id = contador++;
        this.nombre = nombre;
    }
    
    public Marca(int id, String nombre){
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
    
    public String Marca(){
        return "{id: "+id+"}, {nombre: "+nombre+"}";
    }

    @Override
    public String toString() {
        return "Marca{" + "id=" + id + ", nombre=" + nombre + '}';
    }
    
    
}
