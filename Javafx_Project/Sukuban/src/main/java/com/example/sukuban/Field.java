package com.example.sukuban;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

abstract class Field {

    Boolean collision;
    Image image;

    public Boolean getCollision() {
        return collision;
    }

    public void draw(GraphicsContext gc, int x, int y) {
        gc.drawImage(image, x*64, y*64, 64, 64);
    }
}
