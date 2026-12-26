package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Pauza here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Pauza extends Meniuri
{

    /**
     * Constructor for objects of class Pauza.
     * 
     */
    
    public Pauza(World link)
    {
        //creez lumea
        super(1200,600,1);
        //imi setez backgroundul
        setBackground("meniuPauza.png");
        //creez un buton spre meniul principal si unul care te duce inapoi in lume
        Buton butonMeniuPrincipal= new Buton("butonMeniuPrincipal.png","butonMeniuPrincipal1.png",new MeniuPrincipal());
        Buton butonResume= new Buton("butonResume.png","butonResume1.png", link);
        addObject(butonMeniuPrincipal, 600, 500);
        addObject(butonResume, 600, 300);
        
        
    }
}
