package com.example.personasapp;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class MainActivity extends AppCompatActivity {
    EditText txtNombres, txtApellidos, txtCorreo, txtFechaNac, txtFoto;
    TextView txtResultado;
    Button btnGuardar, btnMostrarTodos, btnBuscar;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtNombres = findViewById(R.id.txtNombres);
        txtApellidos = findViewById(R.id.txtApellidos);
        txtCorreo = findViewById(R.id.txtCorreo);
        txtFechaNac = findViewById(R.id.txtFechaNac);
        txtFoto = findViewById(R.id.txtFoto);
        txtResultado = findViewById(R.id.txtResultado);

        btnGuardar = findViewById(R.id.btnGuardar);
        btnMostrarTodos = findViewById(R.id.btnMostrarTodos);
        btnBuscar = findViewById(R.id.btnBuscar);

        dbRef = FirebaseDatabase.getInstance().getReference();

        btnGuardar.setOnClickListener(v -> guardarPersona());
        btnMostrarTodos.setOnClickListener(v -> mostrarPersonas());
        btnBuscar.setOnClickListener(v -> {
            Intent intent = new Intent(this, BuscarActivity.class);
            startActivity(intent);
        });
    }

    private void guardarPersona() {
        dbRef.child("contador").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override public void onDataChange(@NonNull DataSnapshot snapshot) {
                long id = snapshot.exists() ? snapshot.getValue(Long.class) : 1;
                String idStr = String.valueOf(id);

                Personas p = new Personas(
                        idStr,
                        txtNombres.getText().toString(),
                        txtApellidos.getText().toString(),
                        txtCorreo.getText().toString(),
                        txtFechaNac.getText().toString(),
                        txtFoto.getText().toString()
                );

                dbRef.child("personas").child(idStr).setValue(p);
                dbRef.child("contador").setValue(id + 1);
                Toast.makeText(MainActivity.this, "Persona guardada con ID: " + idStr, Toast.LENGTH_SHORT).show();
            }

            @Override public void onCancelled(@NonNull DatabaseError error) {}
        });
    }

    private void mostrarPersonas() {
        dbRef.child("personas").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override public void onDataChange(@NonNull DataSnapshot snapshot) {
                StringBuilder sb = new StringBuilder();
                for (DataSnapshot dato : snapshot.getChildren()) {
                    Personas p = dato.getValue(Personas.class);
                    sb.append("ID: ").append(p.getId())
                            .append("\nNombre: ").append(p.getNombres())
                            .append("\nApellido: ").append(p.getApellidos())
                            .append("\nCorreo: ").append(p.getCorreo())
                            .append("\nNacimiento: ").append(p.getFechanac())
                            .append("\nFoto: ").append(p.getFoto())
                            .append("\n----------------------\n");
                }
                txtResultado.setText(sb.toString());
            }

            @Override public void onCancelled(@NonNull DatabaseError error) {}
        });
    }


    DatabaseReference dbRef = FirebaseDatabase.getInstance().getReference();

    private void guardarPersonaIncremental(Personas p) {
        dbRef.child("contador").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                long ultimoId = 0;
                if(snapshot.exists()) {
                    ultimoId = snapshot.getValue(Long.class);
                }
                long nuevoId = ultimoId + 1;
                String nuevoIdStr = String.valueOf(nuevoId);

                p.setId(nuevoIdStr);

                dbRef.child("personas").child(nuevoIdStr).setValue(p)
                        .addOnSuccessListener(aVoid -> {
                            // Actualiza contador solo si guardó la persona correctamente
                            dbRef.child("contador").setValue(nuevoId);
                            Toast.makeText(MainActivity.this, "Persona guardada con ID " + nuevoIdStr, Toast.LENGTH_SHORT).show();
                        })
                        .addOnFailureListener(e -> {
                            Toast.makeText(MainActivity.this, "Error al guardar: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        });
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(MainActivity.this, "Error al leer contador: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

}


