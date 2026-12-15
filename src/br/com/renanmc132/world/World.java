package br.com.renanmc132.world;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class World {

    public World(String path){
        try {
            BufferedImage map = ImageIO.read(getClass().getResource(path));
            //Esse array vai te todos os pixels do mapa
            int[] pixels = new int[map.getWidth() * map.getHeight()];
            map.getRGB(0,0, map.getWidth(), map.getHeight(), pixels,0,map.getWidth());
            for (int i = 0; i < pixels.length; i++) {
                if(pixels[i] == 0xFF000000){
                    
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }








}
