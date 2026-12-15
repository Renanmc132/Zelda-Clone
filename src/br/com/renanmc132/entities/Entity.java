package br.com.renanmc132.entities;

import br.com.renanmc132.main.Game;
import br.com.renanmc132.world.Camera;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Entity {

    public static BufferedImage CHIMICHANGAS = Game.spritesheet.getSprite(4*16,0,16,16);
    public static BufferedImage DEAGLE_XIX = Game.spritesheet.getSprite(5*16,0,16,16);
    public static BufferedImage AMMO = Game.spritesheet.getSprite(4*16,16,16,16);
    public static BufferedImage HUMAN_TORCH = Game.spritesheet.getSprite(5*16,16,16,16);

    private BufferedImage sprite;
    protected int width,height;
    protected double x,y;

    public Entity(int x, int y, int width, int height, BufferedImage sprite) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.sprite = sprite;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getX() {
        return (int)this.x;
    }

    public int getY() {
        return (int)this.y;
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
        g.drawImage(sprite,this.getX() - Camera.x,this.getY() - Camera.y,null);
    }





}
