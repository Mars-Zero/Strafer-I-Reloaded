package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;
/**
 * Write a description of class Usa here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Usa extends Perete
{
    /**
     * Act - do whatever the Usa wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private World lume;
    public boolean verticala;
    GreenfootImage imgV= new GreenfootImage("usa.png"); //usa verticala
    GreenfootImage imgO= new GreenfootImage("usaOrizontala.png"); //usa orizontala
    GreenfootImage pestera=new GreenfootImage("usaPestera.png");
    
    private void memoryClear(){
        List actori = getWorld().getObjects(Actor.class);
        for(int i=0; i<actori.size(); i++)
        {
            if(actori.get(i)!=this)
            {
                getWorld().removeObject((Actor)actori.get(i));
            }
            
        }
        getWorld().setBackground(new GreenfootImage("FUNDALreguli.png"));
    }
    
    public Usa(World lume, boolean verticala){
        this.lume=lume;
        this.verticala=verticala;
    }
    public Usa(World lume, boolean verticala,boolean mare){
        this.lume=lume;
        this.verticala=verticala;
        this.imgV=new GreenfootImage("usa2.png");
    }
    private long timp=0;
    private long timpLimit;
    
    public void act() 
    {
        if(timp>=timpLimit){
            if(isTouching(Astroneer.class))
            {
                memoryClear();
                Greenfoot.setWorld(this.lume);//merg la lumea ceruta
                getWorld().removeObject(this);
                return;
            }
        }
        
        if(getWorld() instanceof Nivel3_4){
            timpLimit=200;
            setImage(pestera);
         }
        else{
            timpLimit=100;
            if(verticala==true){
            
                setImage(imgV);
            }
            else{
                setImage(imgO);
            }
        }
        timp++;
        // Add your action code here.
    }    
}
