package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Write a description of class HealthCase here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class UI extends Utilitati
{
    
    /**
     * Act - do whatever the HealthCase wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    HashMap<String, GreenfootImage> ui = new HashMap<String, GreenfootImage>();
    GreenfootImage uiImg;
    
    public UI(String tip){
        
        ui.put("health",new GreenfootImage("healthBar.png"));
        ui.put("healthQuierres",new GreenfootImage("healthBarQuierres.png"));
        
        
        
        uiImg=ui.get(tip);
        setImage(uiImg);
    }
    
    public void act() 
    {
        // Add your action code here.
    }    
}
