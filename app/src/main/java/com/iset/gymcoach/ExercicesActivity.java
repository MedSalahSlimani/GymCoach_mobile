package com.iset.gymcoach;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ExercicesActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ExerciceAdapter mAdapter;
    TextView tvTitre;
    DataBaseManager dbManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exercices);

        Button btnRetour = (Button) findViewById(R.id.btn_retour);
        btnRetour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        dbManager = new DataBaseManager(this);

        tvTitre = (TextView) findViewById(R.id.tv_titre_exercices);
        recyclerView = (RecyclerView) findViewById(R.id.recyclerViewEx);

        String programmeId = getIntent().getStringExtra("programmeId");
        String programmeNom = getIntent().getStringExtra("programmeNom");
        tvTitre.setText("Exercices : " + programmeNom);

        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);

        List<Exercice> liste = dbManager.exercicesDuProgramme(programmeId);
        mAdapter = new ExerciceAdapter(liste);
        recyclerView.setAdapter(mAdapter);
    }
}