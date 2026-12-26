package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;
/**
 * Write a description of class IntroducereQuierres here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class IntroducereQuierres extends Poveste
{

    /**
     * Constructor for objects of class IntroducereQuierres.
     * 
     */
    GifImage background= new GifImage("introducereQuierres1.gif");
    public static GreenfootSound sunet=new GreenfootSound("introboss.wav");
    public IntroducereQuierres()
    {
       super(1200,600,1);

       Buton Continua=new Buton("ButonOk.png",new IntroducereQuierres2());
       addObject(Continua, 1100, 565);
       
       
        sunet.setVolume(60);
        Buton butonSunet=new Buton(sunet);
        addObject(butonSunet, 30, 570);
    }
    public void act(){
        setBackground( background.getCurrentImage() );

    }
    
}
