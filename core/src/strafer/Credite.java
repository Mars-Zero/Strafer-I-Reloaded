package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.io.IOException;

public class Credite extends Poveste
{

   
    private long timp=0;
    GifImage background=new GifImage("FUNDALnivel1.gif");
    
    
    public Credite()
    {
        super(1200,600,1);

        //sterg save file-ul;
        File sv=new File("save\\save.txt");
       sv.delete();
        
        TextImg sfarsit=new TextImg("sfarsit.png",0,0,true);
        sfarsit.turn(90);
        addObject(sfarsit, 600, 300);
        Buton Continua=new Buton("ButonOk.png",new MeniuPrincipal());
        addObject(Continua, 600, 550);
        
        Buton butonSunet=new Buton(StartScreen.sunet);
        addObject(butonSunet, 30, 570);
    }
    
    private void text(){
        TextImg oare=new TextImg("oare.png",0,1,false);
       
        addObject(oare, 950, 1200);
        
    }
    public void act()
    {
        if(timp==0 ){
            text();
        
        }
       
            timp++;
        
        setBackground( background.getCurrentImage() );
    }
}

