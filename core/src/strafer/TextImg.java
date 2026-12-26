package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class TextImg here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class TextImg extends Utilitati
{
    private int miscareX, miscareY;//val de miscare
    private boolean caz=false;
   
    public TextImg(String image, int miscareX, int miscareY,boolean ok){
        setImage(image);
        this.caz=ok;
        this.miscareX=miscareX;
        this.miscareY=miscareY;
        turn(-90);//pun in pozitia corecta
    }
    
    public void act() 
    {
        move(miscareY);//misca
        if(caz==false){
            if(isTouching(TextImg.class)){
                return;
            }
        }
    }    
}
