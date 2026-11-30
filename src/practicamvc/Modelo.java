/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculadora.practicamvc;

/**
 *
 * @author Usuario
 */
public class Modelo {
    
    public double sumar (double n1,double n2){
        return n1 + n2;
    }
    public double restar(double n1, double n2){
        return n1 - n2;  
    }
    public double multiplicar(double n1, double n2){
        return n1 * n2;  
    }  
    public double dividir(double n1, double n2){
        return n1 / n2;  
    } 
    public double potencia(double n1, double n2){
        return Math.pow(n1, n2);  
    } 
    public double raiz(double n1, double n2){
        return Math.pow(n1,1/ n2);
    } 
    
}
