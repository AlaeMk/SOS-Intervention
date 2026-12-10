package com.example.sosintervention;

public class SpecialiteItem {
    private final String label;
    private final int iconResId;

    public SpecialiteItem(String label, int iconResId) {
        this.label = label;
        this.iconResId = iconResId;
    }

    public String getLabel() {
        return label;
    }

    public int getIconResId() {
        return iconResId;
    }
}