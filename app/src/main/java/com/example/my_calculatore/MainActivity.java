package com.example.my_calculatore;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.button.MaterialButton;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class MainActivity extends AppCompatActivity {

    TextView resultTv, solutionTv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        resultTv = findViewById(R.id.result_tv);
        solutionTv = findViewById(R.id.solution_tv);


        int[] buttonIds = {
                R.id.button_0, R.id.button_1, R.id.button_2, R.id.button_3,
                R.id.button_4, R.id.button_5, R.id.button_6, R.id.button_7,
                R.id.button_8, R.id.button_9,
                R.id.button_plus, R.id.button_minus, R.id.button_multiply,
                R.id.button_divide, R.id.button_dot,
                R.id.button_open_bracket, R.id.button_close_bracket,
                R.id.button_AC, R.id.button_c, R.id.button_equals
        };

        for (int id : buttonIds) {
            MaterialButton button = findViewById(id);
            button.setOnClickListener(this::onButtonClick);
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }

    public void onButtonClick(View view) {
        MaterialButton button = (MaterialButton) view;
        String text = button.getText().toString();
        String current = solutionTv.getText().toString();

        switch (text) {
            case "AC":
                solutionTv.setText("");
                resultTv.setText("0");
                return;
            case "C":
                if (!current.isEmpty()) {
                    current = current.substring(0, current.length() - 1);
                }
                break;
            case "=":
                calculateResult();
                return;
            default:
                current += text;
        }

        solutionTv.setText(current);
    }

    private void calculateResult() {
        try {
            Expression expression = new ExpressionBuilder(solutionTv.getText().toString()).build();
            double result = expression.evaluate();

            if (result == (long) result)
                resultTv.setText(String.valueOf((long) result));
            else
                resultTv.setText(String.valueOf(result));

        } catch (Exception e) {
            resultTv.setText("Error");
        }
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.seconde_menu, menu);
        return true;
    }


    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
      if(id==R.id.standar){
          solutionTv.setTextSize(20);
          resultTv.setTextSize(20);
          Toast.makeText(MainActivity.this, "Size Standar", Toast.LENGTH_SHORT).show();
            return true;
      }else if(id==R.id.medium) {
          solutionTv.setTextSize(32);
          resultTv.setTextSize(64);
          Toast.makeText(MainActivity.this, "Size Medium", Toast.LENGTH_SHORT).show();
          return true;
      }

        return super.onOptionsItemSelected(item);
    }
}
