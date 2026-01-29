package com.firstapp.tictactoe;

import android.os.Bundle;
import android.os.Handler;
import android.view.Menu;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainPage extends AppCompatActivity {

    Button btn1,btn2,btn3,btn4,btn5,btn6,btn7,btn8,btn9;
    int flag = 0;
    int count = 0;
    String b1,b2,b3,b4,b5,b6,b7,b8,b9;
    TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_page);

        init();
    }

    private void init(){
        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);
        btn5 = findViewById(R.id.btn5);
        btn6 = findViewById(R.id.btn6);
        btn7 = findViewById(R.id.btn7);
        btn8 = findViewById(R.id.btn8);
        btn9 = findViewById(R.id.btn9);
        txtResult = findViewById(R.id.txtResult);
    }

    public void check(View v){
        Button btnCurrent = (Button) v;
        if(btnCurrent.getText().toString().equals("")){
        count++;

        if(flag == 0){
            btnCurrent.setText("X");
            flag = 1;
        } else{
            btnCurrent.setText("O");
            flag = 0;
        }

        if(count > 4){
            b1 = btn1.getText().toString();
            b2 = btn2.getText().toString();
            b3 = btn3.getText().toString();
            b4 = btn4.getText().toString();
            b5 = btn5.getText().toString();
            b6 = btn6.getText().toString();
            b7 = btn7.getText().toString();
            b8 = btn8.getText().toString();
            b9 = btn9.getText().toString();

            //conditions
            
            if (b1.equals(b2) && b2.equals(b3) && !b1.equals("")) {
                //1
                txtResult.setText(b1+ " WINS");
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        newGame();
                    }
                },1000);
            } else if (b4.equals(b5) && b5.equals(b6) && !b4.equals("")) {
                //2
                txtResult.setText(b4+ " WINS");
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        newGame();
                    }
                },1000);
            } else if (b7.equals(b8) && b8.equals(b9) && !b8.equals("")) {
                //3
                txtResult.setText(b7+ " WINS");
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        newGame();
                    }
                },1000);
            } else if (b1.equals(b4) && b4.equals(b7) && !b1.equals("")) {
                //4
                txtResult.setText(b1+ " WINS");
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        newGame();
                    }
                },1000);
            } else if (b2.equals(b5) && b5.equals(b8) && !b2.equals("")) {
                //5
                txtResult.setText(b2+ " WINS");
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        newGame();
                    }
                },1000);
            } else if (b3.equals(b6) && b6.equals(b9) && !b3.equals("")) {
                //6
                txtResult.setText(b3+ " WINS");
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        newGame();
                    }
                },1000);
            } else if (b1.equals(b5) && b5.equals(b9) && !b1.equals("")) {
                //7
                txtResult.setText(b1+ " WINS");
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        newGame();
                    }
                },1000);
            } else if (b3.equals(b5) && b5.equals(b7) && !b3.equals("")) {
                //8
                txtResult.setText(b3+ " WINS");
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        newGame();
                    }
                },1000);
            } else if (count == 9) {
                txtResult.setText("Match Draw");
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        newGame();
                    }
                },1000);
            }
        }
    }
}

    public void newGame(){
        btn1.setText("");
        btn2.setText("");
        btn3.setText("");
        btn4.setText("");
        btn5.setText("");
        btn6.setText("");
        btn7.setText("");
        btn8.setText("");
        btn9.setText("");
        count = 0;
        txtResult.setText("");
    }
}