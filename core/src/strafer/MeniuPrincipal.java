package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;
import java.io.IOException;
/**
 * Write a description of class MeniuPrincipal here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MeniuPrincipal extends Meniuri
{

    /**
     * Constructor for objects of class MeniuPrincipal.
     * 
     */
    //meniul principal
    public MeniuPrincipal()
    {    
        
        super(1200, 600, 1);//initializez lumea
        GreenfootImage background=new GreenfootImage("FUNDALreguli.png");//imi pun fundalul
        setBackground(background);
        Buton StartJoc=new Buton("Story.png","Story1.png",new Introducere());//am buton pentru poveste
        addObject(StartJoc, 600, 300);
        Buton Endless=new Buton("EndlessS.png","EndlessS1.png",new Reguli1(2));//am buton pentru reguli
        addObject(Endless, 600, 400);
        Buton exit=new Buton("Exit.png","Exit1.png");
        addObject(exit, 600, 500);
        
        File dir=new File("save");// fisierul de save
        try{
           if(!(dir.mkdir()))
           {
               File sv=new File("save\\save.txt");
               if(!(sv.createNewFile()))
               {
               //am fisierul deja creat
               //altfel se creeaza automat
               ArrayList<String> save=new ArrayList<String>();//lista cu date salvate
               save=SaveSystem.Read(sv);//imi iau datele din fisier
               //showText("Save:"+save,600,50);
               if(save!= null && save.size()>0){
                 //am un savefile
                 //showText("Primul element:"+save.get(0),600,100);
                 if(save.size()>1)
                 {
                     //am viata si elemente in set
                     Astroneer.hp=Integer.parseInt(save.get(1));
                     for(int i=2; i<save.size(); i++)
                     {
                         Astroneer.iteme.add(save.get(i));
                     }
                 }
                 
                 
                 Buton continua=new Buton("ButonOk.png",SaveSystem.lume(save.get(0)));//creez buton spre lumea salvata
                 addObject(continua, 600, 200);
                  } 
               }

           }
        }
        catch(Exception e)
        {
            //am o exceptie ce trebuie tratata
        }
        
        Buton butonSunet=new Buton(StartScreen.sunet);
        addObject(butonSunet, 30, 570);
    }
    
}
