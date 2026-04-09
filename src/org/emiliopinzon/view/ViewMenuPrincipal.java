/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.emiliopinzon.view;
import java.util.Scanner;

public class ViewMenuPrincipal {
    //global
    int opcionMenu = 0;
    Scanner leer = new Scanner(System.in);
    
    public void mostrarMenu(){
        
        while (opcionMenu != 0); {
        System.out.println ("Binevenido, seleccione una opcion");
        System.out.println("1.opciones matematicas");
        System.out.println("2.opciones de etxto ");
        System.out.println("3.opciones de logica");
        System.out.println("4.salir del sistema");
        opcionMenu = Integer.parseInt(leer.nextLine());
        
    }
}
    public void mostrarMenuMatematica(){
        System.out.println ("Menu de operaciones matematicas");
    }
}

