package com.iset.gymcoach;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class FavoriAdapter extends RecyclerView.Adapter<FavoriAdapter.MyViewHolder> {

    private List<Favori> liste;

    public FavoriAdapter(List<Favori> liste) {
        this.liste = liste;
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        public TextView nom, niveau, duree;
        public Button btnSupprimer;

        public MyViewHolder(View itemView) {
            super(itemView);
            nom = itemView.findViewById(R.id.tv_fav_nom);
            niveau = itemView.findViewById(R.id.tv_fav_niveau);
            duree = itemView.findViewById(R.id.tv_fav_duree);
            btnSupprimer = itemView.findViewById(R.id.btn_supprimer);
        }
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_favori, parent, false);
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {
        final Favori f = liste.get(position);
        holder.nom.setText(f.getNom());
        holder.niveau.setText("Niveau : " + f.getNiveau());
        holder.duree.setText("Durée : " + f.getDuree());

        holder.btnSupprimer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DataBaseManager dbManager = new DataBaseManager(view.getContext());
                dbManager.deleteFavori(f);
                Toast.makeText(view.getContext(), "Favori supprimé", Toast.LENGTH_LONG).show();
                // recharger la liste dans l'activité
                ((FavorisActivity) view.getContext()).chargerListe();
            }
        });
    }

    @Override
    public int getItemCount() {
        return liste.size();
    }
}