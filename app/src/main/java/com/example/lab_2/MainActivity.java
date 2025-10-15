package com.example.lab_2;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edUserInput;
    Spinner spCountingOptions;
    Button btnCount;
    TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edUserInput = findViewById(R.id.edUserInput);
        spCountingOptions = findViewById(R.id.spCountingOptions);
        btnCount = findViewById(R.id.btnCount);
        txtResult = findViewById(R.id.txtResult);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.user_selections,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCountingOptions.setAdapter(adapter);
        btnCount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String inputText = edUserInput.getText().toString().trim();

                if (inputText.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter some text!", Toast.LENGTH_SHORT).show();
                    return;
                }

                String selectedOption = spCountingOptions.getSelectedItem().toString();
                int result = 0;

                switch (selectedOption) {
                    case "Chars":
                        result = CharsCounter.countChars(inputText);
                        break;
                    case "Words":
                        result = WordsCounter.countWords(inputText);
                        break;
                    case "Sentences":
                        result = SentencesCounter.countSentences(inputText);
                        break;
                    case "Numbers":
                        result = NumbersCounter.countNumbers(inputText);
                        break;
                }

                txtResult.setText("Count: " + result);
            }
        });
    }
}
