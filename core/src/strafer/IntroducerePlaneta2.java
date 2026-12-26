package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;
/**
 * Write a description of class IntroducerePlaneta2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class IntroducerePlaneta2 extends Poveste
{

    /**
     * Constructor for objects of class IntroducerePlaneta2.
     * 
     */ 
    
    
    public IntroducerePlaneta2()
    {
        super(1200,600,1);
        //setBackground("FUNDALreguli.png");
        ArrayList<GreenfootImage> poze=new ArrayList<GreenfootImage>();//creez o lista pt pozele slide-showul de pe fundal si lumea
        poze.add(new GreenfootImage("FUNDALintroducerePlaneta1.png"));
        poze.add(new GreenfootImage("FUNDALintroducerePlaneta2.png"));
        
        
        TextImg Text=new TextImg("TEXTintroducerePlaneta1.png",0,1,true);//pun textul cu introducerea
        addObject(Text, 600, 1200);
        Buton tranz=new Buton(poze,new Reguli2());//adaug un buton cu lista de poze si lumea
        addObject(tranz,1100,500);
        
        //salvez intr-un fisier
        File save=new File("save\\save.txt");
        ArrayList<String> sv=new ArrayList<String>();
        sv.add("Reguli2()");
        sv.add(""+Astroneer.hpMax);
        sv.add("");
        sv.add("");
                    
        SaveSystem.SaveFile(save,sv);
    }
}
