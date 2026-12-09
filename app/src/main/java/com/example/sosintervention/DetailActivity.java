package com.example.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

// 1 نشاط عرض بطاقة الخبير وتنفيذ الإجراءات الضمنية الآمنة
// 0) هذه الشاشة تعرض الملف الكامل للخبير المختار
// 1) تستقبل البيانات من MainActivity عبر Intent صريح
public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // 2 استرجاع عناصر الواجهة
        TextView tvRang = findViewById(R.id.tvRang);
        ImageView ivDetailIcone = findViewById(R.id.ivDetailIcone);
        TextView tvDetailNom = findViewById(R.id.tvDetailNom);
        TextView tvDetailSpecialite = findViewById(R.id.tvDetailSpecialite);
        TextView tvDetailTarif = findViewById(R.id.tvDetailTarif);
        TextView tvDetailDisponibilite = findViewById(R.id.tvDetailDisponibilite);
        TextView tvDetailTelephone = findViewById(R.id.tvDetailTelephone);
        TextView tvDetailEmail = findViewById(R.id.tvDetailEmail);
        TextView tvDetailCoords = findViewById(R.id.tvDetailCoords);
        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);

        // 3 قراءة البيانات المرسلة من MainActivity
        Intent intent = getIntent();
        String nom = intent.getStringExtra("XX_EXPERT_NOM");
        String specialite = intent.getStringExtra("XX_EXPERT_SPECIALITE");
        double tarif = intent.getDoubleExtra("XX_EXPERT_TARIF", 0.0);
        String telephone = intent.getStringExtra("XX_EXPERT_TELEPHONE");
        String email = intent.getStringExtra("XX_EXPERT_EMAIL");
        double latitude = intent.getDoubleExtra("XX_EXPERT_LATITUDE", 0.0);
        double longitude = intent.getDoubleExtra("XX_EXPERT_LONGITUDE", 0.0);
        boolean disponible = intent.getBooleanExtra("XX_EXPERT_DISPONIBLE", false);
        int iconeResId = intent.getIntExtra("XX_EXPERT_ICONE", android.R.drawable.ic_menu_manage);
        int position = intent.getIntExtra("XX_POSITION_LISTE", 1);
        int taille = intent.getIntExtra("XX_TAILLE_LISTE", 1);

        // 4 عرض الملف الكامل والترتيب
        tvRang.setText("Intervenant n°" + position + " sur " + taille);
        ivDetailIcone.setImageResource(iconeResId);
        tvDetailNom.setText(nom);
        tvDetailSpecialite.setText("Spécialité : " + specialite);
        tvDetailTarif.setText("Tarif : " + tarif + " DT/h");
        tvDetailDisponibilite.setText(disponible ? "Statut : Disponible" : "Statut : Indisponible");
        tvDetailTelephone.setText("Téléphone : " + telephone);
        tvDetailEmail.setText("Email : " + email);
        tvDetailCoords.setText("GPS : " + latitude + ", " + longitude);

        // 5 فتح لوحة الاتصال الهاتفي مع التحقق من وجود تطبيق مناسب
        btnAppeler.setOnClickListener(v -> {
            Intent callIntent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + telephone));
            if (callIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(callIntent);
            } else {
                Toast.makeText(this, "Aucune application téléphone disponible", Toast.LENGTH_SHORT).show();
            }
        });

        // 6 فتح تطبيق الخرائط على الإحداثيات مع التحقق من وجود تطبيق مناسب
        btnLocaliser.setOnClickListener(v -> {
            Uri geoUri = Uri.parse("geo:" + latitude + "," + longitude + "?q=" + latitude + "," + longitude + "(" + Uri.encode(nom != null ? nom : "Expert") + ")");
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, geoUri);
            if (mapIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(mapIntent);
            } else {
                Toast.makeText(this, "Aucune application de cartographie disponible", Toast.LENGTH_SHORT).show();
            }
        });

        // 7 إرسال طلب عرض سعر عبر البريد أو الرسائل مع التوقيع الكامل
        btnDevis.setOnClickListener(v -> {
            String sujet = "Demande de devis - " + specialite;
            String corps = "Bonjour " + nom + ",\nJe souhaiterais demander un devis pour une intervention en " + specialite + ".\n\nPrénom Nom";
            Intent mailIntent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + email));
            mailIntent.putExtra(Intent.EXTRA_SUBJECT, sujet);
            mailIntent.putExtra(Intent.EXTRA_TEXT, corps);
            if (mailIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(mailIntent);
            } else {
                Toast.makeText(this, "Aucune application de messagerie disponible", Toast.LENGTH_SHORT).show();
            }
        });
    }
}