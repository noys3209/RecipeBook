package com.noy.recipebook;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    private ImageView ivSplashLogo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        ivSplashLogo = findViewById(R.id.ivSplashLogo);

        // הפעלת אנימציית ה-Fade In על הלוגו
        Animation fadeInAnimation = AnimationUtils.loadAnimation(SplashActivity.this, R.anim.tween);
        ivSplashLogo.startAnimation(fadeInAnimation);

        // טיימר של 3 שניות ומעבר למסך ההתחברות
        Thread mSplashThread = new Thread() {
            @Override
            public void run() {
                try {
                    synchronized (this) {
                        wait(3000);
                    }
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }

                Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        };
        mSplashThread.start();
    }
}