package com.example.tic_toegame;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.concurrent.atomic.AtomicInteger;

public class Flash_Screen extends AppCompatActivity {
    private TextView textview ;
    private ConstraintLayout cl;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_flash_screen);


        textview = findViewById(R.id.num);
        cl = findViewById(R.id.main);

        Handler handler = new Handler();
        AtomicInteger n = new AtomicInteger(3);

        textview.setText(Integer.toString(n.get()));
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if(n.getAndDecrement()>1){
                    textview.setText(Integer.toString(n.get()));
                    handler.postDelayed(this,390);
                }
                else{
                    Intent intent  = new Intent(Flash_Screen.this,MainActivity.class);
//                    textview.animate().translationXBy(100f);
////                    cl.animate().translationXBy(100f);
//                    textview.setVisibility(TextView.GONE);
//                    cl.setVisibility(View.GONE);
                    startActivity(intent);
                }
            }
        },700);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}