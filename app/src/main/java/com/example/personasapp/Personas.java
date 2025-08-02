package com.example.personasapp;
public class Personas {
    private String id;
    private String nombres;
    private String apellidos;
    private String correo;
    private String fechanac;
    private String foto;

    public Personas() {}

    public Personas(String id, String nombres, String apellidos, String correo, String fechanac, String foto) {
        this.id = id;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.correo = correo;
        this.fechanac = fechanac;
        this.foto = foto;
    }

    public String getId() { return id; }
    public String getNombres() { return nombres; }
    public String getApellidos() { return apellidos; }
    public String getCorreo() { return correo; }
    public String getFechanac() { return fechanac; }
    public String getFoto() { return foto; }

    public void setId(String nuevoIdStr) {
    }
}







