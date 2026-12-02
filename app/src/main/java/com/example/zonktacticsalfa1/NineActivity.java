package com.example.zonktacticsalfa1;

import android.os.Bundle;
import android.view.View;

public class NineActivity extends MasterActivity {
    private CanvasView canvasView;
    private MovingShapeView movingShapeView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nine);

        canvasView = findViewById(R.id.canvasView);
        movingShapeView = findViewById(R.id.movingShapeView);

        canvasView.post(() -> {
            float startX = canvasView.getX() + canvasView.getWidth() - movingShapeView.getWidth();
            float startY = canvasView.getY();
            movingShapeView.setX(startX);
            movingShapeView.setY(startY);
        });
    }

    public void moveObj(View view) {
        movingShapeView.animate().cancel();
        movingShapeView.bringToFront();
        float startX = canvasView.getX() + canvasView.getWidth() - movingShapeView.getWidth();
        float startY = canvasView.getY();
        float endX = canvasView.getX();
        float endY = canvasView.getY() + canvasView.getHeight() - movingShapeView.getHeight();
        movingShapeView.setX(startX);
        movingShapeView.setY(startY);
        movingShapeView.animate()
                .x(endX)
                .y(endY)
                .setDuration(1500)
                .start();
    }
}
