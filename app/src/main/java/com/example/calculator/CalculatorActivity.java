package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toolbar;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.calculator.helpers.LongMath;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;
import java.util.TreeSet;

public class CalculatorActivity extends AppCompatActivity {

    private Deque<Boolean> wiladi;
    private StringBuilder NotFormattedString;
    private char ThinSpace;

    Button btnZero, btnOne, btnTwo, btnThree, btnFour;
    Button btnFive, btnSix, btnSeven, btnEight, btnNine;
    Button btnAdd, btnSub, btnMulti, btnDiv, btnEquals;
    Button btnComma, btnPercent, btnBrackets, btnClear, btnErase;

    TextView txt, txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);

        wiladi = new ArrayDeque<>();
        wiladi.push(false);

        ThinSpace = '\u2009';
        NotFormattedString = new StringBuilder();

        String s;
        int k;
        s = LongMath.Addition("1", "2");
        android.util.Log.d("test", "The answer is: " + NotFormattedString);
        s = LongMath.Substraction("2", "100");
        android.util.Log.d("test", "The answer is: " + NotFormattedString);
        k = indexCorrection("32"+'\u2009'+"445"+'\u2009'+"129", 4);
        android.util.Log.d("test", "The answer is: " + k);
        k = indexCorrection("32"+'\u2009'+"445"+'\u2009'+"129", 4);
        android.util.Log.d("test", "The answer is: " + k);


        btnZero  = findViewById(R.id.btnZero);
        btnOne   = findViewById(R.id.btnOne);
        btnTwo   = findViewById(R.id.btnTwo);
        btnThree = findViewById(R.id.btnThree);
        btnFour  = findViewById(R.id.btnFour);
        btnFive  = findViewById(R.id.btnFive);
        btnSix   = findViewById(R.id.btnSix);
        btnSeven = findViewById(R.id.btnSeven);
        btnEight = findViewById(R.id.btnEight);
        btnNine  = findViewById(R.id.btnNine);

        btnAdd    = findViewById(R.id.btnAdd);
        btnSub    = findViewById(R.id.btnSub);
        btnMulti  = findViewById(R.id.btnMulti);
        btnDiv    = findViewById(R.id.btnDiv);
        btnEquals = findViewById(R.id.btnEquals);

        btnComma    = findViewById(R.id.btnComma);
        btnPercent  = findViewById(R.id.btnPercent);
        btnBrackets = findViewById(R.id.btnBrackets);
        btnClear    = findViewById(R.id.btnClear);
        btnErase    = findViewById(R.id.btnErase);

        txt = findViewById(R.id.txt);
        txtResult = findViewById(R.id.txtResult);

        btnZero.setOnClickListener(this::writeNumbers);
        btnOne.setOnClickListener(this::writeNumbers);
        btnTwo.setOnClickListener(this::writeNumbers);
        btnThree.setOnClickListener(this::writeNumbers);
        btnFour.setOnClickListener(this::writeNumbers);
        btnFive.setOnClickListener(this::writeNumbers);
        btnSix.setOnClickListener(this::writeNumbers);
        btnSeven.setOnClickListener(this::writeNumbers);
        btnEight.setOnClickListener(this::writeNumbers);
        btnNine.setOnClickListener(this::writeNumbers);

        btnAdd.setOnClickListener(this::writeOperators);
        btnSub.setOnClickListener(this::writeOperators);
        btnMulti .setOnClickListener(this::writeOperators);
        btnDiv.setOnClickListener(this::writeOperators);
        btnPercent.setOnClickListener(this::writeOperators);
        //btnBrackets.setOnClickListener(this::writeOperators);

        //btnComma.setOnClickListener(this::writeOther);
        btnClear.setOnClickListener(this::writeOther);
        btnErase.setOnClickListener(this::writeOther);

        btnEquals.setOnClickListener(v -> {

        });
    }
