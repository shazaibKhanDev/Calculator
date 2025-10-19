package com.example.simplecalculator;  // ✅ Correct this

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;  // ✅ Keep this


import com.example.simplecalculator.R;

public class MainActivity extends AppCompatActivity {

    // UI
    private TextView tvResult;
    private ImageButton btnBackspace, btnIntentTheView;
    private Button btnAC, btnModulus, btnDivide, btnMultiply, btnMinus, btnAdd;
    private Button btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9;
    private Button btnDot, btnEquals, btnOff;

    // Logic
    private double firstNumber = 0.0;
    private double secondNumber = 0.0;
    private String operator = "";
    private boolean isNewOp = true; // true when next number entry should replace the display

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // make sure this matches your layout file name

        // Link UI elements
        tvResult = findViewById(R.id.tvResult);

        // top ImageButton (if you have one)
        btnIntentTheView = findViewById(R.id.IntentTheView);

        // keypad controls
        btnBackspace = findViewById(R.id.btnbackspace);
        btnAC = findViewById(R.id.btnAC);
        btnModulus = findViewById(R.id.btnmodulus);
        btnDivide = findViewById(R.id.btndivide);
        btnMultiply = findViewById(R.id.btnMultiply);
        btnMinus = findViewById(R.id.btnMinus);
        btnAdd = findViewById(R.id.btnAdd);
        btnOff = findViewById(R.id.btnOff);

        btn0 = findViewById(R.id.btn0);
        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);
        btn5 = findViewById(R.id.btn5);
        btn6 = findViewById(R.id.btn6);
        btn7 = findViewById(R.id.btn7);
        btn8 = findViewById(R.id.btn8);
        btn9 = findViewById(R.id.btn9);

        btnDot = findViewById(R.id.btnDot);
        btnEquals = findViewById(R.id.btnEqual); // <-- make sure XML id is btnEquals

        // Number buttons - shared listener
        View.OnClickListener numberListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button b = (Button) v;
                String digit = b.getText().toString();
                onNumberPressed(digit);
            }
        };

        btn0.setOnClickListener(numberListener);
        btn1.setOnClickListener(numberListener);
        btn2.setOnClickListener(numberListener);
        btn3.setOnClickListener(numberListener);
        btn4.setOnClickListener(numberListener);
        btn5.setOnClickListener(numberListener);
        btn6.setOnClickListener(numberListener);
        btn7.setOnClickListener(numberListener);
        btn8.setOnClickListener(numberListener);
        btn9.setOnClickListener(numberListener);

        // Dot
        btnDot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onDotPressed();
            }
        });

        // Operators
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { onOperatorPressed("+"); }
        });
        btnMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { onOperatorPressed("-"); }
        });
        btnMultiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { onOperatorPressed("*"); }
        });
        btnDivide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { onOperatorPressed("/"); }
        });
        btnModulus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { onOperatorPressed("%"); }
        });

        // Equals
        btnEquals.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { onEqualsPressed(); }
        });

        // AC - clear everything
        btnAC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { onClearPressed(); }
        });

        // Backspace
        btnBackspace.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { onBackspacePressed(); }
        });

        // OFF - close app
        btnOff.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { finish(); } // closes the activity
        });

        // (Optional) top image button - you can assign any action
        btnIntentTheView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Example: clear screen when tapped (you can change)
                onClearPressed();
            }
        });

        // initialize display
        tvResult.setText("0");
    }

    // ---------- Helper methods for actions ----------

    private void onNumberPressed(String digit) {
        String current = tvResult.getText().toString();

        // If starting new number after operator or display is "0", replace text
        if (isNewOp || "0".equals(current)) {
            tvResult.setText(digit);
            isNewOp = false;
        } else {
            tvResult.setText(current + digit);
        }
    }

    private void onDotPressed() {
        String current = tvResult.getText().toString();
        // prevent multiple dots
        if (isNewOp) {
            // start new number with "0."
            tvResult.setText("0.");
            isNewOp = false;
            return;
        }
        if (!current.contains(".")) {
            tvResult.setText(current + ".");
        }
    }

    private void onOperatorPressed(String op) {
        try {
            firstNumber = Double.parseDouble(tvResult.getText().toString());
        } catch (NumberFormatException e) {
            firstNumber = 0;
        }
        operator = op;
        isNewOp = true; // next number typed should replace display
    }

    private void onEqualsPressed() {
        try {
            secondNumber = Double.parseDouble(tvResult.getText().toString());
        } catch (NumberFormatException e) {
            secondNumber = 0;
        }

        double result = 0.0;
        boolean error = false;

        switch (operator) {
            case "+":
                result = firstNumber + secondNumber;
                break;
            case "-":
                result = firstNumber - secondNumber;
                break;
            case "*":
                result = firstNumber * secondNumber;
                break;
            case "/":
                if (secondNumber == 0) {
                    error = true;
                } else {
                    result = firstNumber / secondNumber;
                }
                break;
            case "%":
                // modulus for doubles — behaves like Java remainder
                if (secondNumber == 0) {
                    error = true;
                } else {
                    result = firstNumber % secondNumber;
                }
                break;
            default:
                // no operator selected; just keep current number
                result = secondNumber;
                break;
        }

        if (error) {
            tvResult.setText("Error");
        } else {
            tvResult.setText(formatResult(result));
            // Prepare for next operation: make the result the firstNumber
            firstNumber = result;
            isNewOp = true;
        }
        operator = ""; // reset operator
    }

    private void onClearPressed() {
        tvResult.setText("0");
        firstNumber = 0.0;
        secondNumber = 0.0;
        operator = "";
        isNewOp = true;
    }

    private void onBackspacePressed() {
        String current = tvResult.getText().toString();
        if (current.length() <= 1) {
            tvResult.setText("0");
            isNewOp = true;
        } else {
            // remove last character
            tvResult.setText(current.substring(0, current.length() - 1));
        }
    }

    // Format result to remove trailing .0 for whole numbers
    private String formatResult(double value) {
        if (value == (long) value) {
            return String.format("%d", (long) value);
        } else {
            // limit decimal places if needed (here up to 8)
            return String.format("%s", trimTrailingZeros(value));
        }
    }

    // Helper to format double trimming unnecessary zeros
    private String trimTrailingZeros(double d) {
        String s = String.format("%.8f", d); // 8 decimal places
        // remove trailing zeros and optional dot
        if (s.indexOf('.') > 0) {
            s = s.replaceAll("0+$", ""); // remove trailing zeros
            s = s.replaceAll("\\.$", ""); // if dot at end remove it
        }
        return s;
    }
}
