package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
// Eliminamos Toast ya que no se usará directamente para el mensaje de éxito.
// Si necesitas Toasts para otras cosas, puedes mantenerlo.
// import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button btnRegistrarSaludo;
    TextView tvConfirmacion; // <--- Cambiado de tvMensajeExito a tvConfirmacion
    EditText editTextSaludo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // IDs en activity_main.xml:
        // Button: @+id/btnRegistrarSaludo
        // TextView para el mensaje de éxito: @+id/tvConfirmacion
        // EditText para ingresar el saludo: @+id/editTextSaludo
        // TextView para el título "Hola Mundo": @+id/tvTitulo

        btnRegistrarSaludo = findViewById(R.id.btnRegistrarSaludo);
        tvConfirmacion = findViewById(R.id.tvConfirmacion); // <--- Cambiado de R.id.tvMensajeExito a R.id.tvConfirmacion
        editTextSaludo = findViewById(R.id.editTextSaludo);

        // Limpiar el mensaje de confirmación al inicio (opcional)
        if (tvConfirmacion != null) { // Buena práctica: verificar si el TextView existe
            tvConfirmacion.setText("");
        }

        btnRegistrarSaludo.setOnClickListener(v -> {
            // String saludoIngresado = editTextSaludo.getText().toString(); // Opcional: si necesitas usar el saludo
            if (tvConfirmacion != null) { // Buena práctica: verificar si el TextView existe
                tvConfirmacion.setText(R.string.saludo_registrado_exito);
            }
            // Si quieres limpiar el EditText después de registrar:
            // editTextSaludo.setText("");
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
