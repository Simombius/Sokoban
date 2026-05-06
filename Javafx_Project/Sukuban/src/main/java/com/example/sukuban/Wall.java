package com.example.sukuban;

import javafx.scene.image.Image;

public class Wall extends Field {

    public Wall() {
        this.collision = true;
        // this.image = new Image("file:Sukuban/resources/wall.png");
        // Maven kopiert die Resources in den Klassenpfad https://www.programmersought.com/article/17416049252/
        // Ich würde aber langfristig über eine Klasse nachdenken, die die Ressourcen lädt, du musst ein Bild nur einmal
        // laden, und kannst es dann wieder verwenden ;)
        this.image = new Image(getClass().getResourceAsStream("/wall.png"));
    }

    public Image getImage() {
        return image;
    }

}
