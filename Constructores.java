/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.espe.software.constructores;

/**
 *
 * @author labesp
 */
public class Constructores {

    public static void main(String[] args) {
        
    Empleado emp=new Empleado("Jose Luis");
    System.out.println(emp.getNombre());
    
    //rectangulo
    
    Rectanguo rec= new Rectanguo(10,20);
    System.out.println(rec.getAncho() * rec.getAltura());
    
    Rectanguo sqr = new Rectanguo (10);
    System.out.println(sqr.getAncho()*sqr.getAltura());
    
    //Vehiculo
    Vehiculo auto = new Vehiculo();
    System.out.println(auto.getMarca());
    Vehiculo auto1 = new Vehiculo("Mazda");
    System.out.println(auto1.getMarca());
    
    //estudiante
    Estudiante estu1 = new Estudiante("Juanito");
    Estudiante estu2 = new Estudiante(estu1);
    System.out.println(estu1.getNombre());
    System.out.println(estu2.getNombre());
    
       }
}
