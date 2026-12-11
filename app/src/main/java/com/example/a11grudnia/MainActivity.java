package com.example.a11grudnia;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    protected static ArrayList<Integer> imageVievsArray;
    private Button buttonDalej, buttonWstecz;
    private int ktoreZdjecie;
    private ImageView imageView;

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
        EditText editText = findViewById(R.id.editTextNumber);
        Switch switch1 = findViewById(R.id.switch1);
        SeekBar seekBar = findViewById(R.id.seekBar);
        TextView textView = findViewById(R.id.textView);
        imageView = findViewById(R.id.imageView);
        buttonDalej = findViewById(R.id.button);
        buttonWstecz = findViewById(R.id.button2);
        listaKotkow();
        pokazKotki(ktoreZdjecie);
        buttonDalej.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        String zaznaczenie;
                        if (switch1.isChecked()){
                            zaznaczenie = "Zaznaczony";
                        }
                        else{
                            zaznaczenie = "Niezaznaczony";
                        }
                        int pozycje = seekBar.getProgress();
                        ktoreZdjecie++;
                        if (ktoreZdjecie >= imageVievsArray.size()){
                            ktoreZdjecie = 0;
                        }
                        pokazKotki(ktoreZdjecie);
                    }
                }
        );

        switch1.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {
                        if (b){
                            textView.setText("Zaznaczony");
                        }
                        else {
                            textView.setText("Niezaznaczony");
                        }
                    }
                }
        );

        buttonWstecz.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        ktoreZdjecie--;
                        if (ktoreZdjecie < 0){
                            ktoreZdjecie = imageVievsArray.size() - 1;
                        }
                        pokazKotki(ktoreZdjecie);
                    }
                }
        );
        seekBar.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                        textView.setText(i+"");
                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {

                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {

                    }
                }
        );
    }
    private void listaKotkow(){
        imageVievsArray = new ArrayList<Integer>();
        imageVievsArray.add(R.drawable.kot1);
        imageVievsArray.add(R.drawable.kot2);
        imageVievsArray.add(R.drawable.kot3);
        imageVievsArray.add(R.drawable.kot4);
    }
    private void pokazKotki (int ktoreZdjecie){
        imageView.setImageResource(imageVievsArray.get(ktoreZdjecie));
    }
}