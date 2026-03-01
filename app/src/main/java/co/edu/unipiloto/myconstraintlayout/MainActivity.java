package co.edu.unipiloto.myconstraintlayout;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText textoPlaca, textoCantidad, textoPrecio;
    TextView textoTotal, textoResultado;
    Spinner tipoCombustible;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textoPlaca = findViewById(R.id.textoPlaca);
        textoCantidad = findViewById(R.id.textoCantidad);
        textoPrecio = findViewById(R.id.textoPrecio);
        textoTotal = findViewById(R.id.textoTotal);
        textoResultado = findViewById(R.id.textoResultado);
        tipoCombustible = findViewById(R.id.tipoCombustible);
    }

    public void registrarCompra(View view){
        String placa = textoPlaca.getText().toString().trim();
        String cantidad = textoCantidad.getText().toString().trim();
        String precio = textoPrecio.getText().toString().trim();
        if (placa.isEmpty()) {
            textoPlaca.setError("Ingrese la placa");
            return;
        }

        if (cantidad.isEmpty()) {
            textoCantidad.setError("Ingrese la cantidad");
            return;
        }

        if (precio.isEmpty()) {
            textoPrecio.setError("Ingrese el precio");
            return;
        }

        double resultado = Double.parseDouble(cantidad) * Double.parseDouble(precio);
        textoTotal.setText(String.valueOf("Total: "+resultado+"$"));
        textoResultado.setText("Compra registrada correctamente");
        textoPlaca.setText("");
        textoCantidad.setText("");
        textoPrecio.setText("");
    }

}