package com.example.sukuban;

import javafx.scene.image.Image;

import java.nio.file.Paths;


public class Wall extends Field {

    public Wall(){
        this.collision = true;
        this.image = new Image("file:Sukuban/resources/wall.png");
    }

    public Image getImage() {
        return image;
    }

}
