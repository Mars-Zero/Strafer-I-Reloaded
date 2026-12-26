package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Write a description of class SabieGoblin here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class SabieGoblin extends Items
{
    /**
     * Act - do whatever the SabieGoblin wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public static int damage=15;
    
    HashMap<String, GifImage> directie = new HashMap<String, GifImage>();
    GifImage sabieImg;
    private long time=0;
    public SabieGoblin(Goblin a){

        
        directie.put("D",new GifImage("sabie_goblin_D.gif"));
        directie.put("W",new GifImage("sabie_goblin_W.gif"));
        directie.put("A",new GifImage("sabie_goblin_A.gif"));
        directie.put("S",new GifImage("sabie_goblin_S.gif"));
        
       sabieImg=directie.get(a.gifSabie);
        this.time=0;
       GreenfootSound sunet=new GreenfootSound("bladofthehANDYman.mp3");
       sunet.play();
    }
    
    public void act() 
    {
        
        //super.damage();
        setImage(sabieImg.getCurrentImage());
        time++;
        if(time>20)
        {
            getWorld().removeObject(this);
        }
    }    
}
