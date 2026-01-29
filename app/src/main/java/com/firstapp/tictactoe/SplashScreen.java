package com.firstapp.tictactoe;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SplashScreen extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash_screen);
        ImageView img1;
        img1 = findViewById(R.id.img1);
        Animation rotate;
        rotate = AnimationUtils.loadAnimation(this,R.anim.rotate);
        img1.setAnimation(rotate);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent tIcon;
                tIcon = new Intent(SplashScreen.this , MainActivity.class);
                startActivity(tIcon);
                finish();
            }
        },2000);

    }
}