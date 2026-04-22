package com.maruf.studentapp;

import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.Window;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class Admim_Activity extends AppCompatActivity {
    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admim);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.setStatusBarColor(Color.parseColor("#057CE0")); // Blue color
        }

        bottomNavigationView = findViewById(R.id.bottomNavigationView);


            lodeFragment(new Admim_Home_Fragment());

        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                int id = menuItem.getItemId();

                if (id == R.id.home_2){
                    lodeFragment(new Admim_Home_Fragment());
                    return true;
                }

               else if (id == R.id.notes_2){
                    lodeFragment(new Admim_Notes_Fragment());
                    return true;
                }

               else if (id == R.id.routine_2){
                    lodeFragment(new Admim_Routine_Fragment());
                    return true;
                }
                return true;
            }
        });

















    }

    private void lodeFragment(Fragment fragment){
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.frameLayout_2,fragment)
                .commit();
    }
}