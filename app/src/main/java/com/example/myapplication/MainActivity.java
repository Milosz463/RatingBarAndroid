package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ImageView imageView;
    TextView textViewOpis, textViewPobrania;
    Button buttonPobierz, buttonNastepne, buttonPoprzednie;
    RatingBar ratingBarPolub, ratingBarSrednia;

    int idZdjeica=0;
    int pobrania=0;

private ArrayList<Zdjecie>wszystkieZdjeica=new ArrayList<>();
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

        imageView = findViewById(R.id.imageView);
        textViewOpis = findViewById(R.id.textView);
        textViewPobrania = findViewById(R.id.textView2);
        buttonPobierz = findViewById(R.id.button);
        buttonPoprzednie = findViewById(R.id.button2);
        buttonNastepne = findViewById(R.id.button3);
        ratingBarPolub = findViewById(R.id.ratingBar);
        ratingBarSrednia = findViewById(R.id.ratingBar2);

        Dodaj();
        WyswietlObraz(idZdjeica);

        buttonNastepne.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        idZdjeica++;
                        if (idZdjeica == wszystkieZdjeica.size()) {
                            idZdjeica = 0;
                        }
                        WyswietlObraz(idZdjeica);
                    }
                }
        );
        buttonPoprzednie.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        idZdjeica--;
                        if (idZdjeica < 0) {
                            idZdjeica = wszystkieZdjeica.size() - 1;
                        }
                        WyswietlObraz(idZdjeica);
                    }
                }
        );
        buttonPobierz.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        wszystkieZdjeica.get(idZdjeica).dodajPobrania();
                        WyswietlObraz(idZdjeica);
                    }
                }
        );
        ratingBarPolub.setOnRatingBarChangeListener(
                new RatingBar.OnRatingBarChangeListener() {
                    @Override
                    public void onRatingChanged(RatingBar ratingBar, float v, boolean b) {

                        wszystkieZdjeica.get(idZdjeica).dodajPolubienie((int)v);
                        WyswietlObraz(idZdjeica);
                    }
                }
        );
    }

    private void Dodaj(){
        wszystkieZdjeica.add(new Zdjecie(R.drawable.zdj1,"mily pan"));
        wszystkieZdjeica.add(new Zdjecie(R.drawable.zdj2,"piekna wyspa"));
        wszystkieZdjeica.add(new Zdjecie(R.drawable.zdj3,"miasteczko w japoni"));
    }
    private void WyswietlObraz(int i){
        Zdjecie zdjecie=wszystkieZdjeica.get(i);
        imageView.setImageResource(zdjecie.getIdZdjecia());
        textViewOpis.setText(zdjecie.getOpisZdjeica());
        textViewPobrania.setText(String.valueOf(zdjecie.getPobrania()));
        ratingBarSrednia.setRating((float) zdjecie.sredniaPolubien());

    }
}