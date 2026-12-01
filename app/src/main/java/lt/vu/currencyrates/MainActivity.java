package lt.vu.currencyrates;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView listCurrencies;
    private Button btnLoad;
    private EditText editFilter;

    private ArrayList<Currency> currencies;
    private ArrayAdapter<Currency> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listCurrencies = findViewById(R.id.listCurrencies);
        btnLoad = findViewById(R.id.btnLoad);
        editFilter = findViewById(R.id.editFilter);

        btnLoad.setOnClickListener(v -> loadCurrencies());

        editFilter.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (adapter != null) {
                    adapter.getFilter().filter(s);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    private void loadCurrencies() {

        new Thread(() -> {

            try {

                DataLoader loader = new DataLoader();
                currencies = loader.loadCurrencies();

                runOnUiThread(() -> {

                    adapter = new ArrayAdapter<>(
                            MainActivity.this,
                            android.R.layout.simple_list_item_1,
                            currencies
                    );

                    listCurrencies.setAdapter(adapter);

                });

            } catch (Exception e) {

                runOnUiThread(() ->
                        Toast.makeText(
                                MainActivity.this,
                                "Failed to load currencies",
                                Toast.LENGTH_LONG
                        ).show());

                e.printStackTrace();
            }

        }).start();
    }
}