package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;
/**
 * Write a description of class Nivel2_6 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Nivel2_7 extends Nivel2
{

    /**
     * Constructor for objects of class Nivel2_6.
     * 
     */
    GifImage background=new GifImage("FUNDALnivel2_4.png");
    
    public static final int[][] model={
        { -1,-1,  -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,-1,-1, -1, -1, -1, -1, -1, -1 },
        { -1,0,  0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,0, -1},
        { -1,0,  0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,0, -1},
        { -1,0,  0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,0, -1},
        
        { -1,0,  0, 0, 0, 0, 0, 0, 0, 0,     0, 0, 0,    0, 0, 0, 0, 0, 0, 0, 0,0, -1},
        { -1,0,  0, 0, 0, 0, 0, 0, 0, 0,     0, 0, 0,    0, 0, 0, 0, 0, 0, 0, 0,0, -1},
        { -1,0,  0, 0, 0, 0, 0, 0, 0, 0,     0, 0, 0,    0, 0, 0, 0, 0, 0, 0, 0,0, -1},
        
        { -1,0,  0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,0, -1}, 
        { -1,0,  0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,0, -1},
        { -1,0,  0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,0, -1},
        { -1,-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,-1, -1, -1, -1, -1, -1 }
    };
    
    
    //health
    public HealthBar bara;
    private Color cS=new Color(6,197,204), cD=new Color(222,93,18);
    private boolean baraPusa=false;
    public static int inamici=1; //boaba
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
        addObject(new Usa(new Nivel3_1(),true,true), 1200,300);
        amUsi=true;
        }
    
    }
    
    public Nivel2_7()
    {
        super(1200,600,1);
        
       File save=new File("save\\save.txt");
            ArrayList<String> sv=new ArrayList<String>();
            sv.add("Nivel2_7()");
            sv.add(Astroneer.hp+"");
            sv.add("laser");
            SaveSystem.SaveFile(save,sv);
        
            
            addObject(new PereteInvizibil("A","mare90"),0,300);//margini
            addObject(new PereteInvizibil("W","mare"), 600,0);
        
            addObject(new PereteInvizibil("S","mare"), 600,585);
            
            
            
            
            
            
         
         
         /**player/npc**/
        /**player/npc**/
       Player jucator=new Player();

       addObject(jucator,250,400);
       /**player/npc**/
       
       addObject(new Goblin(), 1100,300)
       /**player/npc**/ 
       
       ;
       
       
       
           
            addObject(new PereteFata(new GifImage("pereteMunte2.png")),600,523);
            this.baraPusa=false;
       
       //lee
          for(int i=0; i<11; i++)
        {
          for(int j=0; j<23; j++){
            Npc.matElem[i][j]=model[i][j];
           }
        }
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
