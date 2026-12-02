package com.iset.gymcoach;

public class Favori {
    private int id;
    private String programmeId;
    private String nom;
    private String niveau;
    private String duree;

    public Favori() {
    }

    public Favori(int id, String programmeId, String nom, String niveau, String duree) {
        this.id = id;
        this.programmeId = programmeId;
        this.nom = nom;
        this.niveau = niveau;
        this.duree = duree;
    }

    public Favori(String programmeId, String nom, String niveau, String duree) {
        this.programmeId = programmeId;
        this.nom = nom;
        this.niveau = niveau;
        this.duree = duree;
    }

    public int getId() { return id; }
    public String getProgrammeId() { return programmeId; }
    public String getNom() { return nom; }
    public String getNiveau() { return niveau; }
    public String getDuree() { return duree; }
}