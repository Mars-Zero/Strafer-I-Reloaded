package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Introducere here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Introducere extends Poveste
{

    /**
     * Constructor for objects of class Introducere.
     * 
     */
    public Introducere()
    {    
        //cream lumea
        super(1200,600,1);
        setBackground("introducere.png");//pun fundal
        TextImg Text=new TextImg("introducereText.png",0,1,true);//imi fac un text care se misca cu introducerea
        addObject(Text, 600, 1200);
        Buton Continua=new Buton("ButonOk.png",new Reguli1(1));
        addObject(Continua, 1100, 550);

        /*GreenfootSound sunet= new GreenfootSound("startScreen.wav");
         Buton butonSunet=new Buton(sunet);
        addObject(butonSunet, 30, 570);*/
    }
}