/*
    private void write(View v)
    {
        int last_idx = NotFormattedString.length() - 1;
        char last_char = '`';
        if (last_idx >= 0)
            last_char = NotFormattedString.charAt(last_idx);

        if (v.getId() == R.id.btnClear)
        {
            NotFormattedString.setLength(0);
        }
        else if (v.getId() == R.id.btnErase)
        {
            if (last_idx >= 0) {
                if (last_char == ',') {
                    wiladi.pop();
                    wiladi.push(false);
                }
                NotFormattedString.deleteCharAt(NotFormattedString.length() - 1);
            }
        }
        else if (v.getId() == R.id.btnComma)
        {
            if (wiladi.peek())
                return;
            wiladi.pop();
            wiladi.push(true);
        }
        else if (moqmedebebi.contains(v.getId()))
        {
            if (NotFormattedString.length() == 0 && v.getId() != R.id.btnSub)
                return;

            if (Character.isDigit(last_char))
                wiladi.push(false);
            else if (last_char == '(' && v.getId() != R.id.btnSub)
                return;
            else if (last_idx == 0 && last_char == '-')
                return;
            else if (last_char != '%' && last_char != ')')
                NotFormattedString.deleteCharAt(last_idx);
        }
        else if (!wiladi.peek())
        {
            int cnt = 0;
            for (int i = NotFormattedString.length() - 1; i >= Math.max(0, NotFormattedString.length() - 3); i--)
            {
                char tmp = NotFormattedString.charAt(i);
                if (Character.isDigit(tmp))
                    cnt++;
            }

            if (cnt == 3)
                NotFormattedString.append(' ');
        }

        Button btnCurrent = (Button) v;
        String btnCurrentText = btnCurrent.getText().toString();
    }
*/

    private void writeNumbers(View v)
    {
        int SelectionStart = txt.getSelectionStart();
        int SelectionEnd = txt.getSelectionEnd();


        Button btnCur = (Button) v;
        String number = btnCur.getText().toString();

        NotFormattedString.append(number);
        txt.setText(FormatStringBuilder(NotFormattedString));
    }
    private  void writeOperators(View v)
    {
        int last_idx = NotFormattedString.length() - 1;
        char last_char = '`';
        if (last_idx >= 0)
            last_char = NotFormattedString.charAt(last_idx);

        if (last_idx == -1 && v.getId() != R.id.btnSub)
            return;

        if (Character.isDigit(last_char))
            wiladi.push(false);
        else if (last_char == '(' && v.getId() != R.id.btnSub)
            return;
        else if (last_idx == 0 && last_char == '-')
            return;
        else if (last_idx != -1 && last_char != '%' && last_char != ')')
            NotFormattedString.deleteCharAt(last_idx);

        Button btnCur = (Button) v;
        String operand = btnCur.getText().toString();

        NotFormattedString.append(operand);
        txt.setText(FormatStringBuilder(NotFormattedString));
    }
    private void writeOther(View v)
    {
        if (v.getId() == R.id.btnClear)
            NotFormattedString.setLength(0);
        else if (v.getId() == R.id.btnErase)
            NotFormattedString.deleteCharAt(NotFormattedString.length() - 1);

        txt.setText(FormatStringBuilder(NotFormattedString));
    }
 // 32 445 129 321 493
 // 0123456789
 // 01 234 567
    private int indexCorrection(String str, int idx)
    {
        int realIdx = 0;
        for (int i = 0; i < idx; i++)
            if (str.charAt(i) != ThinSpace)
                realIdx++;

        return realIdx;
    }
    // 0123456
    private String FormatStringBuilder(StringBuilder original)
    {
        StringBuilder sb = new StringBuilder(original.toString());
        int cnt = 0;
        for (int i = sb.length() - 1; i > 0; i--)
        {
            cnt++;
            if (!Character.isDigit(sb.charAt(i)))
            {
                cnt = 0;
                continue;
            }
            if (cnt % 3 == 0)
                sb.insert(i, ThinSpace);
        }

        return sb.toString();
    }

}