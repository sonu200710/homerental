package com.example.homerental;
import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.homerental.fragment.profileFragment;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

public class MainActivity2 extends AppCompatActivity {

    EditText no,name,pass,phoneno;
    Button button;
    Spinner s;
    RadioGroup radioGroup;
    FirebaseAuth firebaseAuth;
    FirebaseDatabase database;
    ProgressDialog progressDialog;




    String[]State={"Select State","Maharashtra","MadyPradesh","Gujarat","Assam","Bihar","Goa"};
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        no=findViewById(R.id.phone);
        database=FirebaseDatabase.getInstance();

        name = findViewById(R.id.user);
        pass = findViewById(R.id.pass00);
        phoneno = findViewById(R.id.pass01);
        button = findViewById(R.id.button);
        radioGroup=findViewById(R.id.radio);
        s=findViewById(R.id.spinner);
        progressDialog=new ProgressDialog(this);
        progressDialog.setTitle("Creating Account....");
        progressDialog.setMessage("We are creating your user account");






        firebaseAuth= FirebaseAuth.getInstance();
        ArrayAdapter a = new ArrayAdapter(MainActivity2.this, android.R.layout.simple_spinner_dropdown_item, State);
        s.setAdapter(a);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = no.getText().toString().trim();
                String password = pass.getText().toString().trim();


                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.GINGERBREAD) {
                    if (no.getText().toString().isEmpty()) {
                        no.setError("Enter Emailid");
                        no.requestFocus();
                        return;

                    }
                }
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.GINGERBREAD) {
                    if (name.getText().toString().isEmpty()) {
                        name.setError("Please Enter Your Name");
                        name.requestFocus();
                        return;

                    }
                }
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.GINGERBREAD) {
                    if (pass.getText().toString().isEmpty()) {
                        pass.setError("Please Enter Password");
                        pass.requestFocus();
                        return;
                    }
                }
                int selectedId = radioGroup.getCheckedRadioButtonId();
                if (selectedId == -1) {
                    Toast.makeText(MainActivity2.this, "Please select a gender", Toast.LENGTH_SHORT).show();
                    return;
                } else {
                    RadioButton selectedRadio = findViewById(selectedId);
                    String gender = selectedRadio.getText().toString();


                }


                firebaseAuth.createUserWithEmailAndPassword(no.getText().toString(),pass.getText().toString()).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {

                        Toast.makeText(MainActivity2.this, "Regirstation Succesfull", Toast.LENGTH_SHORT).show();
                        Users users=new Users(name.getText().toString(),no.getText().toString(),phoneno.getText().toString(),task.getResult().getUser().getUid());

                        String id= task.getResult().getUser().getUid();
                        database.getReference().child("Users").child(id).setValue(users);
                        Toast.makeText(MainActivity2.this, "User created successfully", Toast.LENGTH_SHORT).show();

                        Intent intent=new Intent(MainActivity2.this, login2.class);
                        startActivity(intent);
                    }

                });

            }


        });
}
}