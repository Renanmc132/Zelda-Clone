package br.com.renanmc132.entities;

import br.com.renanmc132.main.Game;
import br.com.renanmc132.world.Camera;
import br.com.renanmc132.world.World;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Player extends Entity{

    public boolean right,up,left,down;
    public int right_dir = 1, left_dir = 2, up_dir = 3, down_dir = 4;
    public int dir = right_dir;

    public double speed = 1.5;

    private int frames, maxFrames = 10, index = 0, maxIndex = 1;
    private boolean moved = false;
    private BufferedImage[] rightPlayer,leftPlayer,upPlayer,downPlayer;

    public Player(int x, int y, int width, int height, BufferedImage sprite) {
        super(x, y, width, height, sprite);

        rightPlayer = new BufferedImage[2];
        leftPlayer = new BufferedImage[2];
        upPlayer = new BufferedImage[2];
        downPlayer = new BufferedImage[2];

        rightPlayer[0] = Game.spritesheet.getSprite(32,0,16,16);
        rightPlayer[1] = Game.spritesheet.getSprite(48,0,16,16);

        leftPlayer[0] = Game.spritesheet.getSprite(32,16,16,16);
        leftPlayer[1] = Game.spritesheet.getSprite(48,16,16,16);

        downPlayer[0] = Game.spritesheet.getSprite(32,32,16,16);
        downPlayer[1] = Game.spritesheet.getSprite(48,32,16,16);

        upPlayer[0] = Game.spritesheet.getSprite(32,48,16,16);
        upPlayer[1] = Game.spritesheet.getSprite(48,48,16,16);

    }

    public void tick(){
        moved = false;
        if(right && World.isFree((int)(x+speed) ,this.getY())){
            moved = true;
            x += speed;
            dir = right_dir;
        }else if(left && World.isFree((int)(x-speed) ,this.getY())){
            moved = true;
            x -= speed;
            dir = left_dir;
        }

        if(up && World.isFree(this.getX() ,(int) (y-speed))){
            moved = true;
            y -= speed;
            dir = up_dir;
        }else if(down && World.isFree(this.getX() ,(int) (y+speed))){
            moved = true;
            y += speed;
            dir = down_dir;
        }

        if(moved){
            frames++;
            if(frames == maxFrames){
                frames = 0;
                index++;
                if(index > maxIndex)
                    index = 0;
            }
        }

        Camera.x = Camera.clamp(this.getX() - (Game.WIDTH/2), 0, World.WIDTH*16 - Game.WIDTH);
        Camera.y = Camera.clamp(this.getY() - (Game.HEIGHT/2), 0, World.HEIGHT*16 - Game.HEIGHT);


    }

    public boolean isColliding(){





        return false;
    }

    public void render(Graphics g){
        if(dir == right_dir) {
            g.drawImage(rightPlayer[index], this.getX() - Camera.x, this.getY() - Camera.y, null);
        }else if(dir == left_dir) {
            g.drawImage(leftPlayer[index], this.getX() - Camera.x, this.getY() - Camera.y, null);
        }else if(dir == up_dir) {
            g.drawImage(upPlayer[index], this.getX() - Camera.x, this.getY() - Camera.y, null);
        }else if(dir == down_dir) {
            g.drawImage(downPlayer[index], this.getX() - Camera.x, this.getY() - Camera.y, null);
        }
    }



}
