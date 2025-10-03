package com.example.tsdmh_7s21_252_amm_p1p2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText txtin1, txtin2;
    Button btnsumar, btnrestar, btnmultiplicar, btndividir, btncuadrado, btnn, btnraiz;
    TextView resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        txtin1 = findViewById(R.id.txtin1);
        txtin2 = findViewById(R.id.txtin2);
        btnsumar = findViewById(R.id.btnsumar);
        btnrestar = findViewById(R.id.btnrestar);
        btnmultiplicar = findViewById(R.id.btnmultiplicar);
        btndividir = findViewById(R.id.btndividir);
        btncuadrado = findViewById(R.id.btncuadrado);
        btnn = findViewById(R.id.btnn);
        btnraiz = findViewById(R.id.btnraiz);
        resultado = findViewById(R.id.resultado);

    }
    public void onclicksumar(View v){
        int num1,num2;
        num1 = Integer.parseInt(txtin1.getText().toString());
        num2 = Integer.parseInt(txtin2.getText().toString());
        String cadena = "El resultado es: "+ String.valueOf(num1+num2);
        resultado.setText(cadena);
    }
    public void onclickrestar(View v){
        int num1,num2;
        num1 = Integer.parseInt(txtin1.getText().toString());
        num2 = Integer.parseInt(txtin2.getText().toString());
        String cadena = "El resultado es: "+ String.valueOf(num1-num2);
        resultado.setText(cadena);
    }
    public void onclickmultiplicar(View v){
        int num1,num2;
        num1 = Integer.parseInt(txtin1.getText().toString());
        num2 = Integer.parseInt(txtin2.getText().toString());
        String cadena = "El resultado es: "+ String.valueOf(num1*num2);
        resultado.setText(cadena);
    }
    public void onclickdividir(View v){
        double num1,num2;
        num1 = Double.parseDouble(txtin1.getText().toString());
        num2 = Double.parseDouble(txtin2.getText().toString());
        String cadena = "El resultado es: "+ String.valueOf(num1/num2);
        resultado.setText(cadena);
    }
    public void onclickcuadrado(View v){
        double num1;
        num1 = Double.parseDouble(txtin1.getText().toString());
        String cadena = "El resultado es: "+ String.valueOf(num1*num1);
        resultado.setText(cadena);
    }
    public void onclickn(View v){
        double num1,num2;
        num1 = Double.parseDouble(txtin1.getText().toString());
        num2 = Double.parseDouble(txtin2.getText().toString());
        String cadena = "El resultado es: "+ String.valueOf(Math.pow(num1,num2));
        resultado.setText(cadena);
    }
    public void onclickraiz(View v){
        double num2;
        num2 = Double.parseDouble(txtin2.getText().toString());
        String cadena = "El resultado es: "+ String.valueOf(Math.sqrt(num2));
        resultado.setText(cadena);
    }
}