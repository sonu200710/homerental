package com.example.homerental;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class MainActivity extends AppCompatActivity {
    Animation up, down;
    ImageView imageView;
    TextView textView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        imageView = findViewById(R.id.imageView);
        textView = findViewById(R.id.textView);
        Animation up = AnimationUtils.loadAnimation(MainActivity.this, R.anim.left);
        imageView.setAnimation(up);
        Animation down = AnimationUtils.loadAnimation(MainActivity.this, R.anim.right);
        textView.setAnimation(down);
        FirebaseUser firebaseUser= FirebaseAuth.getInstance().getCurrentUser();
        Thread t=new Thread() {
            public void run() {
                try {
                    sleep(3000);
                    if (firebaseUser != null) {
                        Intent intent = new Intent(MainActivity.this, MainActivity4.class);
                        startActivity(intent);
                    } else {
                        Intent intent = new Intent(MainActivity.this, login2.class);
                        startActivity(intent);
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                super.run();
            }
        };
        t.start();

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(MainActivity.this, login2.class);
                startActivity(intent);
            }
        }, 1500);

    }
}