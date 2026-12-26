package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;
import java.util.HashMap;
/**
 * Write a description of class PereteSpate here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class PereteSpate extends Perete
{
    /**
     * Act - do whatever the PereteSpate wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    //private 
    ;
    GifImage img;
    public PereteSpate(GifImage img ){
       this.img=img;
    

    }

    
    public void act()
    {
        // Add your action code here. 
        setImage(img.getCurrentImage());
        super.arataPoz(" spate  ");
        

    }    
}
