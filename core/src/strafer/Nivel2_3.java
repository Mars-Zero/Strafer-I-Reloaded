package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;
/**
 * Write a description of class Nivel2_3 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Nivel2_3 extends Nivel2
{

    /**
     * Constructor for objects of class Nivel2_3.
     * 
     */
    
     GifImage background=new GifImage("FUNDALnivel2_3.png");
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
    public Nivel2_3()
    {
        super(1200,600,1);
        
            File save=new File("save\\save.txt");
            ArrayList<String> sv=new ArrayList<String>();
            sv.add("Nivel2_3()");
            sv.add(Astroneer.hp+"");
            sv.add("laser");
            SaveSystem.SaveFile(save,sv);
        
        
        addObject(new PereteInvizibil("W","mare"), 600,0);
        
        
        addObject(new Usa(new IntroducereDroid(),true), 1200,15);
        addObject(new Usa(new IntroducereDroid(),true), 1200,105);
        addObject(new Usa(new IntroducereDroid(),true), 1200,195);
        addObject(new Usa(new IntroducereDroid(),true), 1200,285);
        addObject(new Usa(new IntroducereDroid(),true), 1200,375);
        addObject(new Usa(new IntroducereDroid(),true), 1200,465);
        addObject(new Usa(new IntroducereDroid(),true), 1200,555);
        
                   
                    
       addObject(new PereteInvizibil("S","mare"), 600,585);
        ///pereti
       addObject(new PereteInvizibil("A","mic90"),278,35);//margini
       addObject(new PereteInvizibil("A","mic90"),265,94);//margini
       addObject(new PereteInvizibil("A","mic90"),242,152);//margini
       addObject(new PereteInvizibil("A","mic90"),213,271);//margini
       addObject(new PereteInvizibil("A","mic90"),213,212);//margini
       addObject(new PereteInvizibil("A","mic90"),122,521);//margini
                        
       addObject(new PereteInvizibil("W","mic"),109,300);//margini
       addObject(new PereteInvizibil("W","mic"),168,313);//margini
       addObject(new PereteInvizibil("W","mic"),60,283);//margini
       addObject(new PereteInvizibil("W","mic"),12,267);//margini
       
       addObject(new PereteInvizibil("S","mic"),21,436);//margini
       addObject(new PereteInvizibil("S","mic"),52,454);//margini
       addObject(new PereteInvizibil("S","mic"),81,473);//margini


        
        
        
          /**player/npc**/
        /**player/npc**/
       Player jucator=new Player();
        jucator.addItem("laser");
       addObject(jucator,250,400);
       /**player/npc**/
       /**player/npc**/ 
       
       
         ////////pereti int
         addObject(new PereteFata(new GifImage("pereteMunte.png")),600,502);
         ////////pereti int
        this.baraPusa=false;
       
       //addObject(new Usa(new Nivel2_2(),true), 1200,285);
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
