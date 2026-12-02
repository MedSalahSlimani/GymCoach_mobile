package com.iset.gymcoach;

public class Programme {
    private String id;
    private String nom;
    private String niveau;
    private String duree;

    public Programme(String id, String nom, String niveau, String duree) {
        this.id = id;
        this.nom = nom;
        this.niveau = niveau;
        this.duree = duree;
    }

    public String getId() { return id; }
    public String getNom() { return nom; }
    public String getNiveau() { return niveau; }
    public String getDuree() { return duree; }
}