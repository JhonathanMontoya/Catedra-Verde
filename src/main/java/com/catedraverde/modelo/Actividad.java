package com.catedraverde.modelo;
import java.util.Date;
public class Actividad {
    private int id, usuarioId; 
    private String titulo, descripcion; 
    private Date fecha; 
    
    public Actividad(){
    } 
    public Actividad(int id,int usuarioId,String titulo,String descripcion,Date fecha){
        this.id=id;
        this.usuarioId=usuarioId;
        this.titulo=titulo;
        this.descripcion=descripcion;
        this.fecha=fecha;
        
    }public int getId(){
        return id;
    }public int getUsuarioId(){
        return usuarioId;
    }public String getTitulo(){
        return titulo;
    }public String getDescripcion(){
        return descripcion;
    } public Date getFecha(){
        return fecha;
    } public void setUsuarioId(int u){
        this.usuarioId=u;
    } public void setTitulo(String t){
        this.titulo=t;
    } public void setDescripcion(String d){
        this.descripcion=d;
    } public void setFecha(Date f){
        this.fecha=f;
    } 
}
