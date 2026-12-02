package com.iset.gymcoach;

public class Salle {
    private String id;
    private String nom;
    private String adresse;
    private String telephone;
    private String latitude;
    private String longitude;

    public Salle(String id, String nom, String adresse, String telephone, String latitude, String longitude) {
        this.id = id;
        this.nom = nom;
        this.adresse = adresse;
        this.telephone = telephone;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getId() { return id; }
    public String getNom() { return nom; }
    public String getAdresse() { return adresse; }
    public String getTelephone() { return telephone; }
    public String getLatitude() { return latitude; }
    public String getLongitude() { return longitude; }
}