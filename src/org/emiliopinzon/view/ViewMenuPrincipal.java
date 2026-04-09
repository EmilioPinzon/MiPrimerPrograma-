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
        opcionMenu = Integer.parseInt(leer.nextLine());
        
    }
}
    public void mostrarMenuMatematica(){
        System.out.println ("Menu de operaciones matematicas");
    }
}

