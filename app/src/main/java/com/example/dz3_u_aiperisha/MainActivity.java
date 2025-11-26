package com.example.dz3_u_aiperisha;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rv_bag;

    private final ArrayList<String> bagList=new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        rv_bag=findViewById(R.id.rv_bag);
        loadData();
        BagAdapter bagAdapter=new BagAdapter(bagList);
        rv_bag.setAdapter(bagAdapter);

    }

    private void loadData() {
        bagList.add("Louis Vuitton");
        bagList.add("Hermes");
        bagList.add("Dior");
        bagList.add("Fendi");
        bagList.add("Michel Kors");
        bagList.add("Chanel");
        bagList.add("Gucci");
        bagList.add("Guess");
        bagList.add("Prada");
        bagList.add("Bottega Veneta");
        bagList.add("Furla");
        bagList.add("Tommy Hilfiger");
        bagList.add("Marc Jacobs");
        bagList.add("Sara Battaglia");
        bagList.add("Valextra");
    }
}