/**
 * Author: David Sparks
 * Date: 10/05/2025
 * Program: Homework02 – Colors (RGB)
 * Description: Custom adapter for list rows showing color swatch, HEX, and (R,G,B).
 */

package com.example.dsparks_homework02_program1;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class ColorAdapter extends BaseAdapter {
    private Context ctx;
    private ArrayList<ColorInfo> data;
    private LayoutInflater inflater;

    public ColorAdapter(Context ctx, ArrayList<ColorInfo> data) {
        this.ctx = ctx;
        this.data = data;
        this.inflater = LayoutInflater.from(ctx);
    }

    @Override public int getCount() { return data.size(); }
    @Override public Object getItem(int position) { return data.get(position); }
    @Override public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View v = convertView;
        if (v == null) v = inflater.inflate(R.layout.list_item_color, parent, false);

        View swatch = v.findViewById(R.id.vSwatch);
        TextView tvHexItem = v.findViewById(R.id.tvHexItem);
        TextView tvRgbItem = v.findViewById(R.id.tvRgbItem);

        ColorInfo ci = data.get(position);
        int color = Color.rgb(ci.getR(), ci.getG(), ci.getB());
        swatch.setBackgroundColor(color);
        tvHexItem.setText(ci.getHex());
        tvRgbItem.setText("(" + ci.getR() + "," + ci.getG() + "," + ci.getB() + ")");
        return v;
    }
}
