package br.com.renanmc132.entities;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Entity {

    private BufferedImage sprite;
    private int x,y,width,height;

    public Entity(int x, int y, int width, int height, BufferedImage sprite) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.sprite = sprite;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public void tick(){

    }

    public void render(Graphics g){
        g.drawImage(sprite,this.getX(),this.getY(),null);
    }





}
