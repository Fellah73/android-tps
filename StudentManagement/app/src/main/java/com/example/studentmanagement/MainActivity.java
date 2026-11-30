package com.example.studentmanagement;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;



public class MainActivity extends AppCompatActivity {

    private static final int REQUEST_EDIT_PROFILE = 200;

    // Composants graphiques
    private TextView tvHeaderNom, tvNom, tvFormation, tvMatricule, tvEmail;
    private ImageView imgHeaderProfile, imgProfile;
    private Button btnModifierProfil;

    // Valeurs actuelles conservées pour pré-remplir EditProfile
    private String specialiteActuelle = "Développement logiciel";
    private String niveauActuel = "Master 2";
    private String imageUriActuelle = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. Initialisation des composants graphiques
        tvHeaderNom = findViewById(R.id.tvHeaderNom);
        tvNom = findViewById(R.id.tvNom);
        tvFormation = findViewById(R.id.tvFormation);
        tvMatricule = findViewById(R.id.tvMatricule);
        tvEmail = findViewById(R.id.tvEmail);
        imgHeaderProfile = findViewById(R.id.imgHeaderProfile);
        imgProfile = findViewById(R.id.imgProfile);
        btnModifierProfil = findViewById(R.id.btnModifierProfil);

        // 2. Programmation du bouton Modifier mon profil
        btnModifierProfil.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, EditProfile.class);

            String matriculeBrut = tvMatricule.getText().toString().replace("Matricule : ", "");

            intent.putExtra("nom", tvNom.getText().toString());
            intent.putExtra("matricule", matriculeBrut);
            intent.putExtra("email", tvEmail.getText().toString());
            intent.putExtra("specialite", specialiteActuelle);
            intent.putExtra("niveau", niveauActuel);
            intent.putExtra("image", imageUriActuelle);

            startActivityForResult(intent, REQUEST_EDIT_PROFILE);
        });
    }

    // 3. Récupération des informations modifiées depuis EditProfile
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_EDIT_PROFILE && resultCode == Activity.RESULT_OK && data != null) {
            String nouveauNom = data.getStringExtra("nom");
            String nouveauMatricule = data.getStringExtra("matricule");
            String nouvelEmail = data.getStringExtra("email");
            String nouvelleSpecialite = data.getStringExtra("specialite");
            String nouveauNiveau = data.getStringExtra("niveau");
            String nouvelleImage = data.getStringExtra("image");

            if (nouveauNom != null) {
                tvNom.setText(nouveauNom);
                tvHeaderNom.setText("Bonjour, " + nouveauNom + " 👋");
            }
            if (nouveauMatricule != null) {
                tvMatricule.setText("Matricule : " + nouveauMatricule);
            }
            if (nouvelEmail != null) {
                tvEmail.setText(nouvelEmail);
            }
            if (nouvelleSpecialite != null && nouveauNiveau != null) {
                specialiteActuelle = nouvelleSpecialite;
                niveauActuel = nouveauNiveau;
                tvFormation.setText(niveauActuel + " - " + specialiteActuelle);
            }
            if (nouvelleImage != null && !nouvelleImage.isEmpty()) {
                imageUriActuelle = nouvelleImage;
                Uri uri = Uri.parse(nouvelleImage);
                imgProfile.setImageURI(uri);
                imgHeaderProfile.setImageURI(uri);
            }
        }
    }
}