package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Perete_fata here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class PereteFata extends Perete
{
    /**
     * Act - do whatever the Perete_fata wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    GifImage img;
    
    public PereteFata(GifImage img){
        
        this.img=img;
    }
    
    
    public void act() 
    {
        setImage(img.getCurrentImage());
        super.arataPoz("fataAA ");
    }    
}
