package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Indestruct here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Indestruct extends Asteroid
{
    /**
     * Act - do whatever the Indestruct wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    int nrAleatoriu=Greenfoot.getRandomNumber(4);//pt textura aleasa pseudo-aleator
    GifImage asteroid;
    public Indestruct(){  
     super.lume=true;//il setez in lume
     //aleg textura
     switch(nrAleatoriu){
         case 1: {asteroid=new GifImage("asteroid.gif");break;}
         case 2: {asteroid=new GifImage("asteroid2.gif");break;}
         case 3: {asteroid=new GifImage("asteroid3.gif");break;}
         default: {asteroid=new GifImage("asteroid4.gif");break;}
      }
      
      if(getWorld() instanceof Reguli1){
         int scalePercent=100;//setez scalarea cu 150%
      
         for (GreenfootImage image : asteroid.getImages())
         {
          int wide = image.getWidth()*scalePercent/100;
          int high = image.getHeight()*scalePercent/100;
          image.scale(wide, high);//imi modific imaginea
         }
      }
      else
      {
         int scalePercent=150;//setez scalarea cu 200%
      
         for (GreenfootImage image : asteroid.getImages())
         {
          int wide = image.getWidth()*scalePercent/100;
          int high = image.getHeight()*scalePercent/100;
          image.scale(wide, high);//imi modific imaginea
         }
      }
       
    }
    public void act() 
    {
        // Add your action code here.
        if(super.lume==true) {
           setImage(asteroid.getCurrentImage());//schimb imaginea pt textura
           super.margine();//functia de la parinte
           if(!(getWorld() instanceof Reguli1)){
              setLocation(getX()-2,getY());//merg spre stanga
              super.margine();//functia de la parinte
           }
           
        }
        
    }    
}
