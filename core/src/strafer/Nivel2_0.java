package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;
/**
 * Write a description of class Nivel2_1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Nivel2_0 extends Nivel2
{

    /**
     * Constructor for objects of class Nivel2_1.
     * 
     */
    GifImage background=new GifImage("FUNDALnivel2_0.gif");
    
    public static final int[][] model={
        { -1,-1,  -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,-1,-1, -1, -1, -1, -1, -1, -1 },
        { -1,0,  0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,0, -1},
        { -1,0,  0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,0, -1},
        { -1,0,  0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,0, -1},
        
        { -1,0,  0, 0, 0, 0, 0, 0, 0, 0,     -1, -1, -1,    0, 0, 0, 0, 0, 0, 0, 0,0, -1},
        { -1,0,  0, 0, 0, 0, 0, 0, 0, 0,     -1, -1, -1,    0, 0, 0, 0, 0, 0, 0, 0,0, -1},
        { -1,0,  0, 0, 0, 0, 0, 0, 0, 0,     -1, -1, -1,    0, 0, 0, 0, 0, 0, 0, 0,0, -1},
        
        { -1,0,  0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,0, -1}, 
        { -1,0,  0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,0, -1},
        { -1,0,  0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,0, -1},
        { -1,-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,-1, -1, -1, -1, -1, -1 }
    };
    
    //health
    public HealthBar bara;
    private Color cS=new Color(6,197,204), cD=new Color(222,93,18);
    private boolean baraPusa=false;
    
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
    
    public void prepare(){
        
       /* //save
        File save=new File("save\\save.txt");
        ArrayList<String> sv=new ArrayList<String>();
        sv.add("Nivel2_1()");
        SaveSystem.SaveFile(save,sv);*/
        
        //save
        
        
        //pereti
       addObject(new PereteSpate(new GifImage("peretePiatra.png")), 600,600);
        
       addObject(new PereteInvizibil("W","mare"), 600,0);//
       addObject(new PereteInvizibil("D","mare90"),1200,300);//margini
            
       addObject(new PereteInvizibil("W","mic"), 630,345);
       addObject(new PereteInvizibil("A","mic90"), 675,300);
       addObject(new PereteInvizibil("D","mic90"), 585,300);
       addObject(new PereteInvizibil("S","mic"), 630,255);
       addObject(new PereteInvizibil("A","mare90"),0,300);//margini
       addObject(new PereteInvizibil("S","mare"), 600,580);//
       
       
       addObject(new PereteInterior(new GifImage("casuta.png")), 629,335);
       //pereti
       addObject(new Usa(new Nivel2_1(),true), 1200,285);
       
       
       //caractere
        Player jucator=new Player();
        jucator.addItem("laser");
        jucator.addItem("sabie");
        
        addObject(jucator,720,300);
        
        
        
        
        
        //addObject(new Goblin(), 1100,300);
        addObject(new Quierres(),1100,300);
        //addObject(new Droid("oy",50),1000,450);
        //addObject(new Droid("ox",150),400,450);
        //caractere
        this.baraPusa=false;
        
        
        addObject(new PereteFata(new GifImage("peretePiatra.png")),600,555);
        
        
         for(int i=0; i<11; i++)
         {
          for(int j=0; j<23; j++){
            Npc.matElem[i][j]=model[i][j];
           }
         }
    }
    public Nivel2_0(){
        super(1200,600,1);
        //
        prepare();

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
