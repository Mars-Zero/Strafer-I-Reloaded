package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class StartScreen extends Meniuri
{

    /**
     * Constructor for objects of class StartScreen.
     * 
     */
    
    //creez gif pentru background
    GifImage background=new GifImage("FUNDALstart.gif");
    public static GreenfootSound sunet=new GreenfootSound("introsong2.wav");
    public StartScreen()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        
        //creez lume si o pornesc automat
        super(1200, 600, 1);
       // Greenfoot.start();
        
        //adaug un buton pentru a trece la nmeniul principal
        Buton StartJoc=new Buton("ButonStart.png","ButonStart1.png",new MeniuPrincipal());
        addObject(StartJoc, 570, 500);
        
        
        sunet.setVolume(60);
        Buton butonSunet=new Buton(sunet);
        addObject(butonSunet, 30, 570);
    }
    public void act()
    { 
        //actualizez backgroundul la fiecare frame al lumii
        setBackground( background.getCurrentImage() );
    }
    
    
}
