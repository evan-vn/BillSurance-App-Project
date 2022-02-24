package com.evanthai.insuranceappversion1.entry;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;

import android.content.Intent;
import android.content.pm.PackageManager;
;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import com.evanthai.insuranceappversion1.R;

import java.io.FileDescriptor;
import java.io.IOException;

public class SignUpActivity extends AppCompatActivity {
    ImageView userImage;
    Button btnSignUp;
    EditText txtUserName, txtEmail, txtDateOfBirth, txtFourDigits, txtPassword, txtConfirmPassword;
    Uri image_uri;
    private static final int RESULT_LOAD_IMAGE = 123;
    //View progress bar here

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);


        btnSignUp = findViewById(R.id.btnSignup);
        userImage = findViewById(R.id.imageAvatar);
        txtUserName = findViewById(R.id.txtUserName);
        txtEmail = findViewById(R.id.txtEmail);
        txtDateOfBirth = findViewById(R.id.txtDateOfBirth);
        txtFourDigits = findViewById(R.id.txtLastFourDigits);
        txtPassword = findViewById(R.id.txtPassword);
        txtConfirmPassword = findViewById(R.id.txtConfirmPass);

        //Button Sign up Clicked
        //Check all information filled and correct with their information in the database table
        //Get image from gallery and push it to table too
        btnSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SignUpActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });

        //Pick Image From Gallery-short pressed
        userImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pickImageFromGallery();
            }
        });

    }

    //Method get Image From Gallery
    private void pickImageFromGallery(){
        if(ActivityCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED){
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(intent, RESULT_LOAD_IMAGE);
        }else{
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 102);
        }

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);


        //set image user with gallery
        if(requestCode == RESULT_LOAD_IMAGE && resultCode == RESULT_OK && data != null){
            image_uri = data.getData();
            Bitmap bitmap = uriToBitmap(image_uri);
            userImage.setRotation(270);
            userImage.setImageBitmap(bitmap);

        }


    }

    //Convert uri to bitmap
    private Bitmap uriToBitmap(Uri selectedFileUri) {
        try {
            ParcelFileDescriptor parcelFileDescriptor =
                    getContentResolver().openFileDescriptor(selectedFileUri, "r");
            FileDescriptor fileDescriptor = parcelFileDescriptor.getFileDescriptor();
            Bitmap image_bitmap = BitmapFactory.decodeFileDescriptor(fileDescriptor);

            parcelFileDescriptor.close();
          return image_bitmap;

        } catch (IOException e) {
            e.printStackTrace();
        }
        return  null;
    }

}