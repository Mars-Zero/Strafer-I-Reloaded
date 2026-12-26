package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class IntroducereDroid here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class IntroducereDroid extends Poveste
{

    /**
     * Constructor for objects of class IntroducereDroid.
     * 
     */
    final World lume= new Nivel2_4();
    GifImage background= new GifImage("introducereDroid.gif");
    public IntroducereDroid()
    {
        super(1200,600,1);
        Buton Continua=new Buton("ButonOk.png",lume);
        addObject(Continua, 1100, 565);
    }
    public void act(){
        setBackground( background.getCurrentImage() );
    
    }
}
