package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Destruct here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Destruct extends Asteroid
{
    /**
     * Act - do whatever the Destruct wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    int nrAleatoriu=Greenfoot.getRandomNumber(4);//numar aleator pentru textura asteroidului
    GifImage asteroid;//gif pt asteroid
    public Destruct(){
        //pt fiecare alegere a numarului aleg o textura diferita
      switch(nrAleatoriu){
         case 1: {asteroid=new GifImage("asteroid.gif");break;}
         case 2: {asteroid=new GifImage("asteroid2.gif");break;}
         case 3: {asteroid=new GifImage("asteroid3.gif");break;}
         default: {asteroid=new GifImage("asteroid4.gif");break;}
      }
      int scalePercent;//valoarea pt scalare
      scalePercent = Greenfoot.getRandomNumber(100)/10*10;//imi fac scale pseudo-aleator divizibil cu 10 pt calcule
  
      if(scalePercent<30)
      {
          //daca e mai mica de 30% il setez automat la 30
          scalePercent=30;
      }
      for (GreenfootImage image : asteroid.getImages())
      {
          //fiecare imagine din gif o micsorez cu valoarea de scalare
          int wide = image.getWidth()*scalePercent/100;
          int high = image.getHeight()*scalePercent/100;
          image.scale(wide, high);//functia scale imi va seta automat noile marimi pe imagine
      }
    
    }
    public void act() 
    {
        if(super.lume==true) {
            //exista in lume
           setImage(asteroid.getCurrentImage());//schimb imaginea din gif
           super.margine();//functia parinte
           if(!(getWorld() instanceof Reguli1))
           {
               setLocation(getX()-2,getY());//merg spre stanga
               super.margine();//functia parinte
           }
           
        }
    }    
}
