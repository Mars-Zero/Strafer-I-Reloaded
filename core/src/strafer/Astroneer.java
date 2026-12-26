package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.HashSet;
/**
 * Write a description of class Astroneer here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Astroneer extends Jucator
{
    
    public static boolean inViata=true;
    public static int hp=400;
    public static final int hpMax=400;
    public static final int speed=5;
    
    
    
    protected String gif="D";
    public static String gifSabie;
    public static String gifLaser;
    public static HashSet<String> iteme = new HashSet<String>();
    protected long timpPrec;
    private long timp=0;
    
    
    public static boolean apas;
    protected void atinsPerete(){
     if((isTouching(Perete.class)) && Greenfoot.isKeyDown("w"))
     {
         setLocation(getX(),getY()+speed);
     }
     else if((isTouching(Perete.class)) && Greenfoot.isKeyDown("s"))
     {
         setLocation(getX(),getY()-speed);
     }
     else if((isTouching(Perete.class)) && Greenfoot.isKeyDown("d"))
     {
         setLocation(getX()-speed,getY());
     }
     else if((isTouching(Perete.class)) && Greenfoot.isKeyDown("a"))
     {
         setLocation(getX()+speed,getY());
     }
     
    }
    protected void move()
    {
      
        
        if(Greenfoot.isKeyDown("w"))
        {
        //merge in nord 
         gif="W";
         setLocation(getX(),getY()-speed);
        }
        if(Greenfoot.isKeyDown("s"))
        {
         //merge in sud   
         gif="S";
         setLocation(getX(),getY()+speed);
        }
        if(Greenfoot.isKeyDown("d"))
        {
            //merg in est
            gif="D";
            setLocation(getX()+speed,getY());
        }
        if(Greenfoot.isKeyDown("a"))
        {
            //merg in vest
            gif="A";
            setLocation(getX()-speed,getY());
        }
        
        
        
    }
    protected void vedere(){
        apas=false;
        
        if(Greenfoot.isKeyDown("up"))
       {
        //se uita in nord 
         gif="up";
         apas=true;

       }
       if(Greenfoot.isKeyDown("down"))
        {
         //se uita in sud
         gif="down";
         apas=true;

        }
       if(Greenfoot.isKeyDown("left"))
        {
            //merg in est
            gif="left";
            apas=true;

        }
       if(Greenfoot.isKeyDown("right"))
        {
            //merg in vest
            gif="right";
            apas=true;
        }
        if(Greenfoot.isKeyDown("q") && iteme.contains("sabie")&& (gif!="W" &&
                                                                     gif!="A"&& 
                                                                     gif!="S"&& 
                                                                     gif!="D"&& 
                                                                     gif!="idle"))
            {
            long timpCurent=Ceas.acum(); 
            if(timpCurent-timpPrec>=650)
            {
                gifSabie=gif;
                if(gifSabie=="idle")
                {
                gifSabie="down";
                }
                if(gifSabie=="right"){
                getWorld().addObject(new Sabie(),getX()+56,getY()-5);
                }
                else if(gifSabie=="left"){
                    getWorld().addObject(new Sabie(),getX()-56,getY()-5);
                }
                else if(gifSabie=="down"){
                    getWorld().addObject(new Sabie(),getX()+7,getY()+53);
                }
                else if(gifSabie=="up"){
                    getWorld().addObject(new Sabie(),getX()+9,getY()-65);
                }
                timpPrec=timpCurent;
            }
            
        }
        if(Greenfoot.isKeyDown("space") && iteme.contains("laser")&&  (gif!="W" && 
                                                                       gif!="A"&& 
                                                                       gif!="S"&& 
                                                                       gif!="D"&& 
                                                                       gif!="idle")){
              long timpCurent=Ceas.acum(); 
            if(timpCurent-timpPrec>=650)
            {
                gifLaser=gif;
                if(gifLaser=="idle")
                {
                gifLaser="down";
                }
                if(gifLaser=="right"){
                    getWorld().addObject(new Laser(),getX()+40,getY()+10);
                    
                }
                else if(gifLaser=="left"){
                    getWorld().addObject(new Laser(),getX()-40,getY()+10);
                }
                else if(gifLaser=="down"){
                    getWorld().addObject(new Laser(),getX()-25,getY()+40);
                }
                else if(gifLaser=="up"){
                    getWorld().addObject(new Laser(),getX()-25,getY()-55);
                }
                timpPrec=timpCurent;
            }
            
                 
          }
       if(apas==false)
        {
            gif="idle";
        }
        if(inViata==false){
            gif="death";
        }
    }
    
    public static void health(int dmg){
        hp-=dmg;
        if(hp<=0){
            inViata=false;
        }
    }
    public static void addItem( String item){
        iteme.add(item);
    }
    
    
    
}
