package com.example.layanfrag;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class MainActivity extends AppCompatActivity {
    private BottomNavigationView nav;
    public static FrameLayout exitP,homeP,dashP;
    private fragment1 homefrag;
    private fragment2 exitfrag;
    private fragment3 dashfrag;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        homeP=findViewById(R.id.frHome);
        exitP=findViewById(R.id.frExit);
        dashP=findViewById(R.id.frDash);
        homefrag=new fragment1();
        exitfrag=new fragment2();
        dashfrag=new fragment3();
        getSupportFragmentManager().beginTransaction().replace(R.id.frDash,dashfrag).commit();
        getSupportFragmentManager().beginTransaction().replace(R.id.frExit,exitfrag).commit();
        getSupportFragmentManager().beginTransaction().replace(R.id.frHome,homefrag).commit();
        homeP.setVisibility(View.VISIBLE);
        exitP.setVisibility(View.INVISIBLE);
        dashP.setVisibility(View.INVISIBLE);
        nav=findViewById(R.id.navigation);
        nav.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                if (item.getItemId()==R.id.home){
                    homeP.setVisibility(View.VISIBLE);
                    exitP.setVisibility(View.INVISIBLE);
                    dashP.setVisibility(View.INVISIBLE);
                }
                if (item.getItemId()==R.id.exit){
                    homeP.setVisibility(View.INVISIBLE);
                    exitP.setVisibility(View.VISIBLE);
                    dashP.setVisibility(View.INVISIBLE);
                }
                if (item.getItemId()==R.id.dash){
                    homeP.setVisibility(View.INVISIBLE);
                    exitP.setVisibility(View.INVISIBLE);
                    dashP.setVisibility(View.VISIBLE);
                }
                return true;
            }
        });

    }
}