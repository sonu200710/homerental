package com.example.homerental;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity7 extends AppCompatActivity {

    ImageView imageView,imageview1;
    TextView tvtitle, tvdescrip, tvrating, tvprice;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main7);
        imageView = findViewById(R.id.imageView8);
        imageview1=findViewById(R.id.TV_MAP);
        tvtitle = findViewById(R.id.tvtitleone);
        tvdescrip = findViewById(R.id.TV_Descripone);
        tvrating = findViewById(R.id.TV_Ratingone);
        tvprice = findViewById(R.id.TV_Priceone);

        Intent intent = getIntent();
        String title = intent.getStringExtra("Name");
        String descrip = intent.getStringExtra("Address");
        String rating = intent.getStringExtra("contact");
        String price = intent.getStringExtra("Rate");
        int image = intent.getIntExtra("image", 0);
        int image1=intent.getIntExtra("image1",0);

        tvtitle.setText(title);
        tvdescrip.setText(descrip);
        tvrating.setText(rating);
        tvprice.setText(price);
        imageView.setImageResource(image);
        imageview1.setImageResource(image1);

        imageview1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(MainActivity7.this,map.class);
                startActivity(intent);
            }
        });
    }
}