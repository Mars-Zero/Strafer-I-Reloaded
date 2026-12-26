package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;
/**
 * Write a description of class LaserDroid here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class LaserDroid extends Items
{
    /**
     * Act - do whatever the LaserDroid wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    public static int damage=8;
    
    
    private int speed=6;
     
    private boolean pozInit=true;
    GifImage laserImg=new GifImage("laser.gif");
    
    public LaserDroid(){
        GreenfootSound sunet=new GreenfootSound("shootshoot.mp3");
        sunet.play();
    }
    
    
    public void act() 
    {
        
        if(pozInit==true){
            pozInit=false;
              List players = getWorld().getObjects(Player.class);
              if (!players.isEmpty())
              {
                  Actor player = (Actor)players.get(0);
                  turnTowards(player.getX(), player.getY());
                }
        }
        setImage(laserImg.getCurrentImage());
         if(isAtEdge()|| isTouching(Perete.class) && !isTouching(PereteFata.class) || isTouching(Sabie.class)){
             getWorld().removeObject(this);
             return;
        }
        move(speed);
        
        // Add your action code here.
    }    
}
