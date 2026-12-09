package com.example.sosintervention;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // 1) القائمة الكاملة للخبراء في الذاكرة
    private ArrayList<Expert> listeExperts = new ArrayList<>();

    // 2) دالة تعبئة القائمة بـ 12 خبيرا
    private void chargerExperts() {
        listeExperts.add(new Expert("Ahmed Ben Salah", "Plombier", 40, "+21620111222",
                "ahmed.plombier@sos.tn", 36.8065, 10.1815, true, android.R.drawable.ic_menu_manage));
        listeExperts.add(new Expert("Slim Trabelsi", "Serrurier", 65, "+21620222333",
                "slim.serrurier@sos.tn", 36.8190, 10.1658, false, android.R.drawable.ic_lock_lock));
        listeExperts.add(new Expert("Mohamed Gharbi", "Electricien", 45, "+21620333444",
                "mohamed.elec@sos.tn", 36.7948, 10.1432, true, android.R.drawable.ic_menu_preferences));
        listeExperts.add(new Expert("Karim Jlassi", "Réparateur Telecom", 55, "+21620444555",
                "karim.telecom@sos.tn", 36.8442, 10.2086, false, android.R.drawable.ic_menu_call));
        listeExperts.add(new Expert("Sami Mejri", "Réparateur machine à café", 35, "+21620555666",
                "sami.cafe@sos.tn", 36.8625, 10.1956, true, android.R.drawable.ic_menu_edit));
        listeExperts.add(new Expert("Hichem Dridi", "Climatisation", 70, "+21620666777",
                "hichem.clim@sos.tn", 36.7535, 10.2214, true, android.R.drawable.ic_menu_compass));
        listeExperts.add(new Expert("Walid Bouazizi", "Plombier", 60, "+21620777888",
                "walid.plombier@sos.tn", 36.8300, 10.1700, false, android.R.drawable.ic_menu_manage));
        listeExperts.add(new Expert("Nabil Chaabane", "Serrurier", 30, "+21620888999",
                "nabil.serrurier@sos.tn", 36.8010, 10.1790, true, android.R.drawable.ic_lock_lock));
        listeExperts.add(new Expert("Fares Hammami", "Electricien", 80, "+21620999000",
                "fares.elec@sos.tn", 36.8520, 10.2300, false, android.R.drawable.ic_menu_preferences));
        listeExperts.add(new Expert("Bilel Kacem", "Réparateur Telecom", 25, "+21621111222",
                "bilel.telecom@sos.tn", 36.7800, 10.1950, true, android.R.drawable.ic_menu_call));
        listeExperts.add(new Expert("Yassine Sassi", "Menuisier", 50, "+21621222333",
                "yassine.menuisier@sos.tn", 36.8150, 10.1500, false, android.R.drawable.ic_menu_edit));
        listeExperts.add(new Expert("Anis Mansouri", "Vitrier", 58, "+21621333444",
                "anis.vitrier@sos.tn", 36.8400, 10.1900, true, android.R.drawable.ic_menu_gallery));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 3) تحميل الخبراء عند تشغيل التطبيق
        chargerExperts();
    }
}