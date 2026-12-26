package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;
import java.util.HashMap;


public class Sabie extends Items
{
    
     /* Act - do whatever the Sabie wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public static int damage=25;
    
    HashMap<String, GifImage> directie = new HashMap<String, GifImage>();
    GifImage sabieImg=directie.get(Astroneer.gifSabie);
    private long time=0;
    public Sabie(){
        directie.put("right",new GifImage("sabie_a_D.gif"));
        directie.put("up",new GifImage("sabie_a_W.gif"));
        directie.put("left",new GifImage("sabie_a_A.gif"));
        directie.put("down",new GifImage("sabie_a_S.gif"));
       
        sabieImg=directie.get("right");
        this.time=0;
        GreenfootSound sunet=new GreenfootSound("bladofthehANDYman.mp3");
        sunet.play();
    }
    protected  void atac(){
        sabieImg=directie.get(Astroneer.gifSabie);
        //super.damage();
    }
    
    public void act() 
    {
        atac();
        
        setImage(sabieImg.getCurrentImage());
        time++;
        if(time>20)
        {
            getWorld().removeObject(this);
        }
        // Add your action code here.
    }
}
          
