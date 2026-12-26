package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.HashMap;
import java.util.ArrayList;
/**
 * Write a description of class Laser here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Laser extends Items
{
    /**
     * Act - do whatever the Laser wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public static int damage=15;
    
     HashMap<String, GifImage> directie = new HashMap<String, GifImage>();
    GifImage laserImg=directie.get(Astroneer.gifLaser);
    private long time=0;
    private int speed=6;
    private int caz=0;
    
    public Laser(){
        directie.put("right",new GifImage("laserPlayer_D.gif"));
        directie.put("up",new GifImage("laserPlayer_W.gif"));
        directie.put("left",new GifImage("laserPlayer_A.gif"));
        directie.put("down",new GifImage("laserPlayer_S.gif"));
       
        laserImg=directie.get("right");
        this.time=0;
        
        
        switch(Astroneer.gifLaser){
            case("up"):
            {
                //setLocation(getX(),getY()-speed);
                caz=0;
                break;
            }
            case("right"):
            {
                //setLocation(getX()+speed,getY());
                caz=1;
                break;
            }
            case("down"):
            {
                //setLocation(getX(),getY()+speed);
                caz=2;
                break;
            }
            case("left"):
            {
                //setLocation(getX()-speed,getY());
                caz=3;
                break;
            }
        }
        GreenfootSound sunet=new GreenfootSound("shootshoot.mp3");
        sunet.play();
    }
    
    
    protected void atac(){
       
        switch(caz){
            case(0):
            {
                setLocation(getX(),getY()-speed);
                laserImg=directie.get("up");
                break;
            }
            case(1):
            {
                setLocation(getX()+speed,getY());
                laserImg=directie.get("right");
                break;
            }
            case(2):
            {
                setLocation(getX(),getY()+speed);
                laserImg=directie.get("down");
                break;
            }
            case(3):
            {
                setLocation(getX()-speed,getY());
                laserImg=directie.get("left");
                break;
            }
        }
    }
    
    public void act() 
    {
        
        //super.damage();
        
        if(isAtEdge()|| isTouching(PereteInvizibil.class)){
             getWorld().removeObject(this);
             return;
        }
        atac();
        setImage(laserImg.getCurrentImage());
        // Add your action code here.
    }    
}
