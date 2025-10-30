package com.example.homerental.fragment;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.homerental.R;
import com.example.homerental.Users;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.squareup.picasso.Picasso;

import java.util.HashMap;

public class profileFragment extends Fragment {

    TextView emailText, usernameText, passwordText, mobText, saveBtn;
    ImageView profileImage, plusBtn;
    FirebaseAuth auth;
    FirebaseDatabase database;
    FirebaseStorage storage;
    Uri selectedImageUri;

    // Image picker launcher
    /*ActivityResultLauncher<String> imagePickerLauncher = registerForActivityResult(
            new ActivityResultContracts.GetContent(),
            uri -> {
                if (uri != null) {
                    selectedImageUri = uri;
                    profileImage.setImageURI(uri);
                    uploadImageToFirebase(uri);
                }
            }
    );*/

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        emailText = view.findViewById(R.id.edit1);
        usernameText = view.findViewById(R.id.edit2);
        passwordText = view.findViewById(R.id.edit3);
        mobText = view.findViewById(R.id.edit4);
        saveBtn = view.findViewById(R.id.saveBtn);

        profileImage = view.findViewById(R.id.profileImage);
        plusBtn = view.findViewById(R.id.plusBtn);
        auth = FirebaseAuth.getInstance();
        database = FirebaseDatabase.getInstance();


        // Load user details
        loadUserData();

        // Select profile image
       // plusBtn.setOnClickListener(v -> imagePickerLauncher.launch("image/*"));

        // Save updated profile data
       // saveBtn.setOnClickListener(v -> saveProfileData());

        return view;
    }

    private void loadUserData() {
        database.getReference().child("Users").child(auth.getCurrentUser().getUid())
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        Users users = snapshot.getValue(Users.class);
                        if (users != null) {
                            emailText.setText(users.getEmailid());
                            usernameText.setText(users.getUsername());
                            mobText.setText(users.getMobno());


                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                    }
                });
    }




}
