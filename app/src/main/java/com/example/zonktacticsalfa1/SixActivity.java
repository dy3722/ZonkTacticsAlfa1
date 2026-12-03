package com.example.zonktacticsalfa1;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class SixActivity extends MasterActivity {
    private TextView tvGeminiAnswer;
    private EditText etPrompt;
    private final String TV_STR = "תשובת הבינה: \n";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_six);

        tvGeminiAnswer = findViewById(R.id.tvGeminiAnswer);
        etPrompt = findViewById(R.id.etPrompt);
    }

    public void sendToGemini(View view) {
        String prompt = etPrompt.getText().toString();
        if (prompt.isEmpty()){
            Toast.makeText(this, "קודם הקלד טקסט!", Toast.LENGTH_SHORT).show();
            return;
        }
        final ProgressDialog pd = ProgressDialog.show(this, "הודעתך הועברה", "מדבר עם הבינה...", true);

        prompt = "Here is a prompt from a user: '" + prompt + "' Answer him as briefly as possible, without formatting the response using asterisks, dollar signs, etc. (do not attempt to emphasize the text). Return only the answer to the user!";

        GeminiManager geminiManager = GeminiManager.getInstance();

        geminiManager.sendTextPrompt(prompt, new GeminiCallBack() {
            @Override
            public void onSuccess(String result) {
                pd.dismiss();
                tvGeminiAnswer.setText(TV_STR + result);
            }

            @Override
            public void onFailure(Throwable error) {
                pd.dismiss();
                Log.e ("SixActivity", "textPrompt/Error: " + error.getMessage());
                tvGeminiAnswer.setText("Failed prompting Gemini");
            }
        });
    }
}
