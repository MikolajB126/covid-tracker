package com.example.covidtrackerv2;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    private TextView tvCases, tvRecovered, tvCritical, tvActive;
    private TextView tvTodayCases, tvTotalDeaths, tvTodayDeaths, tvAffectedCountries;

    private RequestQueue queue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        String url = "https://disease.sh/v3/covid-19/all";

        tvCases = findViewById(R.id.tvCases);
        tvRecovered = findViewById(R.id.tvRecovered);
        tvCritical = findViewById(R.id.tvCritical);
        tvActive = findViewById(R.id.tvActive);
        tvTodayCases = findViewById(R.id.tvTodayCases);
        tvTotalDeaths = findViewById(R.id.tvTotalDeaths);
        tvTodayDeaths = findViewById(R.id.tvTodayDeaths);
        tvAffectedCountries = findViewById(R.id.tvAffectedCountries);

        queue = Volley.newRequestQueue(this);

        JsonObjectRequest req = new JsonObjectRequest(Request.Method.GET, url, null,
                response -> {
                    try {

                        tvCases.setText(String.format("%,d", response.getLong("cases")));
                        tvRecovered.setText(String.format("%,d", response.getLong("recovered")));
                        tvCritical.setText(String.format("%,d", response.getLong("critical")));
                        tvActive.setText(String.format("%,d", response.getLong("active")));
                        tvTodayCases.setText(String.format("%,d", response.getLong("todayCases")));
                        tvTotalDeaths.setText(String.format("%,d", response.getLong("deaths")));
                        tvTodayDeaths.setText(String.format("%,d", response.getLong("todayDeaths")));
                        tvAffectedCountries.setText(String.format("%,d", response.getLong("affectedCountries")));
                    }
                    catch (JSONException e) {
                        Log.e("COVID_API_PARSE_ERROR", "Błąd parsowania danych JSON", e);
                        Toast.makeText(MainActivity.this, "Błąd podczas przetwarzania danych", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    Log.e("COVID_API_NETWORK_ERROR", "Błąd sieciowy", error);
                    Toast.makeText(MainActivity.this, "Błąd sieci. Sprawdź połączenie z internetem.", Toast.LENGTH_SHORT).show();
                });

        queue.add(req);
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (queue != null) {
            queue.cancelAll(this);
        }
    }
}