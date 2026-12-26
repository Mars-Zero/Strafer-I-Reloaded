package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class IntroducereGoblin here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class IntroducereGoblin extends Poveste
{

    final World lume= new Nivel2_7();
    GifImage background= new GifImage("introducereGoblin.gif");
    public IntroducereGoblin()
    {
        super(1200,600,1);
        Buton Continua=new Buton("ButonOk.png",lume);
        addObject(Continua, 1100, 565);
    }
     public void act(){
        setBackground( background.getCurrentImage() );

    }
}