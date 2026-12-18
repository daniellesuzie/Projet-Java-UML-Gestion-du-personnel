/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetjava;

/**
 *
 * @author PC
 */


import java.util.ArrayList;

public class Directeur extends Personnel {
    private ArrayList<Enseignant> enseignants = new ArrayList<Enseignant>(); 

   
    public Directeur(String nom, int echellon) {
        super(nom, echellon); 
    }

    
    public ArrayList<Enseignant> getEnseignant() {
        return this.enseignants;
    }

    public void setEnseignant(ArrayList<Enseignant> enseignants) {
        this.enseignants = enseignants;
    }

   
    @Override
    protected int calculerSalaire() {
        return this.echellon * 900;
    }

    @Override
    public String toString() {
        String nomsEnseignants = "";
        for (Enseignant e : this.enseignants) {
            nomsEnseignants = nomsEnseignants + e.getNom() + " ";
        }
        return super.toString() + ", " + this.afficheSalaire() + ", Enseignants geres : " + nomsEnseignants;
    }
}