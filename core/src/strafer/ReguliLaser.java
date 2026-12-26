package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class ReguliLaser here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ReguliLaser extends Reguli
{
    GifImage background=new GifImage("tutorialLaser.png");
    
    public ReguliLaser(World link)
    {
        super(1200,600,1);
        Buton Continua=new Buton("ButonOk.png",link);
        addObject(Continua, 600, 550);
        
    }
    public void act(){
        setBackground( background.getCurrentImage() );
        
    }
}
