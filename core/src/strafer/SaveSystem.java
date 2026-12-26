package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;
/**
 * Write a description of class SaveSystem here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class SaveSystem extends Utilitati
{
    
    /**
     * Act - do whatever the SaveSystem wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public static World lume(String str){
        //functia returneaza dintr-un string tipul de lume
        switch(str){
        case "Introducere()":{
              return new Introducere();  
        }
        case "IntroducerePlaneta()":{
              return new IntroducerePlaneta();  
        }
        case "IntroducerePlaneta2()":{
              return new IntroducerePlaneta2();  
        }
        case "Reguli2()":{
              return new Reguli2();  
        }
        case "Nivel2_0()":{
              return new Nivel2_0();  
        }
        case "Nivel2_1()":{
              return new Nivel2_1();  
        }
        case "Nivel2_3()":{
              return new Nivel2_3();  
        }
        case "Nivel2_5()":{
              return new Nivel2_5();  
        }
        case "Nivel2_7()":{
              return new Nivel2_7();  
        }
        case "Nivel3_1()":{
              return new Nivel3_1();  
        }
        case "Nivel3_2()":{
              return new Nivel3_2();  
        }
        case "Nivel3_3()":{
              return new Nivel3_3();  
        }
        case "Nivel3_4()":{
              return new Nivel3_4();  
        }
        case "Nivel4_2()":{
              return new Nivel4_2();
        }
        case "BossFight()":{
              return new BossFight();
        }
       
        
        default:{
            return new MeniuPrincipal();
        }
    }
     
    }
    public static void SaveFile(File SaveLocation,ArrayList<String> TextToSave)
    {
        //portat: salvarea merge in preferintele libGDX (vezi File.java), cate un element pe linie
        String text="";
        for(int i=0; i<TextToSave.size(); i++)
        {
            text+=TextToSave.get(i)+"\n";
        }
        SaveLocation.write(text);
    }

    public static ArrayList<String> Read(File FileToRead)
    {
        ArrayList<String> TXTData = new ArrayList<String>();//lista cu elem citite
        String text=FileToRead.read();
        while(text.indexOf('\n')>=0)
        {
            TXTData.add(text.substring(0,text.indexOf('\n')));
            text=text.substring(text.indexOf('\n')+1);
        }
        return TXTData;
    }

    public void act() 
    {
        // Add your action code here.
    }    
}
