/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetjava;

/**
 *
 * @author PC
 */
public abstract class Personnel {
    private static int compteur = 0;
    
    protected int id;
    protected String nom;
    protected int echellon;

    public Personnel(String nom, int echellon) {
        this.id = ++compteur;
        this.nom = nom;
        this.echellon = echellon;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getEchellon() {
        return echellon;
    }

    public void setEchellon(int echellon) {
        this.echellon = echellon;
    }

    protected abstract int calculerSalaire();

    protected String afficheSalaire() {
        return "Salaire : " + calculerSalaire();
    }

    @Override
    public String toString() {
        return "ID : " + id + " | Nom : " + nom + " | Echelon : " + echellon;
    }
}