package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

// 1 محوّل مخصص لعرض عناصر قائمة الخبراء داخل ListView
// 0) هذا الكلاس مسؤول عن عرض كل خبير في سطر من القائمة
// 1) يرث من ArrayAdapter كما يطلب الأستاذ
public class ExpertAdapter extends ArrayAdapter<Expert> {

    private final LayoutInflater inflater;
    private final int itemLayoutResId;

    // 2 مُنشئ المحوّل يعتمد على ArrayAdapter<Expert>
    public ExpertAdapter(@NonNull Context context, int resource, @NonNull List<Expert> objects) {
        super(context, resource, objects);
        this.inflater = LayoutInflater.from(context);
        this.itemLayoutResId = resource;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // 3 إعادة استخدام الصف إن أمكن لتحسين الأداء
        View rowView = convertView;
        if (rowView == null) {
            rowView = inflater.inflate(itemLayoutResId, parent, false);
        }

        // 4 استرجاع عناصر التصميم داخل item_expert.xml
        ImageView ivIcone = rowView.findViewById(R.id.ivIcone);
        TextView tvNom = rowView.findViewById(R.id.tvNom);
        TextView tvSpecialite = rowView.findViewById(R.id.tvSpecialite);
        TextView tvTarif = rowView.findViewById(R.id.tvTarif);
        View viewDisponibilite = rowView.findViewById(R.id.viewDisponibilite);

        Expert expert = getItem(position);
        if (expert != null) {
            // 5 تعبئة البيانات الأساسية للخبير
            ivIcone.setImageResource(expert.getIconeResId());
            tvNom.setText(expert.getNom());
            tvSpecialite.setText(expert.getSpecialite());
            tvTarif.setText(expert.getTarifHoraire() + " DT/h");

            // 6 مؤشر التوفر: أخضر إذا كان متاحاً وأحمر إذا كان غير متاح
            if (viewDisponibilite != null) {
                viewDisponibilite.setBackgroundColor(
                        expert.isEstDisponible() ? Color.parseColor("#2E7D32") : Color.parseColor("#C62828")
                );
            }

            // 7 قاعدة العرض الشرطية: غير متاح والسعر أكبر من 50 د.ت
            boolean conditionSpeciale = !expert.isEstDisponible() && expert.getTarifHoraire() > 50.0;
            if (conditionSpeciale) {
                rowView.setBackgroundColor(Color.parseColor("#E0E0E0"));
                tvTarif.setTextColor(Color.RED);
                tvTarif.setPaintFlags(tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            } else {
                // 8 الإبقاء على النمط الافتراضي في بقية الحالات
                rowView.setBackgroundColor(Color.TRANSPARENT);
                tvTarif.setTextColor(Color.BLACK);
                tvTarif.setPaintFlags(tvTarif.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
            }
        }

        return rowView;
    }
}