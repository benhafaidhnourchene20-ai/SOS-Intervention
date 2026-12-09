package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

// 1 النشاط الرئيسي لعرض قائمة الخبراء والفلترة
// 0) الشاشة الرئيسية: دليل الخبراء مع فلتر التوفر
// 1) تستعمل ListView مع ExpertAdapters
public class MainActivity extends AppCompatActivity {

    // 2 قائمة جميع الخبراء والقائمة المعروضة حالياً
    private final ArrayList<Expert> listeExperts = new ArrayList<>();
    private final ArrayList<Expert> listeAffichee = new ArrayList<>();

    // 3 المحوّل يُنشأ مرة واحدة فقط
    private ExpertAdapter adapter;
    private CheckBox cbDisponibles;
    private ListView listViewExperts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 4 ربط عناصر الواجهة
        cbDisponibles = findViewById(R.id.cbDisponibles);
        listViewExperts = findViewById(R.id.listViewExperts);

        // 5 تعبئة 12 خبيراً متنوعاً
        chargerExperts();
        listeAffichee.addAll(listeExperts);

        // 6 تهيئة المحوّل مرة واحدة وربطه بالقائمة
        adapter = new ExpertAdapter(this, R.layout.item_expert, listeAffichee);
        listViewExperts.setAdapter(adapter);

        // 7 تحديث القائمة عند تغيير حالة الفلتر دون إعادة إنشاء المحوّل
        cbDisponibles.setOnCheckedChangeListener((buttonView, isChecked) -> filtrerExperts(isChecked));

        // 8 فتح صفحة التفاصيل عند النقر على عنصر
        listViewExperts.setOnItemClickListener((parent, view, position, id) -> {
            Expert expertSelectionne = listeAffichee.get(position);
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra("XX_EXPERT_NOM", expertSelectionne.getNom());
            intent.putExtra("XX_EXPERT_SPECIALITE", expertSelectionne.getSpecialite());
            intent.putExtra("XX_EXPERT_TARIF", expertSelectionne.getTarifHoraire());
            intent.putExtra("XX_EXPERT_TELEPHONE", expertSelectionne.getTelephone());
            intent.putExtra("XX_EXPERT_EMAIL", expertSelectionne.getEmail());
            intent.putExtra("XX_EXPERT_LATITUDE", expertSelectionne.getLatitude());
            intent.putExtra("XX_EXPERT_LONGITUDE", expertSelectionne.getLongitude());
            intent.putExtra("XX_EXPERT_DISPONIBLE", expertSelectionne.isEstDisponible());
            intent.putExtra("XX_EXPERT_ICONE", expertSelectionne.getIconeResId());
            intent.putExtra("XX_POSITION_LISTE", position + 1);
            intent.putExtra("XX_TAILLE_LISTE", listeAffichee.size());
            startActivity(intent);
        });
    }

    // 9 دالة فلترة الخبراء حسب التوفر
    private void filtrerExperts(boolean uniquementDisponibles) {
        listeAffichee.clear();
        for (Expert expert : listeExperts) {
            if (!uniquementDisponibles || expert.isEstDisponible()) {
                listeAffichee.add(expert);
            }
        }
        adapter.notifyDataSetChanged();
    }

    // 10 تحميل 12 خبيراً في الذاكرة
    private void chargerExperts() {
        int ic = android.R.drawable.ic_menu_manage;
        listeExperts.add(new Expert("Ahmed Ben Salah", "Plombier", 40.0, "+21620111001", "ahmed.plombier@sos.tn", 36.8065, 10.1815, true, ic));
        listeExperts.add(new Expert("Slim Trabelsi", "Serrurier", 65.0, "+21620111002", "slim.serrurier@sos.tn", 36.8190, 10.1658, false, ic));
        listeExperts.add(new Expert("Mohamed Gharbi", "Réparateur machine à café", 55.0, "+21620111003", "mohamed.cafe@sos.tn", 36.7948, 10.1790, false, ic));
        listeExperts.add(new Expert("Karim Jlassi", "Réparateur Telecom", 45.0, "+21620111004", "karim.telecom@sos.tn", 36.8350, 10.2400, true, ic));
        listeExperts.add(new Expert("Youssef Mansouri", "Électricien", 50.0, "+21620111005", "youssef.elec@sos.tn", 36.8002, 10.1860, true, ic));
        listeExperts.add(new Expert("Nadia Bouazizi", "Frigoriste", 70.0, "+21620111006", "nadia.clim@sos.tn", 36.8500, 10.1900, false, ic));
        listeExperts.add(new Expert("Hichem Khelifi", "Plombier", 35.0, "+21620111007", "hichem.plomb@sos.tn", 36.7750, 10.2100, true, ic));
        listeExperts.add(new Expert("Sonia Mejri", "Serrurier", 60.0, "+21620111008", "sonia.serr@sos.tn", 36.8100, 10.1500, false, ic));
        listeExperts.add(new Expert("Walid Chaabane", "Réparateur machine à café", 48.0, "+21620111009", "walid.cafe@sos.tn", 36.8280, 10.1720, true, ic));
        listeExperts.add(new Expert("Amine Ben Amor", "Réparateur Telecom", 52.0, "+21620111010", "amine.tel@sos.tn", 36.7900, 10.1450, true, ic));
        listeExperts.add(new Expert("Rami Ayari", "Électricien", 80.0, "+21620111011", "rami.elec@sos.tn", 36.8420, 10.2150, false, ic));
        listeExperts.add(new Expert("Meriem Dridi", "Vitrier", 42.0, "+21620111012", "meriem.vitre@sos.tn", 36.8150, 10.2050, true, ic));
    }
}