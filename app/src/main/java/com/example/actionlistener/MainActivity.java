package com.example.actionlistener;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        EditText entrName = findViewById(R.id.entrName);
        TextView hiBack = findViewById(R.id.hiBack);
        Button  btnHello = findViewById(R.id.btnHello);
        Button btnClear = findViewById(R.id.btnClear);

        btnHello.setOnClickListener(v-> {
            String name = entrName.getText().toString().trim();
            if(name.isEmpty()){
                Toast.makeText(this, "Enter Your Name", Toast.LENGTH_SHORT).show();
            }else{
                hiBack.setText("Hello " + name + "!");
            }
            return;
        });

        btnClear.setOnClickListener(v-> {
            String name = entrName.getText().toString().trim();
            if(name.isEmpty()){
                Toast.makeText(this, "Field is already cleared", Toast.LENGTH_SHORT).show();
            }else{
                entrName.setText("");
                hiBack.setText("");
            }
        });
    }
}