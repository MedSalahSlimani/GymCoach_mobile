package com.iset.gymcoach;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SallesActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private SalleAdapter mAdapter;
    DataBaseManager dbManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_salles);

        Button btnRetour = (Button) findViewById(R.id.btn_retour);
        btnRetour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        dbManager = new DataBaseManager(this);

        recyclerView = (RecyclerView) findViewById(R.id.recyclerViewSalles);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);

        List<Salle> liste = dbManager.allSalles();
        mAdapter = new SalleAdapter(liste);
        recyclerView.setAdapter(mAdapter);
    }
}