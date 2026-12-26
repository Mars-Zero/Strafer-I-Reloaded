package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Asteroid here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Asteroid extends Inamic
{
    /**
     * Act - do whatever the Asteroid wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    //clasa parinte pt asteroizi
    protected boolean lume=true;//se afla in lume
    
    protected void margine(){
        //functie pt stergere de asteroizi
        if(getX()==0)
        {
            getWorld().removeObject(this);
            lume=false;
        }
    }
   
}
