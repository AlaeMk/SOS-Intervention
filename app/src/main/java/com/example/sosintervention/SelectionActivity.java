package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class SelectionActivity extends AppCompatActivity {

    private Spinner spSpecialite;
    private EditText etBudgetMax;
    private CheckBox cbSelectionDispo;
    private Button btnRechercherExperts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_selection);

        spSpecialite = findViewById(R.id.spSpecialite);
        etBudgetMax = findViewById(R.id.etBudgetMax);
        cbSelectionDispo = findViewById(R.id.cbSelectionDispo);
        btnRechercherExperts = findViewById(R.id.btnRechercherExperts);

        List<SpecialiteItem> items = new ArrayList<>();
        items.add(new SpecialiteItem("Tous les services", R.drawable.i4));
        items.add(new SpecialiteItem("Plombier", R.drawable.i5));
        items.add(new SpecialiteItem("Serrurier", R.drawable.i6));
        items.add(new SpecialiteItem("Reparateur machine a cafe", R.drawable.i7));
        items.add(new SpecialiteItem("Reparateur Telecom", R.drawable.i8));
        items.add(new SpecialiteItem("Electricien", R.drawable.i9));

        SpecialiteAdapter adapter = new SpecialiteAdapter(this, items);
        spSpecialite.setAdapter(adapter);

        btnRechercherExperts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SpecialiteItem selected = (SpecialiteItem) spSpecialite.getSelectedItem();
                String specialiteChoisie = selected != null ? selected.getLabel() : "Tous les services";
                boolean uniquementDispo = cbSelectionDispo.isChecked();

                double budgetMax = -1.0;
                String texteBudget = etBudgetMax.getText().toString().trim();

                if (!TextUtils.isEmpty(texteBudget)) {
                    try {
                        budgetMax = Double.parseDouble(texteBudget);
                        if (budgetMax <= 0) {
                            Toast.makeText(SelectionActivity.this, "Entrez un budget positif", Toast.LENGTH_SHORT).show();
                            return;
                        }
                    } catch (NumberFormatException e) {
                        Toast.makeText(SelectionActivity.this, "Budget invalide", Toast.LENGTH_SHORT).show();
                        return;
                    }
                }

                Intent intent = new Intent(SelectionActivity.this, MainActivity.class);
                intent.putExtra("EXTRA_SPECIALITE", specialiteChoisie);
                intent.putExtra("EXTRA_BUDGET_MAX", budgetMax);
                intent.putExtra("EXTRA_DISPO_ONLY", uniquementDispo);
                startActivity(intent);
            }
        });
    }
}