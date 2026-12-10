package com.example.sosintervention;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class SpecialiteAdapter extends ArrayAdapter<SpecialiteItem> {

    public SpecialiteAdapter(@NonNull Context context, @NonNull List<SpecialiteItem> items) {
        super(context, 0, items);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        return createView(position, convertView, parent);
    }

    @Override
    public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        return createView(position, convertView, parent);
    }

    private View createView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_specialite_dropdown, parent, false);
        }

        ImageView ivIcon = convertView.findViewById(R.id.ivItemIcon);
        TextView tvLabel = convertView.findViewById(R.id.tvItemLabel);

        SpecialiteItem item = getItem(position);
        if (item != null) {
            ivIcon.setImageResource(item.getIconResId());
            tvLabel.setText(item.getLabel());
        }

        return convertView;
    }
}