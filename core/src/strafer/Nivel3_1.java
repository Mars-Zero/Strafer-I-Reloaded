package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;
/**
 * Write a description of class Nivel3_1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Nivel3_1 extends Nivel3
{

    /**
     * Constructor for objects of class Nivel3_1.
     * 
     */
    GifImage background=new GifImage("FUNDALnivel2_4.png");
    
    public static final int[][] model={
        { -1,-1,  -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,-1,-1, -1, -1, -1, -1, -1, -1 },
        
        { -1, 0, 0, 0, -1, -1, -1,   0, 0, 0, 0, 0, 0,   -1, -1, -1, 0, 0, 0, 0, 0,  0, -1},
        { -1, 0, 0, 0, -1, -1, -1,   0, 0, 0, 0, 0, 0,   -1, -1, -1, 0, 0, 0, 0, 0,  0, -1},
        { -1, 0, 0, 0, -1, -1, -1,   0, 0, 0, 0, 0, 0,   -1, -1, -1, 0, 0, 0, 0, 0,  0, -1},
        
        { -1,0,  0, 0, 0, 0, 0, 0, 0, 0,     0, 0, 0,    0, 0, 0, 0, 0, 0, 0, 0,0, -1},
        { -1,0,  0, 0, 0, 0, 0, 0, 0, 0,     0, 0, 0,    0, 0, 0, 0, 0, 0, 0, 0,0, -1},
        { -1,0,  0, 0, 0, 0, 0, 0, 0, 0,     0, 0, 0,    0, 0, 0, 0, 0, 0, 0, 0,0, -1},
        
        { -1,0,  0, 0, 0, 0, 0, -1, -1, -1,   0, 0, 0, 0, 0, 0,  -1, -1, -1,  0, 0,0, -1}, 
        { -1,0,  0, 0, 0, 0, 0, -1, -1, -1,   0, 0, 0, 0, 0, 0,  -1, -1, -1,  0, 0,0, -1},
        { -1,0,  0, 0, 0, 0, 0, -1, -1, -1,   0, 0, 0, 0, 0, 0,  -1, -1, -1, 0, 0,0, -1},
        
        { -1,-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,-1, -1, -1, -1, -1, -1 }
    };
    
    //health
    public HealthBar bara;
    private Color cS=new Color(6,197,204), cD=new Color(222,93,18);
    private boolean baraPusa=false;
    private boolean amMat=false;
    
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
    
     private void copMat(){
    
        for(int i=0; i<11; i++)
        {
          for(int j=0; j<23; j++){
            Npc.matElem[i][j]=model[i][j];
           }
        }
        amMat=true;
    
    }
    
    private void prepare(){
        //save
        File save=new File("save\\save.txt");
        ArrayList<String> sv=new ArrayList<String>();
        sv.add("Nivel3_1()");
        SaveSystem.SaveFile(save,sv);
        
        this.amMat=false;
        super.amGoblini=false;
        
        
        
        
        
        addObject(new PereteInvizibil("A","mare90"),0,300);//margini
            addObject(new PereteInvizibil("W","mare"), 600,0);
            addObject(new PereteInvizibil("S","mare"), 600,585);
                addObject(new Usa(new Nivel3_2(),true), 1200,15);
                addObject(new Usa(new Nivel3_2(),true), 1200,105);
                addObject(new Usa(new Nivel3_2(),true), 1200,195);
                addObject(new Usa(new Nivel3_2(),true), 1200,285);
                addObject(new Usa(new Nivel3_2(),true), 1200,375);
                addObject(new Usa(new Nivel3_2(),true), 1200,465);
                addObject(new Usa(new Nivel3_2(),true), 1200,555);
                
                
                
                
                 addObject(new PereteInvizibil("D","mic90"),777,165);//margini
        addObject(new PereteInvizibil("D","mic90"),234,163);//margini
        addObject(new PereteInvizibil("D","mic90"),937,446);//margini
        addObject(new PereteInvizibil("D","mic90"),374,438);//margini
        
                addObject(new PereteInvizibil("W","mic"),418,480);//margini
       addObject(new PereteInvizibil("W","mic"),983,490);//margini
       addObject(new PereteInvizibil("W","mic"),820,209);//margini
       addObject(new PereteInvizibil("W","mic"),279,208);//margini
       
                addObject(new PereteInvizibil("A","mic90"),325,163);//margini
       addObject(new PereteInvizibil("A","mic90"),1028,445);//margini
       addObject(new PereteInvizibil("A","mic90"),461,435);//margini
       addObject(new PereteInvizibil("A","mic90"),863,163);//margini
       
                addObject(new PereteInvizibil("S","mic"),280,120);//margini
       addObject(new PereteInvizibil("S","mic"),981,401);//margini
       addObject(new PereteInvizibil("S","mic"),820,119);//margini
       addObject(new PereteInvizibil("S","mic"),419,393);//margini
       
                
        
                        addObject(new PereteInterior(new GifImage("copac.png")), 420,420);
                        addObject(new PereteInterior(new GifImage("copac.png")), 283,148);
                        addObject(new PereteInterior(new GifImage("copac.png")), 822,150);
                        addObject(new PereteInterior(new GifImage("copac.png")), 988,430);
                        
                        
                        
        
        Player jucator=new Player();
        jucator.addItem("laser");
       addObject(jucator,300,300);
       
       
                        
                addObject(new PereteInterior(new GifImage("copac_sus.png")), 420,420);
                        addObject(new PereteInterior(new GifImage("copac_sus.png")), 283,148);
                        addObject(new PereteInterior(new GifImage("copac_sus.png")), 822,150);
                        addObject(new PereteInterior(new GifImage("copac_sus.png")), 988,430);
            addObject(new PereteFata(new GifImage("pereteMunte2.png")),600,523);  
            showText("Fugi!!!",580,150);
       this.baraPusa=false;
       
       
    }
    
    public Nivel3_1()
    {
        super(1200,600,1);
        prepare();
        
    }
    public void act(){
        if(amMat==false){
            copMat();
        }
        super.addGoblini(300);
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
