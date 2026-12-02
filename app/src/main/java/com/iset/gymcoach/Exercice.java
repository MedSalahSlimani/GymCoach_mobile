package com.iset.gymcoach;

public class Exercice {
    private String id;
    private String nom;
    private String series;
    private String repetitions;

    public Exercice(String id, String nom, String series, String repetitions) {
        this.id = id;
        this.nom = nom;
        this.series = series;
        this.repetitions = repetitions;
    }

    public String getId() { return id; }
    public String getNom() { return nom; }
    public String getSeries() { return series; }
    public String getRepetitions() { return repetitions; }
}