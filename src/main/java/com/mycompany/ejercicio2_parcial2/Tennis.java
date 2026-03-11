/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio2_parcial2;

/**
 *
 * @author danny
 */
public class Tennis extends Jugador{

    
    private boolean raquetaG;
    private boolean raquetaM;
    private boolean raquetaP;
    private String eleccion;
    
    public Tennis(boolean raquetaG, boolean raquetaM, boolean raquetaP, String eleccion) {
        this.raquetaG = raquetaG;
        this.raquetaM = raquetaM;
        this.raquetaP = raquetaP;
        this.eleccion = eleccion;
    }

    public Tennis(){}

    public boolean isRaquetaG() {
        return raquetaG;
    }

    public void setRaquetaG(boolean raquetaG) {
        this.raquetaG = raquetaG;
    }

    public boolean isRaquetaM() {
        return raquetaM;
    }

    public void setRaquetaM(boolean raquetaM) {
        this.raquetaM = raquetaM;
    }

    public boolean isRaquetaP() {
        return raquetaP;
    }

    public void setRaquetaP(boolean raquetaP) {
        this.raquetaP = raquetaP;
    }

    public String getEleccion() {
        return eleccion;
    }

    public void setEleccion(String eleccion) {
        this.eleccion = eleccion;
    }
    
    
    
}
