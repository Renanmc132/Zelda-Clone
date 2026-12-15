package br.com.renanmc132.world;

import br.com.renanmc132.entities.*;
import br.com.renanmc132.main.Game;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class World {

    private Tile[] tiles;
    public static int WIDTH,HEIGHT;

    public World(String path){
        try {
            BufferedImage map = ImageIO.read(getClass().getResource(path));
            //Esse array vai te todos os pixels do mapa
            int[] pixels = new int[map.getWidth() * map.getHeight()];
            WIDTH = map.getWidth();
            HEIGHT = map.getHeight();
            tiles = new  Tile[map.getWidth() * map.getHeight()];
            map.getRGB(0,0, map.getWidth(), map.getHeight(), pixels,0,map.getWidth());
            for (int xx = 0; xx < map.getWidth(); xx++) {
                for (int yy = 0; yy < map.getHeight(); yy++) {
                    int pixelAtual = pixels[xx + (yy * map.getWidth())];

                    //Sempre vai ser Floor
                    tiles[xx + (yy * WIDTH)] = new FloorTile(Tile.TILE_FLOOR,xx*16,yy*16);

                    //Aqui valida
                    if(pixelAtual == 0xFF000000){
                        //Chão
                        tiles[xx + (yy * WIDTH)] = new FloorTile(Tile.TILE_FLOOR,xx*16,yy*16);
                    }else if(pixelAtual == 0xFFFFFFFF){
                        //Parede
                        tiles[xx + (yy * WIDTH)] = new WallTile(Tile.TILE_WALL,xx*16,yy*16);
                    }else if(pixelAtual == 0xFF5B6EE1){
                        //Player
                        Game.player.setX(xx*16);
                        Game.player.setY(yy*16);
                    }else if(pixelAtual == 0xFFAC3232){
                        //Human Torch
                        Game.entities.add(new Enemy(xx*16,yy*16,16,16,Entity.HUMAN_TORCH));
                    }else if(pixelAtual == 0xFFD77BBA){
                        //CHIMICHANGASSSS
                        Game.entities.add(new Chimichangas(xx*16,yy*16,16,16,Entity.CHIMICHANGAS));
                    }else if(pixelAtual == 0xFFDF7126){
                        //DEAGE XIX
                        Game.entities.add(new Deagle_XIX(xx*16,yy*16,16,16,Entity.DEAGLE_XIX));
                    }else if(pixelAtual == 0xFFFBF236){
                        //AMMO
                        Game.entities.add(new Ammo(xx*16,yy*16,16,16,Entity.AMMO));
                    }
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void render(Graphics g){
        //O 16 é por causa dos Tiles

        int xStart = Camera.x >> 4;
        int yStart = Camera.y >> 4;

        int xFinal = xStart + (Game.WIDTH >> 4);
        int yFinal = yStart + (Game.HEIGHT >> 4);

        for (int xx = xStart; xx <= xFinal; xx++) {
            for (int yy = yStart; yy <= yFinal; yy++) {
                if(xx < 0 || yy < 0 || xx >= WIDTH || yy >= HEIGHT)
                    continue;
                Tile tile = tiles[xx + (yy * WIDTH)];
                tile.render(g);
            }
        }

    }






}
