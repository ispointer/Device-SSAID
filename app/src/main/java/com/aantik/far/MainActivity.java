package com.aantik.far;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.LayoutInflater;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ListView;
import com.aantik.far.ui.Dialog;

import java.util.List;

/*
 * Created by aantik
 * 10/2/2026 6:01 PM
 *
 *   ⋆   ႔ ႔
 *     ᠸ^ ^ ⸝⸝
 *      |、˜〵
 *      じしˍ,)⁐̤ᐷ
 *
 * Fox Mode 🍺
 */


public class MainActivity extends Activity {

    ListView mList;
    List<ApplicationInfo> apps;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        mList = findViewById(R.id.List);

        PackageManager pm = getPackageManager();

        apps = pm.getInstalledApplications(0);

        mList.setAdapter(new BaseAdapter() {

            public int getCount() {
                return apps.size();
            }

            public Object getItem(int p) {
                return apps.get(p);
            }

            public long getItemId(int p) {
                return p;
            }

            @SuppressLint("ViewHolder")
            public View getView(int p, View mView, ViewGroup parent) {

                mView = LayoutInflater.from(MainActivity.this).inflate(R.layout.item_app, parent, false);

                ImageView icon = mView.findViewById(R.id.app_icon);

                TextView name = mView.findViewById(R.id.app_name);

                TextView pack = mView.findViewById(R.id.package_name);

                ApplicationInfo app = apps.get(p);

                icon.setImageDrawable(app.loadIcon(pm));
                name.setText(app.loadLabel(pm));
                pack.setText(app.packageName);

                mView.setOnClickListener(
                        new View.OnClickListener() {

                            @Override
                            public void onClick(View v) {
                                    /// caller
                                Dialog.show(MainActivity.this, app);
                            }
                        }
                );

                return mView;
            }
        });
    }
}

