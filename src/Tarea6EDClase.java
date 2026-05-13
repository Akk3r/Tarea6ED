/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Boni
 */
public class Tarea6EDClase {
    
    
    public void aplicarDescuento(double precioProducto, int numProductos){     double TotalPagar;
    if(numProductos>3)
        precioProducto-=DESCUENTO_POR_CANTIDAD;
            if (numProductos!=0){
            TotalPagar = precioProducto*DESCUENTO_MAYOR;
            System.out.println("El total a pagar es:"+TotalPagar);
            method();
        }else {
            TotalPagar = precioProducto*DESCUENTO_NORMAL;
            System.out.println("El total a pagar es:"+TotalPagar);
            method();
        }   

    }
    private static final double DESCUENTO_NORMAL = 0.95;
    private static final double DESCUENTO_MAYOR = 0.8;
    private static final int DESCUENTO_POR_CANTIDAD = 5;

    private void method() {
        System.out.println("Enviado");
    }
    
    
}
