package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Nivel2_6 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Nivel2_6 extends Nivel2
{

    /**
     * Constructor for objects of class Nivel2_6.
     * 
     */
    GifImage background=new GifImage("FUNDALnivel2_4.png");
    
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
    
     private void addUsa(){
        
        if(this.inamici==0 && amUsi==false){
        addObject(new Usa(new IntroducereGoblin(),true,true), 1200,300);
        amUsi=true;
        }
    
    }
    
    public Nivel2_6()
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
        
         
         addObject(new PereteInterior(new GifImage("cutie.png")), 690,298);
        addObject(new Boaba(),690, 335);
        
         /**player/npc**/
        /**player/npc**/
       Player jucator=new Player();

       addObject(jucator,250,400);
       /**player/npc**/
       /**player/npc**/ 
       
       
       
       
           
            addObject(new PereteFata(new GifImage("pereteMunte2.png")),600,575);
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
        addUsa();
    
    }
}
