package com.example.tic_toegame;

import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {

        private boolean gameActive = true;
        private int activePlayer = 0;
        private int[] gameStatus = {2, 2, 2, 2, 2, 2, 2, 2, 2};
        private int winPostion[][] = {{0, 1, 2}, {3, 4, 5}, {6, 7, 8}, {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
                                 {0, 4, 8}, {2, 4, 6}};

        public void playerTap (View view){
            ImageView img = (ImageView) view;
            int tappedImage = Integer.parseInt(img.getTag().toString());

                if(!gameActive){
                    gameReset(view);
                }

            if (gameStatus[tappedImage] == 2) {
                TextView textView = findViewById(R.id.textView);
                TextView textView3 = findViewById(R.id.textView3);
                gameStatus[tappedImage] = activePlayer;
                img.setTranslationY(-1000f);
                if (activePlayer == 0) {
                    img.setImageResource(R.drawable.cross);
                    activePlayer = 1;
//                    TextView textView3 = findViewById(R.id.textView3);
                    textView3.setText("O's turn - Tap to Play");
                }
                else {
//                    textView.setText("X's turn - Tap to Play");
                    img.setImageResource(R.drawable.o);
                    activePlayer = 0;
               }
                img.animate().translationYBy(1000f).setDuration(300);



                String Winner = "x";
                 for (int[] winPosition : winPostion) {
                    if (gameStatus[winPosition[0]] == gameStatus[winPosition[1]] && gameStatus[winPosition[1]] == gameStatus[winPosition[2]] && gameStatus[winPosition[0]] != 2) {

                        if (gameStatus[winPosition[0]] == 0) {
                        Winner = "X's is Won";
                            gameActive = false;
//                            TextView textView3 = findViewById(R.id.textView3);
                            textView3.setText(Winner);
                        } else {
                            Winner = "0's is Won";
                            gameActive = false;
//                            TextView textView3 = findViewById(R.id.textView3);
                            textView3.setText(Winner);
                        }
                    }
                }
            }
            else{
                    gameReset(view);
                TextView textView3 = findViewById(R.id.textView3);
                textView3.setText("X's Turn");

            }
        }

        public void  gameReset(View view){
            gameActive = true;
            activePlayer = 0;
            for(int i = 0; i<gameStatus.length; i++){
                gameStatus[i] = 2;
            }
            ImageView imageView0  = findViewById(R.id.imageView0);
            imageView0.setImageResource(0);
            ImageView imageView1  = findViewById(R.id.imageView1);
            imageView1.setImageResource(0);
            ImageView imageView2  = findViewById(R.id.imageView2);
            imageView2.setImageResource(0);
            ImageView imageView3  = findViewById(R.id.imageView3);
            imageView3.setImageResource(0);
            ImageView imageView4  = findViewById(R.id.imageView4);
            imageView4.setImageResource(0);
            ImageView imageView5  = findViewById(R.id.imageView5);
            imageView5.setImageResource(0);
            ImageView imageView6  = findViewById(R.id.imageView6);
            imageView6.setImageResource(0);
            ImageView imageView7  = findViewById(R.id.imageView7);
            imageView7.setImageResource(0);
            ImageView imageView8  = findViewById(R.id.imageView8);
            imageView8.setImageResource(0);
        }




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
    }
}