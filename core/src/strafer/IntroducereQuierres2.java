package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;
/**
 * Write a description of class IntroducereQuierres2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class IntroducereQuierres2 extends Poveste
{

    /**
     * Constructor for objects of class IntroducereQuierres2.
     * 
     */ 
    public static GreenfootSound sunet=new GreenfootSound("bossthemedetermination.wav");
    public IntroducereQuierres2()
    {
        super(1200,600,1);
        ArrayList<GreenfootImage> poze=new ArrayList<GreenfootImage>();//creez o lista pt pozele slide-showul de pe fundal si lumea
        poze.add(new GreenfootImage("introducereQuierres2.png"));
        poze.add(new GreenfootImage("introducereQuierres3.png"));
        
        Buton tranz=new Buton(poze,new BossFight());//adaug un buton cu lista de poze si lumea
        addObject(tranz,1100,550);
        
        //salvez intr-un fisier
        File save=new File("save\\save.txt");
        ArrayList<String> sv=new ArrayList<String>();
        sv.add("BossFight()");
                    
        SaveSystem.SaveFile(save,sv);
        
       
        sunet.setVolume(60);
        Buton butonSunet=new Buton(sunet);
        addObject(butonSunet, 30, 570);
    }
}
