package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class ItemPickup here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ItemPickup extends Items
{
    /**
     * Act - do whatever the ItemPickup wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private int caz=0;
    private World lumeRegula; 
    private GifImage sprite;
    
    public ItemPickup(World lume, int caz)
    {
        
        this.caz=caz;
        switch(caz){
            case(0):{
                //am luat sabia;
                sprite=new GifImage("sabiePickUp.gif");
                this.lumeRegula=new ReguliSabie(lume);
                break;
            }
           
            default:{
                sprite=new GifImage("laserPickUp.gif");
                this.lumeRegula=new ReguliLaser(lume);
                break;
            }
        }
    }
    
    public void act() 
    {
        setImage(sprite.getCurrentImage());
        Player a=(Player)getOneObjectAtOffset(0,0,Player.class);
        if(a!=null)
        {
            //playerul ia itemul
                switch(caz){
                    case(0):{
                        //am luat sabia;
                        a.addItem("sabie");
                        break;
                    }   
                   
                    default:{
                        a.addItem("laser");
               
                        break;
                    }
                }
               
            getWorld().removeObject(this);
            Greenfoot.setWorld(lumeRegula);
            return;
        }
    }    
}
