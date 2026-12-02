package com.iset.gymcoach;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SalleAdapter extends RecyclerView.Adapter<SalleAdapter.MyViewHolder> {

    private List<Salle> liste;

    public SalleAdapter(List<Salle> liste) {
        this.liste = liste;
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        public TextView nom, adresse, tel;
        public Button btnAppeler, btnCarte;

        public MyViewHolder(View itemView) {
            super(itemView);
            nom = itemView.findViewById(R.id.tv_salle_nom);
            adresse = itemView.findViewById(R.id.tv_salle_adresse);
            tel = itemView.findViewById(R.id.tv_salle_tel);
            btnAppeler = itemView.findViewById(R.id.btn_appeler);
            btnCarte = itemView.findViewById(R.id.btn_carte);
        }
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_salle, parent, false);
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {
        final Salle s = liste.get(position);
        holder.nom.setText(s.getNom());
        holder.adresse.setText(s.getAdresse());
        holder.tel.setText("Tél : " + s.getTelephone());

        // Appeler : intent implicite ACTION_DIAL
        holder.btnAppeler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String myData = "tel:" + s.getTelephone();
                Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse(myData));
                view.getContext().startActivity(intent);
            }
        });

        // Carte : intent implicite ACTION_VIEW avec geo:
        holder.btnCarte.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String geoCode = "geo:" + s.getLatitude() + "," + s.getLongitude();
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(geoCode));
                view.getContext().startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return liste.size();
    }
}