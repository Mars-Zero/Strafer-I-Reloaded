package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;
import java.util.HashMap;
/**
 * Write a description of class Perete here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Perete extends Actor
{
    /**
     * Act - do whatever the Perete wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public static String tip;
    HashMap<String, GreenfootImage> textura = new HashMap<String, GreenfootImage>();
    //GifImage playerImg=textura.get();
    public static boolean atinsPerete;
    
    public Perete(){
        
        
    }
    
    protected void arataPoz(String p){
        
        //if(getY()>300){y=getY()+75;}
        //else{y=getY()-75;
            if(Greenfoot.isKeyDown("enter")){
                System.out.println("#####"+"######");
                System.out.println( p+ "       "+" X"+getX()+" .  Y"+getY()+"{   }" );
                System.out.println("#####"+"######");
    }
        
    }
    
    public void act() 
    {
        // Add your action code here.
    }    
}
