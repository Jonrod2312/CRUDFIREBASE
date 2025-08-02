package com.example.personasapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class BuscarActivity extends AppCompatActivity {

    EditText txtBuscarId;
    Button btnBuscarId;
    TextView txtResultadoBuscar;

    DatabaseReference dbRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_buscar);

        txtBuscarId = findViewById(R.id.txtBuscarId);
        btnBuscarId = findViewById(R.id.btnBuscarId);
        txtResultadoBuscar = findViewById(R.id.txtResultadoBuscar);

        dbRef = FirebaseDatabase.getInstance().getReference();

        btnBuscarId.setOnClickListener(v -> {
            String id = txtBuscarId.getText().toString().trim();

            if (!id.isEmpty()) {
                dbRef.child("personas").child(id)
                        .addListenerForSingleValueEvent(new ValueEventListener() {
                            @Override
                            public void onDataChange(@NonNull DataSnapshot snapshot) {
                                if (snapshot.exists()) {
                                    Personas p = snapshot.getValue(Personas.class);
                                    if (p != null) {
                                        txtResultadoBuscar.setText(
                                                "ID: " + p.getId() + "\n" +
                                                        "Nombre: " + p.getNombres() + "\n" +
                                                        "Apellido: " + p.getApellidos() + "\n" +
                                                        "Correo: " + p.getCorreo() + "\n" +
                                                        "Nacimiento: " + p.getFechanac() + "\n" +
                                                        "Foto: " + p.getFoto()
                                        );
                                    } else {
                                        txtResultadoBuscar.setText("Error al convertir datos.");
                                    }
                                } else {
                                    txtResultadoBuscar.setText("Persona no encontrada.");
                                }
                            }

                            @Override
                            public void onCancelled(@NonNull DatabaseError error) {
                                txtResultadoBuscar.setText("Error: " + error.getMessage());
                            }
                        });
            } else {
                txtResultadoBuscar.setText("Ingrese un ID válido.");
            }
        });
    }
}
