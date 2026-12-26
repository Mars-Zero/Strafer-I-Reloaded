package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;
/**
 * Write a description of class Nivel2_1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Nivel2_1 extends Nivel2
{

    /**
     * Constructor for objects of class Nivel2_1.
     * 
     */
    
    GifImage background=new GifImage("FUNDALnivel2_1.gif");
    
    
    
    //health
    public HealthBar bara;
    private Color cS=new Color(6,197,204), cD=new Color(222,93,18);
    private boolean baraPusa=false;
    
    //health
    private void pregatescBara(){
        //health
        bara=new HealthBar(".","Viata",Astroneer.hp,Astroneer.hpMax);
        bara.setSafeColor(cS);
        bara.setDangerColor(cD);
        bara.setBarWidth(181);
        bara.setBarHeight(17);
        bara.setReferenceText("   ");
        addObject(new UI("health"),148,40);
        addObject(bara,173,40);
        //showText(Astroneer.hp+" ",600,400);
        //health
    }
    
    public Nivel2_1()
    {
         super(1200,600,1);
         
         //pereti
         
         addObject(new PereteInvizibil("W","mare"), 600,0);
         addObject(new PereteInvizibil("A","mare90"),0,300);//margini
         
         addObject(new PereteInvizibil("W","mic"), 630,340);
         addObject(new PereteInvizibil("W","mic"), 690,340);
         addObject(new PereteInvizibil("W","mic"), 750,340);
                    
         addObject(new PereteInvizibil("A","mic90"), 795,300);
         addObject(new PereteInvizibil("D","mic90"), 585,300);
                    
         addObject(new PereteInvizibil("S","mic"), 630,255);
         addObject(new PereteInvizibil("S","mic"), 690,255);
         addObject(new PereteInvizibil("S","mic"), 750,255);
                
        addObject(new PereteInvizibil("D","mic90"),1185,0);//margini
        addObject(new PereteInvizibil("D","mic90"),1185,60);//margini
        addObject(new PereteInvizibil("D","mic90"),1185,120);//margini
        addObject(new PereteInvizibil("D","mic90"),1185,180);//margini
       
       addObject(new PereteInvizibil("W","mic"), 1200,210);
                
       addObject(new Usa(new Nivel2_2(),true), 1200,285);
                
       addObject(new PereteInvizibil("S","mic"), 1200,390);
                
       addObject(new PereteInvizibil("D","mic90"),1185,420);//margini
       addObject(new PereteInvizibil("D","mic90"),1185,480);//margini
       addObject(new PereteInvizibil("D","mic90"),1185,540);//margini
       addObject(new PereteInvizibil("D","mic90"),1185,600);//margini
       
       
       addObject(new PereteInvizibil("S","mare"), 600,585);
        ///pereti
       
       ////cockpitsus
       addObject(new PereteInvizibil("A","mic90"),315,0);//margini
       addObject(new PereteInvizibil("A","mic90"),315,60);//margini
       
       addObject(new PereteInvizibil("W","mic"),270,105);//margini
       addObject(new PereteInvizibil("W","mic"),210,105);//margini
       addObject(new PereteInvizibil("W","mic"),150,105);//margini
       addObject(new PereteInvizibil("W","mic"),90,105);//margini
       addObject(new PereteInvizibil("W","mic"),30,105);//margini
       
                        addObject(new PereteInvizibil("A","mic90"),30,150);//margini
                        addObject(new PereteInvizibil("A","mic90"),30,210);//margini
                        addObject(new PereteInvizibil("A","mic90"),30,270);//margini
                        addObject(new PereteInvizibil("A","mic90"),30,330);//margini
                        addObject(new PereteInvizibil("A","mic90"),30,390);//margini
       
            
            addObject(new PereteInvizibil("S","mic"),30,435);//margini
            addObject(new PereteInvizibil("S","mic"),90,435);//margini
            addObject(new PereteInvizibil("S","mic"),150,435);//margini
            addObject(new PereteInvizibil("S","mic"),210,435);//margini
            addObject(new PereteInvizibil("S","mic"),270,435);//margini

       addObject(new PereteInvizibil("A","mic90"),315,480);//margini
       addObject(new PereteInvizibil("A","mic90"),315,540);//margini
       addObject(new PereteInvizibil("A","mic90"),315,600);//margini
       ////cockpitjos
        
                        addObject(new PereteInterior(new GifImage("computerBord.gif")), 690,275);
        ///////////////////pereti int
       
        /**player/npc**/
        /**player/npc**/
       Player jucator=new Player();
       addObject(jucator,100,300);
       /**player/npc**/
       /**player/npc**/ 
       
       
         ////////pereti int
         addObject(new PereteInterior(new GifImage("computerBordSus.gif")), 690,275);
         addObject(new PereteFata(new GifImage("pereteNava.png")),600,575);
         addObject(new PereteFata(new GifImage("pereteNava2.png")),169,438);
         ////////pereti int
        this.baraPusa=false;
         
        
       
    }
    
    public void act(){
        if(baraPusa==false)
        {
           baraPusa=true;
           pregatescBara();
        }
        setBackground( background.getCurrentImage() );
        String key=Greenfoot.getKey();
        if (key != null && "p".equals(key)) {
            Greenfoot.setWorld(new Pauza(this));//opresc jocul
        }
       
    }
    
    
}
