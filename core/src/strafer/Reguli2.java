package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Reguli here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Reguli2 extends Reguli
{

    /**
     * Constructor for objects of class Reguli.
     * 
     */
    
    GifImage background=new GifImage("tutorial2.gif");
     public Reguli2(){
        //initializez lumea
        super(1200,600,1);
        
        Buton Continua=new Buton("ButonOk.png",new Nivel2_1());
        addObject(Continua, 600, 550);
    }
    public void act(){
        setBackground( background.getCurrentImage() );
    
    }
}
