package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;
/**
 * Write a description of class Nivel3_1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Nivel3_3 extends Nivel3
{

    /**
     * Constructor for objects of class Nivel3_1.
     * 
     */
    GifImage background=new GifImage("FUNDALnivel3_3.png");
    
    public static final int[][] model={
        { -1,-1,  -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,-1,-1, -1, -1, -1, -1, -1, -1 },
        
        { -1, 0, 0, 0, 0, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,  0, -1},
        { -1, 0, 0, 0, 0, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,  0, -1},
        { -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,  0, -1},
        { -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,0, -1},
        { -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,0, -1},
        { -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,0, -1},
        
        { -1,0,  0, 0, 0,  0, 0, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,  0,0, -1}, 
        { -1,0,  0, 0, 0,  0, 0, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,  0,0, -1},
        
        { -1,0,  0, 0, 0,  0, 0, 0,  0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,  0,0, -1},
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
       File save=new File("save\\save.txt");
        ArrayList<String> sv=new ArrayList<String>();
        sv.add("Nivel3_3()");
        SaveSystem.SaveFile(save,sv);
       
        
        this.amMat=false;
        super.amGoblini=false;
        
        
        
        
        
        addObject(new PereteInvizibil("A","mare90"),0,300);//margini
        addObject(new PereteInvizibil("D","mare90"),1120,300);//margini
        
        for(int i=0; i<=820; i+=60)
        {
            addObject(new PereteInvizibil("W","mic"),i,70);
            addObject(new PereteInvizibil("S","mic"),i,560);
        }
        addObject(new PereteInvizibil("W","mic"),820,70);
        addObject(new PereteInvizibil("S","mic"),820,560);
        
        addObject(new PereteInvizibil("A","mic90"),850,0);
        addObject(new PereteInvizibil("A","mic90"),850,30);
         addObject(new PereteInvizibil("A","mic90"),840,600);
        addObject(new PereteInvizibil("A","mic90"),840,580);
        
 
        addObject(new PereteInvizibil("D","mic90"),285,90);
        addObject(new PereteInvizibil("D","mic90"),285,150);
        addObject(new PereteInvizibil("A","mic90"),320,90);
        addObject(new PereteInvizibil("A","mic90"),320,150);
                    addObject(new PereteInvizibil("W","mic"),305,195);
                            addObject(new PereteInterior(new GifImage("copac.png")), 305,105);
        
       
         
        
                addObject(new Usa(new Nivel3_4(),false),1075, 5);
                addObject(new Usa(new Nivel3_4(),false), 985, 5);
                addObject(new Usa(new Nivel3_4(),false), 895, 5);
                addObject(new Usa(new Nivel3_4(),false),1075,595);
                addObject(new Usa(new Nivel3_4(),false), 985,595);
                addObject(new Usa(new Nivel3_4(),false), 895,595);
  
         
        
        addObject(new PereteInvizibil("D","mic90"),390,435);
        addObject(new PereteInvizibil("A","mic90"),515,435);
                    addObject(new PereteInvizibil("W","mic"),482,468);
                    addObject(new PereteInvizibil("W","mic"),422,468);
                    addObject(new PereteInvizibil("S","mic"),482,405);
                    addObject(new PereteInvizibil("S","mic"),422,405);
                        addObject(new PereteInterior(new GifImage("piatra2.png")), 455,435);
                        
                        
        
        Player jucator=new Player();
        jucator.addItem("laser");
       addObject(jucator,175,300);
       
       
   
       addObject(new PereteInterior(new GifImage("piatra2_sus.png")), 455,435);
        addObject(new PereteInterior(new GifImage("copac_sus.png")), 305,105);
        
       for(int i=100; i<=490; i+=70)
       {
           addObject(new PereteFata(new GifImage("piatra2.png")),1190,i);//margini   
       }
       addObject(new PereteFata(new GifImage("pereteMunte4.png")),600,523);
       
       
       
       this.baraPusa=false;
       
       
    
    }
    
    public Nivel3_3()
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
