package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Nivel1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Nivel1 extends Niveluri
{

    /**
     * Constructor for objects of class Nivel1.
     * 
     */
    
    private long startTime;
    public static long scor=0;
    public static int vieti=3;
    
    public Nivel1(){
        super(1200,600,1);
        prepare();
        /*GreenfootSound sunet= new GreenfootSound("nivel1.wav");
         Buton butonSunet=new Buton(sunet,2);
        addObject(butonSunet, 30, 570);*/
    }
    
    public void prepare()
    {
        startTime=Ceas.acum();
        addObject(new NavaSpatiala(4), 180,300);
        this.scor=0;
        this.vieti=3;
        /****/
    }
    GifImage background=new GifImage("FUNDALnivel1.gif");
    public void act()
    { 
        String key=Greenfoot.getKey();
        if (key != null && "p".equals(key)) {
            Greenfoot.setWorld(new Pauza(this));//opresc jocul
        }
        setBackground( background.getCurrentImage() );
        long timpCurent=Ceas.acum();
        if((timpCurent-startTime)%20==0)
        {
            addObject( new Destruct(),1150, Greenfoot.getRandomNumber(550));
        }
        
        showText("Asteroizi distrusi:"+scor,100,20);
        showText("Vieti ramase:"+vieti,100,40);
        showText("Apasa P pentru a pune pauza",1050,20);
        
    }
    
}
