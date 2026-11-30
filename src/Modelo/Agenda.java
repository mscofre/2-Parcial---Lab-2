/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.util.ArrayList;

/**
 *
 * @author Usuario
 */
public class Agenda {
    private ArrayList<Persona> ListaP;
    //Constructor
    public Agenda(ArrayList<Persona> ListaP) {
        this.ListaP = ListaP;
    }

    public Agenda() {
        this.ListaP = new ArrayList<Persona>();
    }
    //Getter and Setter
    public ArrayList<Persona> getListaP() {
        return ListaP;
    }

    public void setListaP(ArrayList<Persona> ListaP) {
        this.ListaP = ListaP;
    }
    //Metodos

    @Override
    public String toString() {
        String datos = "";
        
        for (int i = 0; i < ListaP.size(); i++) {
            datos = datos +ListaP.get(i).toString()+ "\n";
            
        }
        return "Lista de Contactors: " +datos;
    }
    
    
}
