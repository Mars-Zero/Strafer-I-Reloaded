package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;
import java.io.IOException;
/**
 * Write a description of class Pierdere here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Pierdere extends Meniuri
{

    /**
     * Constructor for objects of class Pierdere.
     * 
     */
    //creez un gif pentru fundal
    GifImage background=new GifImage("FUNDALgameOver.gif");
    World lume;
    public Pierdere(int nivel)
    {
        //creez ecranul pentru cazul in care pierd
        super(1200,600,1);
        
        try{
                
            
               File sv=new File("save\\save.txt");
               if(!(sv.createNewFile()))
               {
               //am fisierul deja creat
               //altfel se creeaza automat
               ArrayList<String> save=new ArrayList<String>();//lista cu date salvate
               save=SaveSystem.Read(sv);//imi iau datele din fisier
             
               
               if(save!= null && save.size()>0){
                 //am un savefile
             
                      
                  lume= SaveSystem.lume(save.get(0));
                 
               
                  } 
               }

         
        }
        catch(Exception e)
        {
            //am o exceptie ce trebuie tratata
        }
        switch(nivel){
            case(0):
        {
            //daca sunt in nivelul in endless
            //adaug un buton pentru a incerca inca o data
            Buton Continua=new Buton("ButonOk.png",new Reguli1(2));
            addObject(Continua, 1100, 550);
            break;
        }
        case(1):{
            //daca sunt in nivelul 1
            //adaug un buton pentru a incerca inca o data
            Buton Continua=new Buton("ButonOk.png",new Reguli1(1));
            addObject(Continua, 1100, 550);
            break;
        }
        default:{//nivele>=2
            Buton Continua=new Buton("ButonOk.png", lume);
            addObject(Continua, 1100, 550);
            break;
        }
    }
}
    public void act(){
        //actualizez fundalul pentru fiecare frame al lumii
        setBackground(background.getCurrentImage());
    }
}
