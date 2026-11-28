package com.fasogestion.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(25, 25, 25, 25);
        layout.setBackgroundColor(Color.rgb(245, 248, 245));

        TextView titre = new TextView(this);
        titre.setText("FASOGESTION");
        titre.setTextSize(30);
        titre.setTextColor(Color.rgb(0, 100, 50));
        titre.setGravity(Gravity.CENTER);

        TextView bienvenue = new TextView(this);
        bienvenue.setText("Bienvenue dans votre application de gestion commerciale.");
        bienvenue.setTextSize(18);
        bienvenue.setTextColor(Color.BLACK);
        bienvenue.setGravity(Gravity.CENTER);
        bienvenue.setPadding(10, 40, 10, 40);

        layout.addView(titre);
        layout.addView(bienvenue);

        setContentView(layout);
    }
}
