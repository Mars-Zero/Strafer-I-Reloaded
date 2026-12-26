package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class ReguliSabie here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ReguliSabie extends Reguli
{

    /**
     * Constructor for objects of class ReguliSabie.
     * 
     */
    
    GifImage background=new GifImage("tutorialSabie.png");
    public ReguliSabie(World link)
    {
        super(1200,600,1);
        Buton Continua=new Buton("ButonOk.png",link);
        addObject(Continua, 600, 550);
    }
     public void act(){
        setBackground( background.getCurrentImage() );
        
    }
    
}
