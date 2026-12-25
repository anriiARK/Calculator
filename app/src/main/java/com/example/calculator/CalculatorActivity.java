package com.example.calculator;

import android.content.ContentValues;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.calculator.helpers.EquationModel;
import com.example.calculator.helpers.HistoryListViewAdapter;
import com.example.calculator.helpers.LongMath;
import com.example.calculator.helpers.SQLiteConnection;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

// გასასწორებლების სია - მთავარი
// 1. არასწორი გამოსახულების დროს ურევს
// 2. სანამ ერთი რიცხვია აკრეფილი პირდაპირ პასუხს არუნდა აჩვენებდეს.
// 3. 0-ით თუ იწყება რიცხვებში ხანდახან პასუხში წინ ნულებს უწერს.

public class CalculatorActivity extends AppCompatActivity {

    private Deque<Boolean> wiladi;
    private StringBuilder NotFormattedString;
    private char ThinSpace;
    private boolean calculated = false;
    private int cnt = 0;

    Button btnZero, btnOne, btnTwo, btnThree, btnFour;
    Button btnFive, btnSix, btnSeven, btnEight, btnNine;
    Button btnAdd, btnSub, btnMulti, btnDiv, btnEquals;
    Button btnComma, btnPercent, btnBrackets, btnClear, btnErase;

    TextView txt, txtResult;
    ListView historyList;

    SQLiteConnection dbConnection;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_calculator);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.calculator), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        wiladi = new ArrayDeque<>();
        wiladi.push(false);

        ThinSpace = '\u2009';
        NotFormattedString = new StringBuilder();

        String s;
        int k;
        s = LongMath.Addition("1", "-2");
        android.util.Log.d("test", "The answer is: " + s);
        s = LongMath.Multiply("3", "4");
        android.util.Log.d("test", "The answer is: " + s);
/*        k = indexCorrection("32"+'\u2009'+"445"+'\u2009'+"129", 4);
        android.util.Log.d("test", "The answer is: " + k);
        k = indexCorrection("32"+'\u2009'+"445"+'\u2009'+"129", 4);
        android.util.Log.d("test", "The answer is: " + k);*/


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

        historyList = findViewById(R.id.historyList);
        dbConnection = new SQLiteConnection(this);
        List<EquationModel> equationList = dbConnection.getAllEquationsList();
        HistoryListViewAdapter adapter = new HistoryListViewAdapter(this, equationList);
        historyList.setAdapter(adapter);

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
            if (NotFormattedString.length() == 0)
                return;

            long id = dbConnection.insert(txt.getText().toString(), txtResult.getText().toString());
            equationList.add(new EquationModel((int) id, txt.getText().toString(), txtResult.getText().toString()));
            adapter.notifyDataSetChanged();

            txt.setText(FormatString(LongMath.CalculateLongEquation(NotFormattedString.toString())));
            txtResult.setText("");

            calculated = true;
            android.util.Log.d("equation", NotFormattedString.toString());
        });
    }

    private void writeNumbers(View v)
    {
        if (calculated) {
            NotFormattedString.setLength(0);
            calculated = false;
        }

        int SelectionStart = txt.getSelectionStart();
        int SelectionEnd = txt.getSelectionEnd();


        Button btnCur = (Button) v;
        String number = btnCur.getText().toString();

        NotFormattedString.append(number);
        txt.setText(FormatString(NotFormattedString.toString()));
        txtResult.setText(FormatString(LongMath.CalculateLongEquation(NotFormattedString.toString())));
        android.util.Log.d("equation", NotFormattedString.toString());
    }

    private  void writeOperators(View v)
    {
        if (calculated) {
            NotFormattedString = new StringBuilder(txt.getText().toString());
        }
        calculated = false;
        int last_idx = NotFormattedString.length() - 1;
        char last_char = '`';
        if (last_idx >= 0) {
            last_char = NotFormattedString.charAt(last_idx);
        }

        if (last_idx == -1 && v.getId() != R.id.btnSub) {
            return;
        }

        if (Character.isDigit(last_char)) {
            wiladi.push(false);
        }
        else if (last_char == '(' && v.getId() != R.id.btnSub) {
            return;
        }
        else if (last_idx == 0 && last_char == '-') {
            return;
        }
        else if (last_idx != -1 && last_char != '%' && last_char != ')') {
            NotFormattedString.deleteCharAt(last_idx);
        }

        Button btnCur = (Button) v;
        String operand = btnCur.getText().toString();

        NotFormattedString.append(operand);
        txt.setText(FormatString(NotFormattedString.toString()));
        android.util.Log.d("equation", NotFormattedString.toString());
    }

    private void writeOther(View v)
    {
        calculated = false;

        if (NotFormattedString.length() == 0) {
            return;
        }

        if (v.getId() == R.id.btnClear) {
            NotFormattedString.setLength(0);
        }
        else if (v.getId() == R.id.btnErase) {
            NotFormattedString.deleteCharAt(NotFormattedString.length() - 1);
        }

        txt.setText(FormatString(NotFormattedString.toString()));
        txtResult.setText(FormatString(LongMath.CalculateLongEquation(NotFormattedString.toString())));
        android.util.Log.d("equation", NotFormattedString.toString());
    }

    private int indexCorrection(String str, int idx)
    {
        int realIdx = 0;
        for (int i = 0; i < idx; i++)
            if (str.charAt(i) != ThinSpace)
                realIdx++;

        return realIdx;
    }

    private String FormatString(String original)
    {
        StringBuilder sb = new StringBuilder(original);
        int cnt = 0;
        for (int i = sb.length() - 1; i > 0; i--)
        {
            cnt++;
            if (!Character.isDigit(sb.charAt(i)))
            {
                cnt = 0;
                continue;
            }
            if (cnt % 3 == 0 && Character.isDigit(sb.charAt(i - 1)))
                sb.insert(i, ThinSpace);
        }

        return sb.toString();
    }
}