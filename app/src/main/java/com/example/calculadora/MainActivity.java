package com.example.calculadora;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText campoNumero;

    Button botonBorrar, botonBorrarEntrada, botonLimpiar, botonSigno;
    Button boton7, boton8, boton9, botonSumar;
    Button boton4, boton5, boton6, botonRestar;
    Button boton1, boton2, boton3, botonMultiplicar;
    Button boton0, botonDecimal, botonIgual, botonDividir;
    Button botonModulo;

    double numero1 = 0;
    double numero2 = 0;
    double resultado = 0;

    String operador = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        campoNumero = findViewById(R.id.campoNumero);

        botonBorrar        = findViewById(R.id.botonBorrar);
        botonBorrarEntrada = findViewById(R.id.botonBorrarEntrada);
        botonLimpiar       = findViewById(R.id.botonLimpiar);
        botonSigno         = findViewById(R.id.botonSigno);
        botonSumar         = findViewById(R.id.botonSumar);
        botonRestar        = findViewById(R.id.botonRestar);
        botonMultiplicar   = findViewById(R.id.botonMultiplicar);
        botonDividir       = findViewById(R.id.botonDividir);
        botonIgual         = findViewById(R.id.botonIgual);
        botonDecimal       = findViewById(R.id.botonDecimal);
        botonModulo        = findViewById(R.id.botonModulo);

        boton7 = findViewById(R.id.boton7);
        boton8 = findViewById(R.id.boton8);
        boton9 = findViewById(R.id.boton9);
        boton4 = findViewById(R.id.boton4);
        boton5 = findViewById(R.id.boton5);
        boton6 = findViewById(R.id.boton6);
        boton1 = findViewById(R.id.boton1);
        boton2 = findViewById(R.id.boton2);
        boton3 = findViewById(R.id.boton3);
        boton0 = findViewById(R.id.boton0);

        View.OnClickListener listenerNumeros = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button boton = (Button) v;
                campoNumero.append(boton.getText().toString());
            }
        };

        botonBorrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String textoActual = campoNumero.getText().toString();
                if (!textoActual.isEmpty()) {
                    String textoNuevo = textoActual.substring(0, textoActual.length() - 1);
                    campoNumero.setText(textoNuevo);
                }
            }
        });

        botonSigno.setOnClickListener(v -> {
            String valor = campoNumero.getText().toString();
            if (!valor.isEmpty()) {
                try {
                    double numero = Double.parseDouble(valor) * -1;
                    campoNumero.setText(String.valueOf(numero));
                } catch (NumberFormatException e) {
                    Toast.makeText(this, "Número inválido", Toast.LENGTH_SHORT).show();
                    campoNumero.setText("");
                }
            }
        });

        botonDecimal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String texto = campoNumero.getText().toString();
                if (!texto.contains(".")) {
                    if (texto.length() == 0) {
                        texto = "0.";
                    } else {
                        texto = texto + ".";
                    }
                    campoNumero.setText(texto);
                    campoNumero.setSelection(texto.length());
                }
            }
        });

        boton0.setOnClickListener(listenerNumeros);
        boton1.setOnClickListener(listenerNumeros);
        boton2.setOnClickListener(listenerNumeros);
        boton3.setOnClickListener(listenerNumeros);
        boton4.setOnClickListener(listenerNumeros);
        boton5.setOnClickListener(listenerNumeros);
        boton6.setOnClickListener(listenerNumeros);
        boton7.setOnClickListener(listenerNumeros);
        boton8.setOnClickListener(listenerNumeros);
        boton9.setOnClickListener(listenerNumeros);

        botonBorrarEntrada.setOnClickListener(v -> campoNumero.setText(""));

        botonLimpiar.setOnClickListener(v -> {
            campoNumero.setText("");
            numero1   = 0;
            numero2   = 0;
            resultado = 0;
            operador  = "";
        });

        botonSumar.setOnClickListener(v       -> setOperator("+"));
        botonRestar.setOnClickListener(v      -> setOperator("-"));
        botonMultiplicar.setOnClickListener(v -> setOperator("*"));
        botonDividir.setOnClickListener(v     -> setOperator("/"));
        botonModulo.setOnClickListener(v      -> setOperator("%"));

        botonIgual.setOnClickListener(v -> {
            String segundoNumero = campoNumero.getText().toString();

            // Control: campo vacío al presionar =
            if (segundoNumero.isEmpty()) {
                Toast.makeText(this, "Ingrese el segundo número", Toast.LENGTH_SHORT).show();
                return;
            }

            // Control: no se eligió operador
            if (operador.isEmpty()) {
                Toast.makeText(this, "Seleccione una operación", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                numero2 = Double.parseDouble(segundoNumero);

                switch (operador) {
                    case "+":
                        resultado = numero1 + numero2;
                        break;
                    case "-":
                        resultado = numero1 - numero2;
                        break;
                    case "*":
                        resultado = numero1 * numero2;
                        break;
                    case "/":
                        // Control: división por cero
                        if (numero2 == 0) {
                            Toast.makeText(this, "Error: no se puede dividir por cero", Toast.LENGTH_SHORT).show();
                            return;
                        }
                        resultado = numero1 / numero2;
                        break;
                    case "%":
                        // Control: módulo por cero
                        if (numero2 == 0) {
                            Toast.makeText(this, "Error: no se puede calcular módulo por cero", Toast.LENGTH_SHORT).show();
                            return;
                        }
                        resultado = numero1 % numero2;
                        break;
                }

                // Mostrar entero si no tiene decimales
                if (resultado == (long) resultado) {
                    campoNumero.setText(String.valueOf((long) resultado));
                } else {
                    campoNumero.setText(String.valueOf(resultado));
                }

            } catch (NumberFormatException e) {
                Toast.makeText(this, "Error de tipeo: verifique los números ingresados", Toast.LENGTH_SHORT).show();
                campoNumero.setText("");
            }
        });
    }

    private void setOperator(String op) {
        String valor = campoNumero.getText().toString();

        // Control: intentar elegir operador sin ingresar primer número
        if (valor.isEmpty()) {
            Toast.makeText(this, "Ingrese el primer número", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            numero1  = Double.parseDouble(valor);
            operador = op;
            campoNumero.setText("");
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Error de tipeo: número inválido", Toast.LENGTH_SHORT).show();
            campoNumero.setText("");
        }
    }
}