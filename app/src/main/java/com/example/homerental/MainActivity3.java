package com.example.homerental;

import android.annotation.SuppressLint;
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

public class MainActivity3 extends AppCompatActivity {
Animation up,down;
    TextView t,t1;
    ImageView imageView;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);
        t=findViewById(R.id.textView5);
        t1=findViewById(R.id.textView4);
        imageView=findViewById(R.id.imageView4);

        String receivedText= getIntent().getStringExtra("user_input");
        t.setText(receivedText);

        Animation up = AnimationUtils.loadAnimation(MainActivity3.this, R.anim.left);
        t.setAnimation(up);
        Animation down = AnimationUtils.loadAnimation(MainActivity3.this, R.anim.right);
        t1.setAnimation(down);
        imageView.setAnimation(up);


        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {

                Intent intent = new Intent(MainActivity3.this, MainActivity4.class);
                startActivity(intent);
            }
        }, 1500);



    }
}