package br.com.renanmc132.entities;

import br.com.renanmc132.main.Game;
import br.com.renanmc132.world.Camera;
import br.com.renanmc132.world.World;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Enemy extends Entity{


    private double speed = 1;

    private int maskX = 3, maskY = 1, maskW = 10, maskH = 14;

    public Enemy(int x, int y, int width, int height, BufferedImage sprite) {
        super(x, y, width, height, sprite);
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


    }

    public void render(Graphics g){
        super.render(g);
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
