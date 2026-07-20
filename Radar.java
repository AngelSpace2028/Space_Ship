package ie.tudublin;

import processing.core.PApplet;
import processing.core.PVector;
import java.util.ArrayList;

// Inner class representing a moving object on the radar
class Ship {
    PVector pos;
    PVector vel;

    public Ship(float x, float y, float vx, float vy) {
        pos = new PVector(x, y);
        vel = new PVector(vx, vy);
    }

    public void update() {
        pos.add(vel);
        // wrap around screen
        if (pos.x < 0) pos.x = 800;
        if (pos.x > 800) pos.x = 0;
        if (pos.y < 0) pos.y = 800;
        if (pos.y > 800) pos.y = 0;
    }

    public void render(UI ui) {
        ui.fill(255, 0, 255);
        ui.ellipse(pos.x, pos.y, 20, 20);
        ui.fill(255, 255, 0);
        ui.ellipse(pos.x, pos.y, 12, 12);
    }
}

public class Radar {
    private float radius;
    private PVector pos;
    private float frequency;
    private UI ui;
    private float theta = 0;
    private ArrayList<Ship> ships;

    public Radar(UI ui, float frequency, float x, float y, float radius) {
        this.ui = ui;
        this.frequency = frequency;
        pos = new PVector(x, y);
        this.radius = radius;

        // Create a few ships with random velocities
        ships = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            float sx = ui.random(250, 540);
            float sy = ui.random(250, 540);
            float svx = ui.random(-2, 2);
            float svy = ui.random(-2, 2);
            ships.add(new Ship(sx, sy, svx, svy));
        }
    }

    public void render() {
        ui.noFill();
        ui.stroke(0, 200, 0);
        ui.ellipse(pos.x, pos.y, radius * 2, radius * 2);
        ui.ellipse(pos.x, pos.y, radius * 3, radius * 3);
        ui.ellipse(pos.x, pos.y, radius * 4, radius * 4);

        // Radar beam line
        float x2 = pos.x + (float) Math.sin(theta) * radius * 2;
        float y2 = pos.y - (float) Math.cos(theta) * radius * 2;
        ui.line(pos.x, pos.y, x2, y2);

        // Draw all ships
        for (Ship s : ships) {
            s.render(ui);
        }
    }

    public void update() {
        theta += PApplet.TWO_PI * (1.0f / 60.0f) * frequency;
        for (Ship s : ships) {
            s.update();
        }
    }

    // getters/setters (unchanged)
    public float getRadius() { return radius; }
    public void setRadius(float radius) { this.radius = radius; }
    public PVector getPos() { return pos; }
    public void setPos(PVector pos) { this.pos = pos; }
    public float getFrequency() { return frequency; }
    public void setFrequency(float frequency) { this.frequency = frequency; }
}
