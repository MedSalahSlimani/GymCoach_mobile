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

public class AccueilActivity extends AppCompatActivity {

    TextView tvBienvenue;
    Button btnProgrammes, btnSalles, btnFavoris, btnProfil;
    FirebaseAuth mAuth;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_accueil);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        tvBienvenue = (TextView) findViewById(R.id.tv_bienvenue);
        btnProgrammes = (Button) findViewById(R.id.btn_programmes);
        btnSalles = (Button) findViewById(R.id.btn_salles);
        btnFavoris = (Button) findViewById(R.id.btn_favoris);
        btnProfil = (Button) findViewById(R.id.btn_profil);

        btnProgrammes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(AccueilActivity.this, ProgrammesActivity.class));
            }
        });

        btnSalles.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(AccueilActivity.this, SallesActivity.class));
            }
        });

        btnFavoris.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(AccueilActivity.this, FavorisActivity.class));
            }
        });

        btnProfil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(AccueilActivity.this, ProfilActivity.class));
            }
        });
    }
}