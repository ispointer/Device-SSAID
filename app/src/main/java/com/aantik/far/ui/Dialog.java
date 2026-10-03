package com.aantik.far.ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Switch;

import com.aantik.far.ssaid.ssaid;

import java.util.UUID;

/*
 * Created by aantik
 * 10/2/2026 6:04 PM
 *
 *   ⋆   ႔ ႔
 *     ᠸ^ ^ ⸝⸝
 *      |、˜〵
 *      じしˍ,)⁐̤ᐷ
 *
 * Fox Mode 🍺
 */
public class Dialog {

    @SuppressLint({"SetTextI18n", "HardwareIds", "WorldReadableFiles"})
    public static void show(Activity activity, ApplicationInfo app) {

        PackageManager pm = activity.getPackageManager();

        Drawable icon = app.loadIcon(pm);
        String name = app.loadLabel(pm).toString();
        String pkg = app.packageName;

        LinearLayout box = new LinearLayout(activity);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(20, 5, 20, 5);

        EditText id = new EditText(activity);
        id.setHint("Android ID");
        id.setSingleLine(true);

        try {
            id.setText(Settings.Secure.getString(activity.getContentResolver(), Settings.Secure.ANDROID_ID));
        } catch (Exception e) {
            id.setText("nill Ullu ");
        }

        box.addView(id);

        @SuppressLint("UseSwitchCompatOrMaterialCode")
        Switch instant = new Switch(activity);
        instant.setText("Instant apply");
        instant.setTextSize(16);
        instant.setChecked(true);

        box.addView(instant);

        @SuppressLint("UseSwitchCompatOrMaterialCode")
        Switch clearData = new Switch(activity);
        clearData.setText("Clear the app's data");
        clearData.setTextSize(16);
        clearData.setChecked(false);

        box.addView(clearData);

        AlertDialog.Builder builder = new AlertDialog.Builder(activity);

        builder.setTitle(name);

        builder.setView(box);

        builder.setNegativeButton("CANCEL", null);

        builder.setNeutralButton("RANDOM ID", null);

        builder.setPositiveButton("SAVE", new DialogInterface.OnClickListener() {

                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                        String androidId = id.getText().toString();

                        boolean instantApply = instant.isChecked();

                        boolean clear = clearData.isChecked();

                        try {
                            SharedPreferences prefs = activity.getSharedPreferences("ssaid_prefs", Context.MODE_PRIVATE);
                            prefs.edit().putBoolean("instant_apply", instantApply).putBoolean("clear_data", clear).apply();
                        } catch (Throwable ignored) {}

                        new ssaid(activity, androidId, pkg, instantApply, clear);

                    }
                }
        );

        final AlertDialog dialog = builder.create();

        dialog.setIcon(icon);

        dialog.show();

        dialog.getButton(AlertDialog.BUTTON_NEUTRAL).setOnClickListener(new View.OnClickListener() {

                                                                            @Override
                                                                            public void onClick(View v) {

                                                                                UUID uuid = UUID.randomUUID();

                                                                                String randomId = uuid.toString();

                                                                                randomId = randomId.replace("-", "");

                                                                                randomId = randomId.substring(0, 16);

                                                                                id.setText(randomId);

                                                                                id.setSelection(id.length());
                                                                            }
                                                                        }
        );
    }
}