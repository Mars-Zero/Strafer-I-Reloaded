package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Reguli1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Reguli1 extends Reguli
{

    /**
     * Constructor for objects of class Reguli1.
     * 
     */
    //cream o imagine gif pentru instructiuni
    GifImage reguli=new GifImage("tutorial.gif");
    private int timpSpawn=0;
    public Reguli1(int caz){
     //initializam lumea
     super(1200,600,1);
     setBackground("FUNDALreguli.png");//pun fundal
     GreenfootImage reg = new GreenfootImage("reguli1.png");//creez o imagine pt reguli
     getBackground().drawImage(reg, 30, 50);//le pun pe ecran
     this.timpSpawn=0;
     addObject(new Bolt(),400,380);
     addObject(new Destruct(),1000,380);
     addObject(new Bolt(),400,480);
     addObject(new Indestruct(),1000,480);
     
     //fac scale la tutorial
     int scalePercent=50;
     for(GreenfootImage image: reguli.getImages())
     {
        int wide = image.getWidth()*scalePercent/100;
        int high = image.getHeight()*scalePercent/100;
        image.scale(wide, high);
     }
     if(caz==1)
     {
         //sunt spre nivelul1
         showText("Sparge 50 asteroizi sa avansezi",200,550);
         Buton Continua=new Buton("ButonOk.png",new Nivel1());
         addObject(Continua, 600, 550);
     }
     else if(caz==2)
     {
         //merg in endless
         Buton Continua=new Buton("ButonOk.png",new EndlessSpace());
         addObject(Continua, 600, 550);
     }

     /*GreenfootSound sunet= new GreenfootSound("startScreen.wav");
     Buton butonSunet=new Buton(sunet,2);
     addObject(butonSunet, 30, 570);*/
    }
    public void act()
    {
        getBackground().drawImage(reguli.getCurrentImage(), 300, 50);//actualizez pozele cu tastele care trebuie apasate
        timpSpawn++;
        if(timpSpawn>=130)
        {
            timpSpawn=0;
            addObject(new Bolt(),400,380);
            addObject(new Destruct(),1000,380);
            addObject(new Bolt(),400,480);
        }
    }
}
