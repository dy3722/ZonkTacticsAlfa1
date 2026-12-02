package com.example.zonktacticsalfa1;

import com.google.ai.client.generativeai.GenerativeModel;
import com.google.ai.client.generativeai.java.GenerativeModelFutures;
import com.google.ai.client.generativeai.type.Content;
import com.google.ai.client.generativeai.type.GenerateContentResponse;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;

import java.util.concurrent.Executors;

public class GeminiManager {
    private static GeminiManager instance;
    private final GenerativeModelFutures geminiFutures;

    private GeminiManager() {
        GenerativeModel model = new GenerativeModel("gemini-3.5-flash-lite", BuildConfig.GEMINI_API_KEY);
        geminiFutures = GenerativeModelFutures.from(model);
    }

    public static GeminiManager getInstance() {
        if (instance == null) {
            instance = new GeminiManager();
        }
        return instance;
    }

    public void sendTextPrompt(String prompt, GeminiCallBack callBack) {
        Content content = new Content.Builder().addText(prompt).build();
        ListenableFuture<GenerateContentResponse> response = geminiFutures.generateContent(content);
        Futures.addCallback(response, new FutureCallback<GenerateContentResponse>() {
            @Override
            public void onSuccess(GenerateContentResponse result) {
                String text = result.getText();
                callBack.onSuccess(text);
            }

            @Override
            public void onFailure(Throwable t) {
                callBack.onFailure(t);
            }
        }, Executors.newSingleThreadExecutor());
    }
}