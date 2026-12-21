package br.com.renanmc132.entities;

import br.com.renanmc132.main.Game;
import br.com.renanmc132.world.Camera;
import br.com.renanmc132.world.World;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Enemy extends Entity{


    private double speed = 1;

    private int maskX = 3, maskY = 1, maskW = 10, maskH = 14;

    private int frames, maxFrames = 10, index = 0, maxIndex = 1;
    private BufferedImage[] rightEnemy,leftEnemy,upEnemy,downEnemy;

    public Enemy(int x, int y, int width, int height, BufferedImage sprite) {
        super(x, y, width, height, null);

        rightEnemy = new BufferedImage[2];
        leftEnemy = new BufferedImage[2];
        upEnemy = new BufferedImage[2];
        downEnemy = new BufferedImage[2];

        rightEnemy[0] = Game.spritesheet.getSprite(96,0,16,16);
        rightEnemy[1] = Game.spritesheet.getSprite(96+16,0,16,16);

        leftEnemy[0] = Game.spritesheet.getSprite(96,16,16,16);
        leftEnemy[1] = Game.spritesheet.getSprite(96+16,16,16,16);

        downEnemy[0] = Game.spritesheet.getSprite(96,32,16,16);
        downEnemy[1] = Game.spritesheet.getSprite(96+16,32,16,16);

        upEnemy[0] = Game.spritesheet.getSprite(96,48,16,16);
        upEnemy[1] = Game.spritesheet.getSprite(96+16,48,16,16);
    }


    public void tick(){
        if((int)x < Game.player.getX() && World.isFree((int)(x+speed),this.getY())
                && !isColliding((int)(x+speed),this.getY())){
            x+=speed;
        }else if((int)x > Game.player.getX() && World.isFree((int)(x-speed),this.getY())
                && !isColliding((int)(x-speed),this.getY())){
            x-=speed;
        }

        if((int)y < Game.player.getY() && World.isFree(this.getX(),(int)(y+speed))
                && !isColliding(this.getX(),(int)(y+speed))){
            y+=speed;
        }else if((int)y > Game.player.getY() && World.isFree(this.getX(),(int)(y-speed))
                && !isColliding(this.getX(),(int)(y-speed))){
            y-=speed;
        }

        frames++;
        if(frames == maxFrames){
            frames = 0;
            index++;
            if(index > maxIndex)
                index = 0;
        }

    }

    public void render(Graphics g){

        if((int)x < Game.player.getX()) {
            g.drawImage(rightEnemy[index], this.getX() - Camera.x, this.getY() - Camera.y, null);
        }else if((int)x > Game.player.getX()) {
            g.drawImage(leftEnemy[index], this.getX() - Camera.x, this.getY() - Camera.y, null);
        }else if((int)y > Game.player.getY()) {
            g.drawImage(upEnemy[index], this.getX() - Camera.x, this.getY() - Camera.y, null);
        }else if((int)y < Game.player.getY()) {
            g.drawImage(downEnemy[index], this.getX() - Camera.x, this.getY() - Camera.y, null);
        }
        //g.setColor(new Color(0,0,0,0.5f));
        //g.fillRect(this.getX() - Camera.x + maskX,this.getY() - Camera.y + maskY,maskW,maskH);
    }

    public boolean isColliding(int xNext, int yNext){
        Rectangle enemyCurrent = new Rectangle(xNext + maskX,yNext + maskY,maskW,maskH);

        for (int i = 0; i < Game.enemies.size(); i++) {
            Enemy e = Game.enemies.get(i);
            if(e == this)
                continue;

            Rectangle targetEnemy = new Rectangle(e.getX() + maskX,e.getY() + maskY,maskW,maskH);
            if(enemyCurrent.intersects(targetEnemy)){
                return true;
            }

        }

        return false;
    }





}
