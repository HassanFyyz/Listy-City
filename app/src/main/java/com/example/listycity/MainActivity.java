package com.example.listycity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    ListView cityList;  // 2 usages
    ArrayAdapter<String> cityAdapter;  // 2 usages
    ArrayList<String> dataList;

    Button addButton, deleteButton;
    EditText cityInput;

    int selected_index=-1; // No city is selected at first

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityList = findViewById(R.id.city_list);
        addButton=findViewById(R.id.addButton);
        deleteButton=findViewById(R.id.deleteButton);
        cityInput=findViewById(R.id.cityInput);

        String [] cities = {"Edmonton", "Vancouver", "Moscow", "Sydney", "Berlin", "Vienna", "Tokyo", "Beijing", "Osaka", "New Delhi"
            ,"Karachi","Lahore","Islamabad","Gujranwala","Multan","Quetta","Peshawar","Sialkot"};
        dataList = new ArrayList<>();
        dataList.addAll(Arrays.asList(cities));

        cityAdapter = new ArrayAdapter<>(this, R.layout.content, dataList);
        cityList.setAdapter(cityAdapter);
        // For selecting city
        cityList.setOnItemClickListener((parent, view, position, id) -> {
            selected_index = position;
            Toast.makeText(this,
                    "Selected: " + dataList.get(position),
                    Toast.LENGTH_SHORT).show();
        });

        // for adding city
        addButton.setOnClickListener(v -> {
            String cityName = cityInput.getText().toString().trim();

            if (cityName.isEmpty()) {
                Toast.makeText(this,
                        "Enter a city name first!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            dataList.add(cityName);
            cityAdapter.notifyDataSetChanged();
            cityInput.setText("");
        });

        // for deleting city

        deleteButton.setOnClickListener(v -> {

            if (selected_index == -1) {
                Toast.makeText(this,
                        "Select a city to delete!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            dataList.remove(selected_index);
            cityAdapter.notifyDataSetChanged();
            selected_index = -1;
        });

    }

}