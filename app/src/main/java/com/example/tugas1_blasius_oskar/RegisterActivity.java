package com.example.tugas1_blasius_oskar;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

public class RegisterActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText etName = findViewById(R.id.etName);
        EditText etEmail = findViewById(R.id.etEmail);
        EditText etPassword = findViewById(R.id.etPassword);
        CheckBox cbAgreement = findViewById(R.id.cbAgreement);
        Button btnSignIn = findViewById(R.id.btnSignIn);

        btnSignIn.setOnClickListener(v -> {
            String nama = etName.getText().toString();
            String email = etEmail.getText().toString();
            String password = etPassword.getText().toString();

            if (nama.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Isi semua data terlebih dahulu!", Toast.LENGTH_SHORT).show();
            } else if (!cbAgreement.isChecked()) {
                Toast.makeText(this, "Harap setujui syarat & ketentuan", Toast.LENGTH_SHORT).show();
            } else {
                // Langsung kirim data ke HomeActivity
                Intent intent = new Intent(RegisterActivity.this, HomeActivity.class);
                intent.putExtra("username", nama); // kirim nama ke HomeActivity
                startActivity(intent);
            }
        });
    }
}
