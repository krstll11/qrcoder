package com.example.myapplication111;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Button;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_house);

        ImageView resultImage = findViewById(R.id.result_image);
        TextView resultTitle = findViewById(R.id.result_title);
        Button backButton = findViewById(R.id.back_button);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String title = extras.getString("TITLE", "Неизвестный объект");
            int imageResId = extras.getInt("IMAGE_RES_ID", R.drawable.placeholder);;


            resultTitle.setText(title);
            resultImage.setImageResource(imageResId);
        }
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}