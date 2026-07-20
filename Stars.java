package ie.tudublin;

import processing.core.PApplet;
import java.util.ArrayList;

public class Stars {
    private PApplet ui;
    private ArrayList<PVector> starPositions;

    public Stars(PApplet ui) {
        this.ui = ui;
        starPositions = new ArrayList<>();
        // Generate a fixed set of stars
        for (int i = 0; i < 100; i++) {
            float x = ui.random(0, ui.width);
            float y = ui.random(0, ui.height);
            starPositions.add(new PVector(x, y));
        }
    }

    public void drawStars() {
        // Draw background star field
        ui.fill(255, 3);
        ui.rect(0, 0, ui.width, ui.height);

        // Draw each star with a constant position
        for (PVector p : starPositions) {
            ui.fill(255, 255, 255);
            ui.ellipse(p.x, p.y, 2, 2);
        }

        // Draw the border rectangles (they were part of the original)
        ui.fill(255, 248, 128);
        ui.rect(0, 0, 200, 800);
        ui.rect(700, 800, 200, -800);
        ui.rect(0, 100, 800, -800);
        ui.rect(0, 700, 800, 100);

        ui.noStroke();
    }
}
