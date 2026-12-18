/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetjava;

/**
 *
 * @author PC
 */
public class Enseignant extends Personnel {
    private String domaine;
    private Directeur directeur; 

 
    public Enseignant(String nom, int echellon, String domaine, Directeur directeur) {
        super(nom, echellon); 
        this.domaine = domaine;
        this.directeur = directeur;
        this.directeur.getEnseignant().add(this); 
    }

    public String getDomaine() {
        return this.domaine;
    }

    public void setDomaine(String domaine) {
        this.domaine = domaine;
    }

    public Directeur getDirecteur() {
        return this.directeur;
    }

    public void setDirecteur(Directeur directeur) {
        this.directeur = directeur;
    }

    @Override
    protected int calculerSalaire() {
        return this.echellon * 800;
    }

    @Override
    public String toString() {
        return super.toString() + ", Domaine : " + this.domaine + ", " + this.afficheSalaire() + ", Directeur : " + this.directeur.getNom();
    }
}
