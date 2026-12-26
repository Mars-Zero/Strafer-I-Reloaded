package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;
import java.util.List;
/**
 * Write a description of class NavaTr here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class NavaTr extends Nava

{
    /**
     * Act - do whatever the NavaTr wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private long startTime=0;//momentul cand apare pe ecran
    GifImage nava=new GifImage("navaMoarteTrue.gif");
    private boolean lovit=false;//starea navei
    private void memoryClear(){
        List actori = getWorld().getObjects(Actor.class);
        for(int i=0; i<actori.size(); i++)
        {
            if(actori.get(i)!=this)
            {
                getWorld().removeObject((Actor)actori.get(i));
            }
            
        }
    }
    public void margine(){
    
        if(getX()>=1180||getY()>=580)
        {
            //am trecut in urmatorul nivel
            
            //salvez jocul in momentul acesta
            File save=new File("save\\save.txt");
            ArrayList<String> sv=new ArrayList<String>();
            sv.add("IntroducerePlaneta2()");
            sv.add(""+Astroneer.hpMax);
            sv.add("");
            sv.add("");
                    
            SaveSystem.SaveFile(save,sv);
            memoryClear();
            getWorld().removeObject(this);
            Greenfoot.setWorld(new IntroducerePlaneta2());
            
        }
    }
    public NavaTr(String image){
        setImage(image);
        this.lovit=false;
    }
    public void prepare(){
        int ax=Greenfoot.getRandomNumber(30);//merg aleator spre margine
        turn(+ax);
        setLocation(getX()+4,getY()+4);
    }
    public void act() 
    {
        lovescAsteroid();//daca am lovit asteroid
        if(lovit==false)
        {
         setImage(nava.getCurrentImage());   
        }
        else if(lovit==true){
           prepare();
         /*  if(startTime==0)
           {
               startTime=Ceas.acum();
           }
           long timpCurent=Ceas.acum();
           if(timpCurent-startTime>=80000)
           {
               getWorld().removeObject(this);
               return; 
            }*/
        }
        
        setImage(nava.getCurrentImage());
        margine();
        
       
    }
    
    
    private void lovescAsteroid()
    {
        if(isTouching(Indestruct.class))
        {
            lovit=true;
        }
        return;
    }
}
