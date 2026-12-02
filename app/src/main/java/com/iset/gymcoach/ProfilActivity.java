package com.iset.gymcoach;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

public class ProfilActivity extends AppCompatActivity {

    TextView tvNom, tvEmail, tvNbFavoris;
    Button btnRetour, btnLogout;
    FirebaseAuth mAuth;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profil);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();
        String uid = mAuth.getCurrentUser().getUid();

        tvNom = (TextView) findViewById(R.id.tv_profil_nom);
        tvEmail = (TextView) findViewById(R.id.tv_profil_email);
        tvNbFavoris = (TextView) findViewById(R.id.tv_nb_favoris);
        btnRetour = (Button) findViewById(R.id.btn_retour_profil);
        btnLogout = (Button) findViewById(R.id.btn_logout);

        // Email (Firebase Auth)
        tvEmail.setText(mAuth.getCurrentUser().getEmail());


        DataBaseManager dbManager = new DataBaseManager(this);
        tvNbFavoris.setText(String.valueOf(dbManager.allFavoris().size()));

        // Nom (Firestore, collection users)
        db.collection("users").document(uid).get()
                .addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                    @Override
                    public void onSuccess(DocumentSnapshot doc) {
                        if (doc.exists()) {
                            tvNom.setText(ChampFirestore.get(doc, "nom"));
                        }
                    }
                });


        btnRetour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        // Déconnexion
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mAuth.signOut();
                Intent intent = new Intent(ProfilActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}