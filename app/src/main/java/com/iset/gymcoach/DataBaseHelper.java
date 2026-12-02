package com.iset.gymcoach;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DataBaseHelper extends SQLiteOpenHelper {

    // Version DB
    public static final int DATABASE_VERSION = 3;

    // Nom BD
    public static final String DATABASE_NAME = "gymcoach_DB";

    // Table PROGRAMME
    public static final String TABLE_PROGRAMME = "PROGRAMME";
    public static final String KEY_PROG_ID = "ID";
    public static final String KEY_PROG_TITRE = "TITRE";
    public static final String KEY_PROG_NIVEAU = "NIVEAU";
    public static final String KEY_PROG_DUREE = "DUREE_SEMAINES";
    public static final String KEY_PROG_OBJECTIF = "OBJECTIF";
    public static final String KEY_PROG_DESCRIPTION = "DESCRIPTION";

    // Table EXERCICE
    public static final String TABLE_EXERCICE = "EXERCICE";
    public static final String KEY_EX_ID = "ID";
    public static final String KEY_EX_NOM = "NOM";
    public static final String KEY_EX_MUSCLE = "MUSCLE";
    public static final String KEY_EX_SERIES = "SERIES";
    public static final String KEY_EX_REPETITIONS = "REPETITIONS";
    public static final String KEY_EX_PROGRAMME_ID = "PROGRAMME_ID";

    // Table FAVORI
    public static final String TABLE_FAVORI = "FAVORI";
    public static final String KEY_ID = "ID";
    public static final String KEY_PROGRAMME_ID = "PROGRAMME_ID";
    public static final String KEY_NOM = "NOM";
    public static final String KEY_NIVEAU = "NIVEAU";
    public static final String KEY_DUREE = "DUREE";

    // Table SALLE
    public static final String TABLE_SALLE = "SALLE";
    public static final String KEY_SALLE_ID = "ID";
    public static final String KEY_SALLE_NOM = "NOM";
    public static final String KEY_SALLE_ADRESSE = "ADRESSE";
    public static final String KEY_SALLE_TELEPHONE = "TELEPHONE";
    public static final String KEY_SALLE_LATITUDE = "LATITUDE";
    public static final String KEY_SALLE_LONGITUDE = "LONGITUDE";

    public DataBaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // Creation Tables
    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_PROGRAMME_TABLE =
                "CREATE TABLE " + TABLE_PROGRAMME + "("
                        + KEY_PROG_ID + " INTEGER PRIMARY KEY,"
                        + KEY_PROG_TITRE + " TEXT,"
                        + KEY_PROG_NIVEAU + " TEXT,"
                        + KEY_PROG_DUREE + " INTEGER,"
                        + KEY_PROG_OBJECTIF + " TEXT,"
                        + KEY_PROG_DESCRIPTION + " TEXT" + ")";
        db.execSQL(CREATE_PROGRAMME_TABLE);

        String CREATE_EXERCICE_TABLE =
                "CREATE TABLE " + TABLE_EXERCICE + "("
                        + KEY_EX_ID + " INTEGER PRIMARY KEY,"
                        + KEY_EX_NOM + " TEXT,"
                        + KEY_EX_MUSCLE + " TEXT,"
                        + KEY_EX_SERIES + " INTEGER,"
                        + KEY_EX_REPETITIONS + " INTEGER,"
                        + KEY_EX_PROGRAMME_ID + " INTEGER" + ")";
        db.execSQL(CREATE_EXERCICE_TABLE);

        String CREATE_FAVORI_TABLE =
                "CREATE TABLE " + TABLE_FAVORI + "("
                        + KEY_ID + " INTEGER PRIMARY KEY,"
                        + KEY_PROGRAMME_ID + " TEXT,"
                        + KEY_NOM + " TEXT,"
                        + KEY_NIVEAU + " TEXT,"
                        + KEY_DUREE + " TEXT" + ")";
        db.execSQL(CREATE_FAVORI_TABLE);

        String CREATE_SALLE_TABLE =
                "CREATE TABLE " + TABLE_SALLE + "("
                        + KEY_SALLE_ID + " TEXT PRIMARY KEY,"
                        + KEY_SALLE_NOM + " TEXT,"
                        + KEY_SALLE_ADRESSE + " TEXT,"
                        + KEY_SALLE_TELEPHONE + " TEXT,"
                        + KEY_SALLE_LATITUDE + " TEXT,"
                        + KEY_SALLE_LONGITUDE + " TEXT" + ")";
        db.execSQL(CREATE_SALLE_TABLE);

        // Données de départ
        insererDonnees(db);
    }

    // Upgrade Tables
    @Override
    public void onUpgrade(SQLiteDatabase db, int i, int i1) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PROGRAMME);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_EXERCICE);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FAVORI);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SALLE);
        onCreate(db);
    }

    private void ajouterProgramme(SQLiteDatabase db, int id, String titre, String niveau,
                                  int dureeSemaines, String objectif, String description) {
        ContentValues values = new ContentValues();
        values.put(KEY_PROG_ID, id);
        values.put(KEY_PROG_TITRE, titre);
        values.put(KEY_PROG_NIVEAU, niveau);
        values.put(KEY_PROG_DUREE, dureeSemaines);
        values.put(KEY_PROG_OBJECTIF, objectif);
        values.put(KEY_PROG_DESCRIPTION, description);
        db.insert(TABLE_PROGRAMME, null, values);
    }

    private void ajouterExercice(SQLiteDatabase db, String nom, String muscle,
                                 int series, int repetitions, int programmeId) {
        ContentValues values = new ContentValues();
        values.put(KEY_EX_NOM, nom);
        values.put(KEY_EX_MUSCLE, muscle);
        values.put(KEY_EX_SERIES, series);
        values.put(KEY_EX_REPETITIONS, repetitions);
        values.put(KEY_EX_PROGRAMME_ID, programmeId);
        db.insert(TABLE_EXERCICE, null, values);
    }

    private void ajouterSalle(SQLiteDatabase db, String id, String nom, String adresse,
                              String telephone, String latitude, String longitude) {
        ContentValues values = new ContentValues();
        values.put(KEY_SALLE_ID, id);
        values.put(KEY_SALLE_NOM, nom);
        values.put(KEY_SALLE_ADRESSE, adresse);
        values.put(KEY_SALLE_TELEPHONE, telephone);
        values.put(KEY_SALLE_LATITUDE, latitude);
        values.put(KEY_SALLE_LONGITUDE, longitude);
        db.insert(TABLE_SALLE, null, values);
    }

    private void insererDonnees(SQLiteDatabase db) {
        // Programme 1
        ajouterProgramme(db, 1, "Prise de masse", "Intermédiaire", 8, "Prise de masse", "Programme de force");
        ajouterExercice(db, "Développé couché", "Pectoraux", 4, 10, 1);
        ajouterExercice(db, "Squat", "Jambes", 4, 12, 1);
        ajouterExercice(db, "Rowing barre", "Dos", 4, 10, 1);

        // Programme 2
        ajouterProgramme(db, 2, "Full body", "Débutant", 4, "Remise en forme", "Entraînement complet du corps");
        ajouterExercice(db, "Pompes", "Pectoraux", 3, 15, 2);
        ajouterExercice(db, "Squat au poids du corps", "Jambes", 3, 20, 2);
        ajouterExercice(db, "Burpees", "Corps entier", 3, 12, 2);

        // Programme 3
        ajouterProgramme(db, 3, "Perte de poids", "Débutant", 6, "Perte de poids", "Programme cardio et renforcement");
        ajouterExercice(db, "Burpees", "Full body", 4, 15, 3);
        ajouterExercice(db, "Fentes avant", "Jambes", 3, 12, 3);
        ajouterExercice(db, "Gainage planche", "Abdominaux", 3, 45, 3);

        // Programme 4
        ajouterProgramme(db, 4, "Endurance", "Avancé", 10, "Endurance", "Programme haute intensité et volume");
        ajouterExercice(db, "Pompes", "Pectoraux", 5, 20, 4);
        ajouterExercice(db, "Tractions", "Dos", 4, 10, 4);
        ajouterExercice(db, "Mountain climbers", "Cardio", 4, 30, 4);

        // Salles de départ
        ajouterSalle(db, "1", "Fit Club Nabeul", "Avenue Habib Bourguiba, Nabeul", "72285100", "36.4561", "10.7376");
        ajouterSalle(db, "2", "Iron Gym Nabeul", "Route de Tunis, Nabeul", "72224500", "36.4620", "10.7280");
        ajouterSalle(db, "3", "Oxygen Fitness", "Zone Touristique, Nabeul", "72289900", "36.4450", "10.7450");
    }
}