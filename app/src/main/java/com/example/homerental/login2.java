package com.example.homerental;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.FirebaseDatabase;

public class login2 extends AppCompatActivity {
    TextView t1;
    EditText phone,pass;
    Button b;
    FirebaseDatabase firebaseDatabase;
    FirebaseAuth firebaseAuth;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_login2);
        t1 = findViewById(R.id.textView12);
        b = findViewById(R.id.button12);
        phone = findViewById(R.id.phone3);
        pass = findViewById(R.id.pass3);
        firebaseDatabase=FirebaseDatabase.getInstance();
         firebaseAuth=FirebaseAuth.getInstance();
        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!phone.getText().toString().isEmpty() && !pass.getText().toString().isEmpty())
                {
                    firebaseAuth.signInWithEmailAndPassword(phone.getText().toString(), pass.getText().toString()).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if (task.isSuccessful()) {
                              /*  FirebaseUser user = firebaseAuth.getCurrentUser();
                                Users users=new Users();
                                users.setId(user.getUid());
                                users.setUsername(user.getDisplayName());
                                users.setEmailid(user.getEmail());
                                users.setMobno(users.getMobno());*/

                               // users.setProfilepic(user.getPhotoUrl().toString());
                             //   firebaseDatabase.getReference().child("Users").child(user.getUid()).setValue(users);
                                Toast.makeText(login2.this, "Login Succesfull", Toast.LENGTH_SHORT).show();
                                Intent intent = new Intent(login2.this, MainActivity3.class);
                                startActivity(intent);
                            } else {
                                Toast.makeText(login2.this, "wrong username & password", Toast.LENGTH_SHORT).show();
                            }
                        }
                    });}
                  else{
                    Toast.makeText(login2.this, "Please enter username and Password ", Toast.LENGTH_SHORT).show();
                }
                }

        });


       t1.setOnClickListener(new View.OnClickListener()

            {
                @Override
                public void onClick (View v){
                Intent intent = new Intent(login2.this, MainActivity2.class);
                startActivity(intent);
            }
            });
        }}


