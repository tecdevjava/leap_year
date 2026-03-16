package com.some_feeling.leapyear;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

        EditText ednumber;
        Button button;
        TextView tvdisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ednumber = findViewById(R.id.edyear);
        button = findViewById(R.id.button);
        tvdisplay = findViewById(R.id.tvdisplay);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {



                if (ednumber.length()>0){

                    String mystring = ednumber.getText().toString();
                    Integer myint = Integer.parseInt(mystring);

                    if ( myint % 400 == 0){

                        tvdisplay.setText("This is a Leap year");


                    } else if ( myint % 4 ==0 && myint % 100 !=0) {

                        tvdisplay.setText("This is a Leap Year");

                    } else {

                        tvdisplay.setText("This is a not Leap Year");
                    }

                } else {
                    ednumber.setError("Enter Year");
                }




            }
        });


    }
}