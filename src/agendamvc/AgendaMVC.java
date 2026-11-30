/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package agendamvc;

import Controlador.Control;
import Modelo.Agenda;
import Vista.Ventana;

/**
 *
 * @author Usuario
 */
public class AgendaMVC {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Agenda agenda = new Agenda();
        Ventana ventana = new Ventana();
        
        Control control = new Control(agenda,ventana);
        control.inciar();
    }
    
}
