package com.iset.gymcoach;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ProgrammeAdapter extends RecyclerView.Adapter<ProgrammeAdapter.MyViewHolder> {

    private List<Programme> liste;

    public ProgrammeAdapter(List<Programme> liste) {
        this.liste = liste;
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        public TextView nom, niveau, duree;
        public Button btnFavori;

        public MyViewHolder(View itemView) {
            super(itemView);
            nom = itemView.findViewById(R.id.tv_nom);
            niveau = itemView.findViewById(R.id.tv_niveau);
            duree = itemView.findViewById(R.id.tv_duree);
            btnFavori = itemView.findViewById(R.id.btn_favori);
        }
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_programme, parent, false);
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {
        final Programme p = liste.get(position);
        holder.nom.setText(p.getNom());
        holder.niveau.setText("Niveau : " + p.getNiveau());
        holder.duree.setText("Durée : " + p.getDuree());

        // Clic sur la ligne : ouvrir les exercices
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(view.getContext(), ExercicesActivity.class);
                intent.putExtra("programmeId", p.getId());
                intent.putExtra("programmeNom", p.getNom());
                view.getContext().startActivity(intent);
            }
        });

        // Clic sur le bouton : ajouter aux favoris (SQLite)
        holder.btnFavori.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DataBaseManager dbManager = new DataBaseManager(view.getContext());
                if (dbManager.existeFavori(p.getId())) {
                    Toast.makeText(view.getContext(), "Déjà dans les favoris", Toast.LENGTH_LONG).show();
                } else {
                    Favori f = new Favori(p.getId(), p.getNom(), p.getNiveau(), p.getDuree());
                    dbManager.addFavori(f);
                    Toast.makeText(view.getContext(), "Ajouté aux favoris", Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return liste.size();
    }
}