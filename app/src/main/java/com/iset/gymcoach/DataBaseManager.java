package com.iset.gymcoach;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class DataBaseManager {

    protected SQLiteDatabase db = null;
    protected DataBaseHelper dbHelper = null;

    public DataBaseManager(Context context) {
        dbHelper = new DataBaseHelper(context);
    }

    public SQLiteDatabase openWrite() {
        db = dbHelper.getWritableDatabase();
        return db;
    }

    public SQLiteDatabase openRead() {
        db = dbHelper.getReadableDatabase();
        return db;
    }

    public void close() {
        db.close();
    }

    // ---------- PROGRAMMES ----------

    // Recuperer tous les programmes
    public List<Programme> allProgrammes() {
        List<Programme> programmeList = new ArrayList<>();

        String querySelect = "SELECT * FROM " + DataBaseHelper.TABLE_PROGRAMME;

        db = openRead();
        Cursor cursor = db.rawQuery(querySelect, null);

        if (cursor.moveToFirst()) {
            do {
                Programme p = new Programme(cursor.getString(0), cursor.getString(1),
                        cursor.getString(2), cursor.getString(3) + " semaines");
                programmeList.add(p);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return programmeList;
    }

    // ---------- EXERCICES ----------

    // Recuperer les exercices d'un programme
    public List<Exercice> exercicesDuProgramme(String programmeId) {
        List<Exercice> exerciceList = new ArrayList<>();

        db = openRead();

        Cursor cursor = db.query(DataBaseHelper.TABLE_EXERCICE,
                new String[]{DataBaseHelper.KEY_EX_ID, DataBaseHelper.KEY_EX_NOM,
                        DataBaseHelper.KEY_EX_SERIES, DataBaseHelper.KEY_EX_REPETITIONS},
                DataBaseHelper.KEY_EX_PROGRAMME_ID + "=?",
                new String[]{programmeId},
                null, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                Exercice e = new Exercice(cursor.getString(0), cursor.getString(1),
                        cursor.getString(2), cursor.getString(3));
                exerciceList.add(e);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return exerciceList;
    }

    // ---------- FAVORIS ----------

    // Ajouter un favori
    public void addFavori(Favori f) {
        db = openWrite();

        ContentValues values = new ContentValues();
        values.put(DataBaseHelper.KEY_PROGRAMME_ID, f.getProgrammeId());
        values.put(DataBaseHelper.KEY_NOM, f.getNom());
        values.put(DataBaseHelper.KEY_NIVEAU, f.getNiveau());
        values.put(DataBaseHelper.KEY_DUREE, f.getDuree());

        db.insert(DataBaseHelper.TABLE_FAVORI, null, values);

        db.close();
    }

    // Supprimer un favori
    public void deleteFavori(Favori f) {
        db = openWrite();
        db.delete(DataBaseHelper.TABLE_FAVORI, DataBaseHelper.KEY_ID + "= ?",
                new String[]{String.valueOf(f.getId())});
        db.close();
    }

    // Savoir si un programme est deja en favori
    public boolean existeFavori(String programmeId) {
        db = openRead();

        Cursor cursor = db.query(DataBaseHelper.TABLE_FAVORI,
                new String[]{DataBaseHelper.KEY_ID},
                DataBaseHelper.KEY_PROGRAMME_ID + "=?",
                new String[]{programmeId},
                null, null, null, null);

        boolean existe = cursor.getCount() > 0;

        cursor.close();
        db.close();
        return existe;
    }

    // Recuperer tous les favoris
    public List<Favori> allFavoris() {
        List<Favori> favoriList = new ArrayList<>();

        String querySelect = "SELECT * FROM " + DataBaseHelper.TABLE_FAVORI;

        db = openRead();
        Cursor cursor = db.rawQuery(querySelect, null);

        if (cursor.moveToFirst()) {
            do {
                Favori f = new Favori(cursor.getInt(0), cursor.getString(1),
                        cursor.getString(2), cursor.getString(3), cursor.getString(4));
                favoriList.add(f);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return favoriList;
    }

    // ---------- SALLES ----------

    // Ajouter une salle
    public void addSalle(Salle s) {
        db = openWrite();

        ContentValues values = new ContentValues();
        values.put(DataBaseHelper.KEY_SALLE_ID, s.getId());
        values.put(DataBaseHelper.KEY_SALLE_NOM, s.getNom());
        values.put(DataBaseHelper.KEY_SALLE_ADRESSE, s.getAdresse());
        values.put(DataBaseHelper.KEY_SALLE_TELEPHONE, s.getTelephone());
        values.put(DataBaseHelper.KEY_SALLE_LATITUDE, s.getLatitude());
        values.put(DataBaseHelper.KEY_SALLE_LONGITUDE, s.getLongitude());

        db.insert(DataBaseHelper.TABLE_SALLE, null, values);

        db.close();
    }

    // Recuperer toutes les salles
    public List<Salle> allSalles() {
        List<Salle> salleList = new ArrayList<>();

        String querySelect = "SELECT * FROM " + DataBaseHelper.TABLE_SALLE;

        db = openRead();
        Cursor cursor = db.rawQuery(querySelect, null);

        if (cursor.moveToFirst()) {
            do {
                // colonnes : 0 ID, 1 NOM, 2 ADRESSE, 3 TELEPHONE, 4 LATITUDE, 5 LONGITUDE
                Salle s = new Salle(cursor.getString(0), cursor.getString(1),
                        cursor.getString(2), cursor.getString(3),
                        cursor.getString(4), cursor.getString(5));
                salleList.add(s);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return salleList;
    }
}