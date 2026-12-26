package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Nivel2_6 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Nivel4_3 extends Nivel4
{
    GifImage background=new GifImage("FUNDALnivel2_0.gif");
    
    //health
    public HealthBar bara;
    private Color cS=new Color(6,197,204), cD=new Color(222,93,18);
    private boolean baraPusa=false;
    public int inamici=1; //boaba
    private boolean amUsi=false;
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
    
     
    
    public Nivel4_3()
    {
        super(1200,600,1);
       //pereti  
       addObject(new PereteInvizibil("W","mare"), 600,0);
       addObject(new PereteInvizibil("A","mic90"), 734,273);
       addObject(new PereteInvizibil("D","mic90"), 645,274);
       addObject(new PereteInvizibil("W","mic"), 690,317);
       addObject(new PereteInvizibil("S","mic"), 690,260);
       addObject(new PereteInvizibil("S","mare"), 600,585);
        ///pereti
        
        
         addObject(new PereteInvizibil("D","mic90"),1185,0);//margini
        addObject(new PereteInvizibil("D","mic90"),1185,60);//margini
        addObject(new PereteInvizibil("D","mic90"),1185,120);//margini
        addObject(new PereteInvizibil("D","mic90"),1185,180);//margini
       
       addObject(new PereteInvizibil("W","mic"), 1200,210);
                
       addObject(new Usa(new IntroducereQuierres(),true), 1200,285);
                
       addObject(new PereteInvizibil("S","mic"), 1200,390);
                
       addObject(new PereteInvizibil("D","mic90"),1185,420);//margini
       addObject(new PereteInvizibil("D","mic90"),1185,480);//margini
       addObject(new PereteInvizibil("D","mic90"),1185,540);//margini
       addObject(new PereteInvizibil("D","mic90"),1185,600);//margini
       
        
         addObject(new PereteSpate(new GifImage("peretePiatra.png")),600,5);
       addObject(new PereteInterior(new GifImage("cutie.png")), 690,298);
       addObject(new Boaba(),690, 335);
        
         /**player/npc**/
        /**player/npc**/
       Player jucator=new Player();

       addObject(jucator,250,400);
       /**player/npc**/
       /**player/npc**/ 
       
       addObject(new PereteFata(new GifImage("peretePiatra.png")),600,555);
       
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
