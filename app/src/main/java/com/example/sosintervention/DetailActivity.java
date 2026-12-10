package com.example.sosintervention;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

// activite 2: fiche d'intervention
/*
- class DetailActivity hiya l'ecran mta3 les details mta3 l expert:
- - test9bel les extras mta3 lexpert men MainActivity via getIntent()
- - taffichi rang l intervenant, icone, nom w les infos completes (specialite, tarif, disponibilite, telephone, email, GPS)
- - tlanci les intents implicites (appel telephonique, carte geo, mail devis) b travers lancerIntent()
- - tverifi b resolveActivity() 9bal startActivity() w t'affichi Toast ken ma fammech application mwenfa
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

        // naffichiou les infos w nlawnow Disponible (vert) / Indisponible (rouge)
        String etat = disponible ? "Disponible" : "Indisponible";
        String infos =
                "Specialite : " + specialite +
                        "\nTarif : " + tarif + " DT/h" +
                        "\nDisponibilite : " + etat +
                        "\nTelephone : " + telephone +
                        "\nEmail : " + email +
                        "\nGPS : " + latitude + ", " + longitude;

        SpannableString spannableInfos = new SpannableString(infos);
        int startEtat = infos.indexOf(etat);
        if (startEtat >= 0) {
            int endEtat = startEtat + etat.length();
            int couleurEtat = disponible
                    ? Color.parseColor("#15803D")
                    : Color.parseColor("#DC2626");
            spannableInfos.setSpan(
                    new ForegroundColorSpan(couleurEtat),
                    startEtat,
                    endEtat,
                    Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            );
            spannableInfos.setSpan(
                    new StyleSpan(Typeface.BOLD),
                    startEtat,
                    endEtat,
                    Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            );
        }
        tvDetailInfos.setText(spannableInfos);

        // n'bloqueou les boutons ken l'expert indisponible
        float alphaBoutons = disponible ? 1.0f : 0.45f;
        btnAppeler.setEnabled(disponible);
        btnLocaliser.setEnabled(disponible);
        btnDevis.setEnabled(disponible);
        btnAppeler.setAlpha(alphaBoutons);
        btnLocaliser.setAlpha(alphaBoutons);
        btnDevis.setAlpha(alphaBoutons);

        // bouton Appeler (intent implicite ACTION_DIAL)
        btnAppeler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!disponible) {
                    Toast.makeText(DetailActivity.this, "Expert indisponible", Toast.LENGTH_SHORT).show();
                    return;
                }
                Intent callIntent = new Intent(Intent.ACTION_DIAL);
                callIntent.setData(Uri.parse("tel:" + telephone));
                lancerIntent(callIntent, "Action impossible : aucune application telephone trouvee");
            }
        });

        // bouton Localiser (intent implicite ACTION_VIEW + geo)
        btnLocaliser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!disponible) {
                    Toast.makeText(DetailActivity.this, "Expert indisponible", Toast.LENGTH_SHORT).show();
                    return;
                }
                Intent mapIntent = new Intent(Intent.ACTION_VIEW);
                mapIntent.setData(Uri.parse("geo:" + latitude + "," + longitude));
                lancerIntent(mapIntent, "Action impossible : aucune application carte trouvee");
            }
        });

        // bouton Demander un devis (intent implicite ACTION_SENDTO)
        btnDevis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!disponible) {
                    Toast.makeText(DetailActivity.this, "Expert indisponible", Toast.LENGTH_SHORT).show();
                    return;
                }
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