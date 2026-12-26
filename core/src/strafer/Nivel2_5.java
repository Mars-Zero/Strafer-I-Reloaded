package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;
/**
 * Write a description of class Nivel2_4 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Nivel2_5 extends Nivel2
{

    /**
     * Constructor for objects of class Nivel2_4.
     * 
     */
    GifImage background=new GifImage("FUNDALnivel2_4.png");
     //health
    public HealthBar bara;
    private Color cS=new Color(6,197,204), cD=new Color(222,93,18);
    private boolean baraPusa=false;
    public static int inamici=3;
    private boolean amUsi=false;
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
       
        if(this.inamici==0 && amUsi==false){
             addObject(new Usa(new Nivel2_6(),true,true), 1200,300);
             amUsi=true;
        }
        
    }
    public Nivel2_5()
    {
        super(1200,600,1);
        
        File save=new File("save\\save.txt");
            ArrayList<String> sv=new ArrayList<String>();
            sv.add("Nivel2_5()");
            sv.add(Astroneer.hp+"");
            sv.add("laser");
            SaveSystem.SaveFile(save,sv);
        
        
        addObject(new PereteInvizibil("W","mare"), 600,0);
        
        addObject(new PereteInvizibil("S","mare"), 600,585);
      
        
        
        
          /**player/npc**/
        /**player/npc**/
        Player jucator=new Player();
        jucator.addItem("laser");
       addObject(jucator,250,400);
       /**player/npc**/
       /**player/npc**/ 
       
       
         ////////pereti int
         addObject(new PereteFata(new GifImage("pereteMunte2.png")),600,523);
         ////////pereti int
         
         addObject(new Droid("ox",100),300,150);
         addObject(new Droid("oy",100),960,300);
         addObject(new Droid("ox",100),300,450);
         
         
       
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
        addUsa();
       
    }
}
