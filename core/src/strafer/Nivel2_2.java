package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;
import java.util.List;
/**
 * Write a description of class Nivel2_2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Nivel2_2 extends Nivel2
{

     GifImage background=new GifImage("FUNDALnivel2_2.png");
    //health
    public HealthBar bara;
    private Color cS=new Color(6,197,204), cD=new Color(222,93,18);
    private boolean baraPusa=false;
    //private static boolean potTrece=false;
    private boolean amUsa=false;
    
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
    
    private void addUsa(){
        List items = getObjects(ItemPickup.class);
        if(amUsa==false && items.size()==0){
                    addObject(new Usa(new Nivel2_3(),true), 1200,285);
                    amUsa=true;
        }
    
    }
    
    public Nivel2_2()
    {
        super(1200,600,1);
        
        
        
        addObject(new PereteInvizibil("W","mare"), 600,0);
          addObject(new PereteInvizibil("S","mare"), 600,585);
        ///pereti sus jos
        
        
        //pereti dreapta
          addObject(new PereteInvizibil("D","mic90"),1185,0);//margini
        addObject(new PereteInvizibil("D","mic90"),1185,60);//margini
        addObject(new PereteInvizibil("D","mic90"),1185,120);//margini
        addObject(new PereteInvizibil("D","mic90"),1185,180);//margini
       
       addObject(new PereteInvizibil("W","mic"), 1200,210);
                

                
       addObject(new PereteInvizibil("S","mic"), 1200,390);
                
       addObject(new PereteInvizibil("D","mic90"),1185,420);//margini
       addObject(new PereteInvizibil("D","mic90"),1185,480);//margini
       addObject(new PereteInvizibil("D","mic90"),1185,540);//margini
       addObject(new PereteInvizibil("D","mic90"),1185,600);//margini
       //pereti dreapta
       
       
       
       
       
       //pereti stanga
        addObject(new PereteInvizibil("A","mic90"),15,0);//margini
        addObject(new PereteInvizibil("A","mic90"),15,60);//margini
        addObject(new PereteInvizibil("A","mic90"),15,120);//margini
        addObject(new PereteInvizibil("A","mic90"),15,180);//margini
       
       addObject(new PereteInvizibil("W","mic"), 0,210);
                
       addObject(new PereteInvizibil("S","mic"), 0,390);
                
       addObject(new PereteInvizibil("A","mic90"),15,420);//margini
       addObject(new PereteInvizibil("A","mic90"),15,480);//margini
       addObject(new PereteInvizibil("A","mic90"),15,540);//margini
       addObject(new PereteInvizibil("A","mic90"),15,600);//margini
       //pereti stanga
                    
                    
        
        
      
        //dulap    
       addObject(new PereteInvizibil("D","mic90"),147,25);//margini
       addObject(new PereteInvizibil("D","mic90"),147,60);//margini
       addObject(new PereteInvizibil("W","mic"),190,105);//margini
       addObject(new PereteInvizibil("W","mic"),250,105);//margini
       addObject(new PereteInvizibil("W","mic"),310,105);//margini
       addObject(new PereteInvizibil("W","mic"),370,105);//margini
       addObject(new PereteInvizibil("W","mic"),430,105);//margini
       addObject(new PereteInvizibil("W","mic"),490,105);//margini
       addObject(new PereteInvizibil("W","mic"),550,105);//margini
       addObject(new PereteInvizibil("W","mic"),610,105);//margini
       addObject(new PereteInvizibil("W","mic"),670,105);//margini
       addObject(new PereteInvizibil("W","mic"),730,105);//margini
       addObject(new PereteInvizibil("W","mic"),790,105);//margini
       addObject(new PereteInvizibil("W","mic"),850,105);//margini
       addObject(new PereteInvizibil("W","mic"),890,105);//margini
       addObject(new PereteInvizibil("W","mic"),940,105);//margini
       addObject(new PereteInvizibil("A","mic90"),985,25);//margini
       addObject(new PereteInvizibil("A","mic90"),985,60);//margini
       //dulap                       
                        

       addObject(new ItemPickup(this,1),825,135);        

        //asteroid
        addObject(new PereteInvizibil("A","mic90"),660,525);//margini
        addObject(new PereteInvizibil("D","mic90"),213,547);//margini
        //addObject(new PereteInvizibil("S","mic"),600,0);//margini
        addObject(new PereteInvizibil("S","mic"),600,585);//margini
        addObject(new PereteInvizibil("S","mic"),705,570);//margini
        addObject(new PereteInvizibil("S","mic"),555,452);//margini
        addObject(new PereteInvizibil("S","mic"),613,480);//margini
        addObject(new PereteInvizibil("S","mic"),495,480);//margini
        addObject(new PereteInvizibil("S","mic"),437,500);//margini
        addObject(new PereteInvizibil("S","mic"),377,500);//margini
        addObject(new PereteInvizibil("S","mic"),319,473);//margini
        addObject(new PereteInvizibil("S","mic"),258,501);//margini
            //asteroid

      
        
        /**player/npc**/
        /**player/npc**/
       Player jucator=new Player();
       addObject(jucator,250,400);
       /**player/npc**/
       /**player/npc**/ 
       
       
         ////////pereti int
       addObject(new PereteFata(new GifImage("pereteNavaAsteroid.png")),600,515);
         ////////pereti int
        this.baraPusa=false;
        this.amUsa=false;
       
    }
     public void act(){
         addUsa();
        if(baraPusa==false)
        {
           baraPusa=true;
           pregatescBara();
        }
        setBackground( background.getCurrentImage() );
   //     
        String key=Greenfoot.getKey();
        if (key != null && "p".equals(key)) {
            Greenfoot.setWorld(new Pauza(this));//opresc jocul
        }
       
    }
}
