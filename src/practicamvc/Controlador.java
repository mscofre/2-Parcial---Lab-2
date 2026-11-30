/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculadora.practicamvc;

/**
 *
 * @author Usuario
 */
public class Controlador {
    //Atributo de relacion
    private Modelo modelo;
    private Vista vista;
    
    //Constructor

    public Controlador(Modelo modelo, Vista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public Controlador() {
    }
    //Metodos
    public void realizarSuma(){
        double n1 = vista.getTxtnum1();
        double n2 = vista.getTxtnum3();
        
        double resultado = modelo.sumar(n1, n2);
        vista.setLblResultado(resultado);
        
    }
        public void realizarResta(){
        double n1 = vista.getTxtnum1();
        double n2 = vista.getTxtnum3();
        
        double resultado = modelo.restar(n1, n2);
        vista.setLblResultado(resultado);
        
    }
        public void realizarMultiplicacion(){
        double n1 = vista.getTxtnum1();
        double n2 = vista.getTxtnum3();
        
        double resultado = modelo.multiplicar(n1, n2);
        vista.setLblResultado(resultado);
        
    }
        public void realizarDivision(){
        double n1 = vista.getTxtnum1();
        double n2 = vista.getTxtnum3();
        
        double resultado = modelo.dividir(n1, n2);
        vista.setLblResultado(resultado);
        
    }
        public void realizarPotencia(){
        double n1 = vista.getTxtnum1();
        double n2 = vista.getTxtnum3();
        
        double resultado = modelo.potencia(n1, n2);
        vista.setLblResultado(resultado);
        
    }
        public void realizarRaiz(){
        double n1 = vista.getTxtnum1();
        double n2 = vista.getTxtnum3();
        
        double resultado = modelo.raiz(n1, n2);
        vista.setLblResultado(resultado);
        
    }
        
}
