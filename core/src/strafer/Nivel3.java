package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
/**
 * Write a description of class Nivel3 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Nivel3 extends Niveluri
{

    /**
     * Constructor for objects of class Nivel3.
     * 
     */
    protected boolean amGoblini=false;
    protected void addGoblini(int lungime){
        if(amGoblini !=true){
        List players = getObjects(Player.class);
        if (!players.isEmpty())
        {
            Actor player = (Actor)players.get(0);
            int playerX=player.getX();
            if(playerX>=lungime)
            {
                Goblin.speed=2;
                this.addObject(new Goblin(), lungime-250,180);
                this.addObject(new Goblin(), lungime-275,290);
                this.addObject(new Goblin(), lungime-275,400);
                this.addObject(new Goblin(), lungime-250,500);
                this.amGoblini=true;
            }
        }
    }
        
    
    }
    
    public Nivel3(int lung,int lat, int pix)
    {
        super(lung,lat,pix);
    }
}
