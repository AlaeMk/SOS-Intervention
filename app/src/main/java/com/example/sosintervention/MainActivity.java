package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;
/*
- class MainActivity hya l ecran loul mta3 l'application:
- - tchargi liste mta3 12 experts fel memoire
- - taffichihom fi ListView via ExpertAdapter
- - tfiltri bel CheckBox (disponibles barka) 3la nafs l adapter blech ma t3awed tinstanciih
- - ki tenzel 3la ligne, tab3ath ma3loumet l expert b Intent explicite lel DetailActivity
 */
// activite 1: l'annuaire
public class MainActivity extends AppCompatActivity {

    private List<Expert> tousExperts;
    private List<Expert> expertsAffiches;
    private ExpertAdapter adapter;
    private CheckBox cbDisponibles;
    private ListView lvExperts;

    private String specialiteFiltre;
    private double budgetMaxFiltre;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cbDisponibles = findViewById(R.id.cbDisponibles);
        lvExperts = findViewById(R.id.lvExperts);

        specialiteFiltre = getIntent().getStringExtra("EXTRA_SPECIALITE");
        if (specialiteFiltre == null) {
            specialiteFiltre = "Tous les services";
        }
        budgetMaxFiltre = getIntent().getDoubleExtra("EXTRA_BUDGET_MAX", -1.0);
        boolean dispoInitial = getIntent().getBooleanExtra("EXTRA_DISPO_ONLY", false);

        // nchargiw 12 experts fel memoire
        tousExperts = chargerExperts();
        expertsAffiches = new ArrayList<>();

        // na3mlou creation mta3 l adapter mara barka
        adapter = new ExpertAdapter(this, expertsAffiches);
        lvExperts.setAdapter(adapter);

        cbDisponibles.setChecked(dispoInitial);
        appliquerFiltres(dispoInitial);

        // filtre dynamique 3la nafs l adapter blech reinstanciation
        cbDisponibles.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                appliquerFiltres(isChecked);
            }
        });

        // clic 3la ligne -> DetailActivity b intent explicite
        lvExperts.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Expert e = expertsAffiches.get(position);

                Intent intent = new Intent(MainActivity.this, DetailActivity.class);
                intent.putExtra("AB_NOM", e.getNom());
                intent.putExtra("AB_SPECIALITE", e.getSpecialite());
                intent.putExtra("AB_TARIF", e.getTarifHoraire());
                intent.putExtra("AB_TELEPHONE", e.getTelephone());
                intent.putExtra("AB_EMAIL", e.getEmail());
                intent.putExtra("AB_LATITUDE", e.getLatitude());
                intent.putExtra("AB_LONGITUDE", e.getLongitude());
                intent.putExtra("AB_DISPONIBLE", e.isEstDisponible());
                intent.putExtra("AB_ICONE", e.getIconeResId());
                intent.putExtra("AB_POSITION", position);
                intent.putExtra("AB_TOTAL", expertsAffiches.size());

                startActivity(intent);
            }
        });
    }

    // mise a jour mta3 nafs l'adapter
    private void appliquerFiltres(boolean uniquementDisponibles) {
        List<Expert> temp = new ArrayList<>();
        for (Expert e : tousExperts) {
            boolean okSpecialite = "Tous les services".equals(specialiteFiltre)
                    || e.getSpecialite().equalsIgnoreCase(specialiteFiltre);
            boolean okBudget = (budgetMaxFiltre < 0) || (e.getTarifHoraire() <= budgetMaxFiltre);
            boolean okDispo = !uniquementDisponibles || e.isEstDisponible();

            if (okSpecialite && okBudget && okDispo) {
                temp.add(e);
            }
        }
        adapter.clear();
        adapter.addAll(temp);
        adapter.notifyDataSetChanged();
    }

    // creation mta3 12 experts varies
    private List<Expert> chargerExperts() {
        List<Expert> liste = new ArrayList<>();

        liste.add(new Expert("Ali Mansour", "Plombier", 45.0, "20111222", "ali@mail.tn", 36.8065, 10.1815, true, R.drawable.avatar_ali));
        liste.add(new Expert("Sami Tounsi", "Serrurier", 65.0, "21333444", "sami@mail.tn", 36.8188, 10.1659, false, R.drawable.avatar_sami));
        liste.add(new Expert("Nadia Mejri", "Reparateur machine a cafe", 40.0, "22555666", "nadia@mail.tn", 36.8340, 10.1450, true, R.drawable.avatar_nadia));
        liste.add(new Expert("Mehdi Gharbi", "Reparateur Telecom", 55.0, "23777888", "mehdi@mail.tn", 36.7992, 10.1706, true, R.drawable.avatar_mehdi));
        liste.add(new Expert("Youssef Kacem", "Electricien", 70.0, "24999000", "youssef@mail.tn", 36.8510, 10.1950, false, R.drawable.avatar_youssef));
        liste.add(new Expert("Ines Trabelsi", "Plombier", 50.0, "25123456", "ines@mail.tn", 36.8665, 10.1647, true, R.drawable.avatar_ines));
        liste.add(new Expert("Hichem Riahi", "Serrurier", 35.0, "26654321", "hichem@mail.tn", 36.7820, 10.2150, false, R.drawable.avatar_hichem));
        liste.add(new Expert("Amira Jaziri", "Reparateur Telecom", 48.0, "27987654", "amira@mail.tn", 36.8420, 10.2710, true, R.drawable.avatar_amira));
        liste.add(new Expert("Rami Khelifi", "Electricien", 80.0, "28112233", "rami@mail.tn", 36.8005, 10.1860, false, R.drawable.avatar_rami));
        liste.add(new Expert("Salma Ben Salah", "Reparateur machine a cafe", 42.0, "29445566", "salma@mail.tn", 36.8210, 10.1800, true, R.drawable.avatar_salma));
        liste.add(new Expert("Bilel Sassi", "Plombier", 60.0, "50778899", "bilel@mail.tn", 36.7900, 10.1500, false, R.drawable.avatar_bilel));
        liste.add(new Expert("Leila Dridi", "Serrurier", 52.0, "51223344", "leila@mail.tn", 36.8550, 10.2100, true, R.drawable.avatar_leila));

        return liste;
    }
}