package com.example.classs;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // We only need two spinner variables: one for the main category, one for the sub-category
    Spinner spMain, spSub;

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

        // 1. Initialize Views
        spMain = findViewById(R.id.spinner);   // The Brand Selector
        spSub = findViewById(R.id.spinner2);   // The Model Selector (Dependent)

        // 2. Create Adapters
        // Main Adapter (The list of Brands)
        ArrayAdapter<CharSequence> mainAdapter = ArrayAdapter.createFromResource(
                this,
                R.array.Mobile,
                android.R.layout.simple_spinner_item
        );
        mainAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spMain.setAdapter(mainAdapter);

        // Sub Adapters (The lists of models for each brand)
        // Adapter for Apple
        ArrayAdapter<CharSequence> appleAdapter = ArrayAdapter.createFromResource(
                this,
                R.array.apple,
                android.R.layout.simple_spinner_item
        );
        appleAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Adapter for Samsung
        ArrayAdapter<CharSequence> samAdapter = ArrayAdapter.createFromResource(
                this,
                R.array.sam,
                android.R.layout.simple_spinner_item
        );
        samAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Adapter for General/Other
        ArrayAdapter<CharSequence> genAdapter = ArrayAdapter.createFromResource(
                this,
                R.array.gen,
                android.R.layout.simple_spinner_item
        );
        genAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);


        // 3. Set the Listener on the Main Spinner
        spMain.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                String selectedBrand = parent.getSelectedItem().toString();
                Toast.makeText(MainActivity.this, "Selected: " + selectedBrand, Toast.LENGTH_SHORT).show();

                // Logic to change the second spinner based on the first spinner's selection
                if (position == 0) {
                    // If first item (e.g., Apple) is selected
                    spSub.setAdapter(appleAdapter);
                }
                else if (position == 1) {
                    // If second item (e.g., Samsung) is selected
                    // Note: Your original code had 'position == 2', I changed to 1 for standard flow.
                    // Change back to 2 if your array requires it.
                    spSub.setAdapter(samAdapter);
                }
                else {
                    // For all other options
                    spSub.setAdapter(genAdapter);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Do nothing
            }
        });
    }
}