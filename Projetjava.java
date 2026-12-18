/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetjava;

/**
 *
 * @author PC
 */
public class Projetjava {
    public static void main(String[] args) {
        
        Directeur d1 = new Directeur("Dupont", 5);
        Enseignant e1 = new Enseignant("Martin", 3, "Informatique", d1);
        Enseignant e2 = new Enseignant("Durand", 4, "Mathematiques", d1);

       
        Personnel[] tab = new Personnel[3];
        tab[0] = d1;
        tab[1] = e1;
        tab[2] = e2;

        
        for (Personnel p : tab) {
            System.out.println(p.toString());
        }
    }
}
