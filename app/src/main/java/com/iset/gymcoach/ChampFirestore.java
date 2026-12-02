package com.iset.gymcoach;

import com.google.firebase.firestore.DocumentSnapshot;

import java.util.Map;

public class ChampFirestore {

    // Retourne la valeur du champ (texte ou nombre) sans tenir compte des espaces dans le nom
    public static String get(DocumentSnapshot doc, String nom) {
        Map<String, Object> data = doc.getData();
        if (data != null) {
            for (Map.Entry<String, Object> e : data.entrySet()) {
                if (e.getKey().trim().equals(nom) && e.getValue() != null) {
                    return String.valueOf(e.getValue());
                }
            }
        }
        return "";
    }
}