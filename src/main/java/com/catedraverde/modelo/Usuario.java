package com.catedraverde.modelo;
public class Usuario {
    private int id; private String nombre, correo, contrasena, rol;
    public Usuario() {}
    public Usuario(int id,String nombre,String correo,String contrasena,String rol){this.id=id;this.nombre=nombre;this.correo=correo;this.contrasena=contrasena;this.rol=rol;}
    public int getId(){return id;} public void setId(int id){this.id=id;}
    public String getNombre(){return nombre;} public void setNombre(String n){this.nombre=n;}
    public String getCorreo(){return correo;} public void setCorreo(String c){this.correo=c;}
    public String getContrasena(){return contrasena;} public void setContrasena(String p){this.contrasena=p;}
    public String getRol(){return rol;} public void setRol(String r){this.rol=r;}
}
