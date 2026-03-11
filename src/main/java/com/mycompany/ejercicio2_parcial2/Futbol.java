/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio2_parcial2;

/**
 *
 * @author danny
 */
public class Futbol extends Jugador {
    
    private boolean portero;
    private boolean defensa;
    private boolean medio;
    private boolean delantero;
    private String eleccion;

    public Futbol(boolean portero, boolean defensa, boolean medio, boolean delantero, String eleccion) {
        this.portero = portero;
        this.defensa = defensa;
        this.medio = medio;
        this.delantero = delantero;
        this.eleccion = eleccion;
    }
    
    public Futbol(){}

    public boolean isPortero() {
        return portero;
    }

    public void setPortero(boolean portero) {
        this.portero = portero;
    }

    public boolean isDefensa() {
        return defensa;
    }

    public void setDefensa(boolean defensa) {
        this.defensa = defensa;
    }

    public boolean isMedio() {
        return medio;
    }

    public void setMedio(boolean medio) {
        this.medio = medio;
    }

    public boolean isDelantero() {
        return delantero;
    }

    public void setDelantero(boolean delantero) {
        this.delantero = delantero;
    }

    public String getEleccion() {
        return eleccion;
    }

    public void setEleccion(String eleccion) {
        this.eleccion = eleccion;
    }
    
    
    
}
