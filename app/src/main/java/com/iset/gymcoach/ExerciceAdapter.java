package com.iset.gymcoach;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ExerciceAdapter extends RecyclerView.Adapter<ExerciceAdapter.MyViewHolder> {

    private List<Exercice> liste;

    public ExerciceAdapter(List<Exercice> liste) {
        this.liste = liste;
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        public TextView nom, series, reps;

        public MyViewHolder(View itemView) {
            super(itemView);
            nom = itemView.findViewById(R.id.tv_ex_nom);
            series = itemView.findViewById(R.id.tv_ex_series);
            reps = itemView.findViewById(R.id.tv_ex_reps);
        }
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_exercice, parent, false);
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        Exercice e = liste.get(position);
        holder.nom.setText(e.getNom());
        holder.series.setText("Séries : " + e.getSeries());
        holder.reps.setText("Répétitions : " + e.getRepetitions());
    }

    @Override
    public int getItemCount() {
        return liste.size();
    }
}