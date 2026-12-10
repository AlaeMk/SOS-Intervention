package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.List;
// class ExpertAdapter hya elli t3abbi kol ligne mta3 ListView b les donnees mta3 l expert.
public class ExpertAdapter extends ArrayAdapter<Expert> {

    private Context context;
    private List<Expert> listeExperts;

    // constructeur mta3 l'adapter
    public ExpertAdapter(Context context, List<Expert> listeExperts) {
        super(context, 0, listeExperts);
        this.context = context;
        this.listeExperts = listeExperts;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // on Instancie item_expert mel XML ken ki convertView ykoun null
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_expert, parent, false);
        }

        // njbdou les vues men item_expert.xml
        LinearLayout ligneExpert = convertView.findViewById(R.id.ligneExpert);
        ImageView ivIcone = convertView.findViewById(R.id.ivIcone);
        TextView tvNom = convertView.findViewById(R.id.tvNom);
        TextView tvSpecialite = convertView.findViewById(R.id.tvSpecialite);
        TextView tvTarif = convertView.findViewById(R.id.tvTarif);
        View vDispo = convertView.findViewById(R.id.vDispo);

        // njbdou l'expert fil position hedhi
        Expert expert = listeExperts.get(position);

        // n3abiw les donnees mta3 l ligne
        ivIcone.setImageResource(expert.getIconeResId());
        tvNom.setText(expert.getNom());
        tvSpecialite.setText(expert.getSpecialite());
        tvTarif.setText(expert.getTarifHoraire() + " DT/h");

        // nraj3ou l'style par defaut 9bal kol affichage
        ligneExpert.setBackgroundColor(Color.TRANSPARENT);
        tvTarif.setTextColor(Color.BLACK);
        tvTarif.setPaintFlags(tvTarif.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));

        // fond w pastille: vert fete7 ken disponible, rouge fete7 ken indisponible
        if (expert.isEstDisponible()) {
            ligneExpert.setBackgroundColor(Color.parseColor("#E8F8EE"));
            vDispo.setBackgroundColor(Color.GREEN);
        } else {
            ligneExpert.setBackgroundColor(Color.parseColor("#FDECEC"));
            vDispo.setBackgroundColor(Color.RED);
        }

        // regle conditionnelle: indisponible ET tarif > 50 DT
        if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50) {
            tvTarif.setTextColor(Color.RED);
            tvTarif.setPaintFlags(tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }

        return convertView;
    }
}