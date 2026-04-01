package com.example.listview;

import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<Pilkarz> arrayListPilkarze;
    ArrayAdapter<Pilkarz> arrayAdapter;
    private ListView listViewPilkarze;
    private EditText editTextImie;
    private EditText editTextNazwisko;
    private Spinner spinnerPozycja;
    private EditText editTextNumerZawodnika;
    private EditText editTextIleMinNaBoisku;
    private CheckBox checkBoxCzyGraWReprezentacji;
    private Button buttonDodaj;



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

        listViewPilkarze = findViewById(R.id.listViewPilkarze);
        editTextImie = findViewById(R.id.editTextTextImie);
        editTextNazwisko = findViewById(R.id.editTextTextNazwisko);
        spinnerPozycja = findViewById(R.id.spinner);
        editTextNumerZawodnika = findViewById(R.id.editTextTextNumerPilkarz);
        editTextIleMinNaBoisku =findViewById(R.id.editTextTextIleMin);
        checkBoxCzyGraWReprezentacji = findViewById(R.id.checkboxCzyGra);
        buttonDodaj = findViewById(R.id.button);

        arrayListPilkarze = new ArrayList<>();
        arrayListPilkarze.add(new Pilkarz("Robert","Lewandowski","napastnik",9,90,true));
        arrayListPilkarze.add(new Pilkarz("Piotr","Zieliński","pomocnik",10,90,true));
        arrayListPilkarze.add(new Pilkarz("Wojciech","Szczesny","bramkarz",1,0,false));

        arrayAdapter = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1,arrayListPilkarze);
        listViewPilkarze.setAdapter(arrayAdapter);


        buttonDodaj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String imie = editTextImie.getText().toString();
                String nazwisko = editTextNazwisko.getText().toString();
                String pozycja = spinnerPozycja.getSelectedItem().toString();
                int nrZawodnika =Integer.parseInt(editTextNumerZawodnika.getText().toString());
                int ileMin = Integer.parseInt(editTextIleMinNaBoisku.getText().toString());
                boolean czyGra = checkBoxCzyGraWReprezentacji.isChecked();
                arrayListPilkarze.add(new Pilkarz(imie,nazwisko,pozycja,nrZawodnika,ileMin,czyGra));
                arrayAdapter.notifyDataSetChanged();
            }
        });

        listViewPilkarze.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                TextView textView = (TextView) view;
                if (textView.getPaintFlags() ==Paint.STRIKE_THRU_TEXT_FLAG){
                    textView.setPaintFlags(Paint.CURSOR_AFTER);
                }
                else {
                    textView.setPaintFlags(Paint.STRIKE_THRU_TEXT_FLAG);
                }

                arrayAdapter.notifyDataSetChanged();
            }
        });

    }
}