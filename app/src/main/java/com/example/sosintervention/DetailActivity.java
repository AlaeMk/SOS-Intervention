package com.example.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

// activite 2: fiche d'intervention
/*
 * class DetailActivity hi*ya l'ecran mta3 les details mta3 l expert:
 * - test9bel les extras mta3 lexpert men MainActivity via getIntent()
 * - taffichi rang l intervenant, icone, nom w les infos completes (specialite, tarif, disponibilite, telephone, email, GPS)
 * - tlanci les intents implicites (appel telephonique, carte geo, mail devis) b travers lancerIntent()
 * - tverifi b resolveActivity() 9bal startActivity() w t'affichi Toast ken ma fammech application mwenfa
 */
public class DetailActivity extends AppCompatActivity {

    private String nom;
    private String specialite;
    private double tarif;
    private String telephone;
    private String email;
    private double latitude;
    private double longitude;
    private boolean disponible;
    private int icone;
    private int position;
    private int total;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // njibou les extras men MainActivity
        Intent intent = getIntent();
        nom = intent.getStringExtra("AB_NOM");
        specialite = intent.getStringExtra("AB_SPECIALITE");
        tarif = intent.getDoubleExtra("AB_TARIF", 0);
        telephone = intent.getStringExtra("AB_TELEPHONE");
        email = intent.getStringExtra("AB_EMAIL");
        latitude = intent.getDoubleExtra("AB_LATITUDE", 0);
        longitude = intent.getDoubleExtra("AB_LONGITUDE", 0);
        disponible = intent.getBooleanExtra("AB_DISPONIBLE", false);
        icone = intent.getIntExtra("AB_ICONE", android.R.drawable.ic_menu_help);
        position = intent.getIntExtra("AB_POSITION", 0);
        total = intent.getIntExtra("AB_TOTAL", 12);

        TextView tvRang = findViewById(R.id.tvRang);
        ImageView ivDetailIcone = findViewById(R.id.ivDetailIcone);
        TextView tvDetailNom = findViewById(R.id.tvDetailNom);
        TextView tvDetailInfos = findViewById(R.id.tvDetailInfos);

        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);

        // naffichiou rang w profil complet
        int rang = position + 1;
        tvRang.setText("Intervenant n°" + rang + " sur " + total);
        ivDetailIcone.setImageResource(icone);
        tvDetailNom.setText(nom);

        String etat = disponible ? "Disponible" : "Indisponible";
        tvDetailInfos.setText(
                "Specialite : " + specialite +
                        "\nTarif : " + tarif + " DT/h" +
                        "\nDisponibilite : " + etat +
                        "\nTelephone : " + telephone +
                        "\nEmail : " + email +
                        "\nGPS : " + latitude + ", " + longitude
        );

        // bouton Appeler (intent implicite ACTION_DIAL)
        btnAppeler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent callIntent = new Intent(Intent.ACTION_DIAL);
                callIntent.setData(Uri.parse("tel:" + telephone));
                lancerIntent(callIntent, "Action impossible : aucune application telephone trouvee");
            }
        });

        // bouton Localiser (intent implicite ACTION_VIEW + geo)
        btnLocaliser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent mapIntent = new Intent(Intent.ACTION_VIEW);
                mapIntent.setData(Uri.parse("geo:" + latitude + "," + longitude));
                lancerIntent(mapIntent, "Action impossible : aucune application carte trouvee");
            }
        });

        // bouton Demander un devis (intent implicite ACTION_SENDTO)
        btnDevis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent mailIntent = new Intent(Intent.ACTION_SENDTO);
                mailIntent.setData(Uri.parse("mailto:" + email));
                mailIntent.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis - " + specialite);
                mailIntent.putExtra(Intent.EXTRA_TEXT,
                        "Bonjour " + nom + ", je demande un devis pour " + specialite + ".\nAlae Benelmekki");
                lancerIntent(mailIntent, "Action impossible : aucune application messagerie trouvee");
            }
        });
    }

    // verifier b resolveActivity 9bal startActivity
    private void lancerIntent(Intent intent, String msgErreur) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, msgErreur, Toast.LENGTH_SHORT).show();
        }
    }
}