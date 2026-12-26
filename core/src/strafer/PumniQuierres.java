package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

 
public class PumniQuierres extends Items
{
    public static final int damage=50;
    
    private long time=0;
   GifImage pumniImg;
    
    public PumniQuierres(){
        
       
         this.pumniImg= new GifImage("pumni_quierres.gif");
        this.time=0;
    
    }
    public void act() 
    {
        // Add your action code here.
        setImage(pumniImg.getCurrentImage());
        time++;
        if(time>20)
        {
            getWorld().removeObject(this);
        }
    }    
}
