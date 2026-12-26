package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Boaba here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Boaba extends Items
{
    /**
     * Act - do whatever the Boaba wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private GifImage sprite= new GifImage("boaba.gif");
    public void act() 
    {
        // Add your action code here.
        setImage(sprite.getCurrentImage());
    }    
}
