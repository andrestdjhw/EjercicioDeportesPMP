/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio2_parcial2;

/**
 *
 * @author danny
 */
public class Jugador {

    
    private String nombre;
    private String apellido;
    private String fecha_nacimiento;
    private String pais_origen;
    private int num_uniforme;    
    
    public Jugador(String nombre, String apellido, String fecha_nacimiento, String pais_origen, int num_uniforme) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.fecha_nacimiento = fecha_nacimiento;
        this.pais_origen = pais_origen;
        this.num_uniforme = num_uniforme;
    }
    
    public Jugador(){}

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getFecha_nacimiento() {
        return fecha_nacimiento;
    }

    public void setFecha_nacimiento(String fecha_nacimiento) {
        this.fecha_nacimiento = fecha_nacimiento;
    }

    public String getPais_origen() {
        return pais_origen;
    }

    public void setPais_origen(String pais_origen) {
        this.pais_origen = pais_origen;
    }

    public int getNum_uniforme() {
        return num_uniforme;
    }

    public void setNum_uniforme(int num_uniforme) {
        this.num_uniforme = num_uniforme;
    }
    
    
         
}
