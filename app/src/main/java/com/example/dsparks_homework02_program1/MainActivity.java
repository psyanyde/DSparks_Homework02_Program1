/**
 * Author: David Sparks
 * Date: 10/05/2025
 * Program: Homework02 – Colors (RGB)
 * Description: RGB color mixer with three SeekBars; updates background/HEX; save/restore colors via ListView.
 */

package com.example.dsparks_homework02_program1;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private View rootView;
    private SeekBar sbR, sbG, sbB;
    private TextView tvR, tvG, tvB, tvHex, tvTitle;
    private Button btnSave;
    private ListView lvColors;

    private ArrayList<ColorInfo> colors = new ArrayList<>();
    private ColorAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // find views
        rootView = findViewById(R.id.rootView);
        sbR = findViewById(R.id.sbR);
        sbG = findViewById(R.id.sbG);
        sbB = findViewById(R.id.sbB);
        tvR = findViewById(R.id.tvR);
        tvG = findViewById(R.id.tvG);
        tvB = findViewById(R.id.tvB);
        tvHex = findViewById(R.id.tvHex);
        tvTitle = findViewById(R.id.tvTitle);
        btnSave = findViewById(R.id.btnSave);
        lvColors = findViewById(R.id.lvColors);

        adapter = new ColorAdapter(this, colors);
        lvColors.setAdapter(adapter);

        // update UI when any slider moves
        SeekBar.OnSeekBarChangeListener listener = new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar s, int p, boolean f) { updateUI(); }
            @Override public void onStartTrackingTouch(SeekBar s) {}
            @Override public void onStopTrackingTouch(SeekBar s) {}
        };
        sbR.setOnSeekBarChangeListener(listener);
        sbG.setOnSeekBarChangeListener(listener);
        sbB.setOnSeekBarChangeListener(listener);

        // save current color to list then reset to black
        btnSave.setOnClickListener(v -> {
            int r = sbR.getProgress(), g = sbG.getProgress(), b = sbB.getProgress();
            String hex = String.format("#%02X%02X%02X", r, g, b);
            if (!containsHex(hex)) {
                colors.add(new ColorInfo(r, g, b, hex));
                adapter.notifyDataSetChanged();
                Toast.makeText(this, "Saved " + hex, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Already in list", Toast.LENGTH_SHORT).show();
            }
            resetToBlack();
        });

        // tapping a saved row restores that color
        lvColors.setOnItemClickListener((parent, view, position, id) -> {
            ColorInfo ci = colors.get(position);
            sbR.setProgress(ci.getR());
            sbG.setProgress(ci.getG());
            sbB.setProgress(ci.getB());
            updateUI();
        });

        // long press deletes a saved color
        lvColors.setOnItemLongClickListener((parent, view, position, id) -> {
            colors.remove(position);
            adapter.notifyDataSetChanged();
            return true;
        });

        resetToBlack();
    }

    private boolean containsHex(String hex) {
        for (ColorInfo c : colors) if (c.getHex().equals(hex)) return true;
        return false;
    }

    private void updateUI() {
        int r = sbR.getProgress(), g = sbG.getProgress(), b = sbB.getProgress();
        tvR.setText("Red: " + r);
        tvG.setText("Green: " + g);
        tvB.setText("Blue: " + b);

        int color = Color.rgb(r, g, b);
        rootView.setBackgroundColor(color);

        String hex = String.format("#%02X%02X%02X", r, g, b);
        tvHex.setText("HEX: " + hex);

        int textColor = shouldUseLightText(r, g, b) ? Color.WHITE : Color.BLACK;
        tvR.setTextColor(textColor);
        tvG.setTextColor(textColor);
        tvB.setTextColor(textColor);
        tvHex.setTextColor(textColor);
        tvTitle.setTextColor(textColor);
    }

    //  luminance check for text contrast
    private boolean shouldUseLightText(int r, int g, int b) {
        double y = 0.299 * r + 0.587 * g + 0.114 * b;
        return y < 128;
    }

    private void resetToBlack() {
        sbR.setProgress(0);
        sbG.setProgress(0);
        sbB.setProgress(0);
        updateUI();
    }
}
