package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Perte_interior here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class PereteInterior extends Perete
{
    /**
     * Act - do whatever the Perte_interior wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    GifImage img;
    
    public PereteInterior(GifImage img){
        
        this.img=img;
    }
    
    
    public void act() 
    {
        setImage(img.getCurrentImage());
        super.arataPoz("interior ");
        // Add your action code here.
    }    
}
