/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Agenda;
import Modelo.Persona;
import Vista.Ventana;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author Usuario
 */
public class Control implements ActionListener{
    Agenda agenda;
    Ventana ventana;
    //Constructor

    public Control(Agenda agenda, Ventana ventana) {
        this.agenda = agenda;
        this.ventana = ventana;
    }

    public Control() {
    }
    
    //metodos
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource().equals(ventana.getBtnAgregar())){
            if (!validarCampos()) {
                return;  
            }
           
            Persona persona = new Persona(
                    ventana.getTxtNombres().getText(),
                    Integer.parseInt(ventana.getTxtEdad().getText()),
                    ventana.getTxtCorreo().getText(),
                    ventana.getTxtDireccion().getText());
                    agenda.getListaP().add(persona);
                    JOptionPane.showMessageDialog(ventana, "Datos Registrados!! \n" + persona.toString());
                    iniciarControles(ventana.getJpRegistro().getComponents());
        }
        if(e.getSource().equals(ventana.getBtnMostrar())){
            iniciarTabla(ventana.getTblContactos());

            DefaultTableModel plantilla =
                    (DefaultTableModel) ventana.getTblContactos().getModel();
            for(Persona persona:agenda.getListaP() ){
                   plantilla.addRow(
                           new Object[]{persona.getNombre(),persona.getEdad(), persona.getCorreo(), persona.getDireccion()}
                   );
            }
        }
    }
    public void inciar(){
        ventana.getBtnAgregar().addActionListener(this);
        ventana.getBtnMostrar().addActionListener(this);
        ventana.setLocationRelativeTo(ventana);
        ventana.setVisible(true);
    }
    public void iniciarControles(Component []controles){
        for(Object control:controles){
            if(control instanceof JTextField){
                ((JTextField)control).setText("");
            }
        }
    }
    
    public void iniciarTabla (JTable tabla){
        DefaultTableModel plantilla = (DefaultTableModel) ventana.getTblContactos().getModel();
        
        plantilla.setRowCount(0);
    }
    private boolean validarCampos(){
        String nombre = ventana.getTxtNombres().getText().trim();
        String edad = ventana.getTxtEdad().getText().trim();
        String correo = ventana.getTxtCorreo().getText().trim();
        String direccion = ventana.getTxtDireccion().getText().trim();
        
        if(nombre.isEmpty() || edad.isEmpty() || correo.isEmpty() || direccion.isEmpty()){
            JOptionPane.showMessageDialog(
                    ventana, 
                    "Todos los campos son obligatorios",
                    "Campos vacíos",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }
        try{
            int valorEdad = Integer.parseInt(edad);
            if(valorEdad<=0){
                JOptionPane.showMessageDialog(ventana, 
                        "La edad debe ser mayor a 0",
                        "Edad inválida",
                        JOptionPane.ERROR_MESSAGE);
                return false;
            }
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(ventana, 
                    "La edad debe ser numérica",
                    "Error de Formato",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }   
        JOptionPane.showMessageDialog(ventana, "Contacto agregado correctamente");
        return true;
    }
    
}
