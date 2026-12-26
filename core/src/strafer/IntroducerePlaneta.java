package strafer;

import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class IntroducerePlaneta here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class IntroducerePlaneta extends Poveste
{

    /**
     * Constructor for objects of class IntroducerePlaneta.
     * 
     */
    private long startTime;//momentul cand intru in lume
    public IntroducerePlaneta()
    {
        super(1200,600,1);//initializez lumea
        prepare();
    }
    public void prepare(){
        
        addObject(new NavaTr("nava.gif"), 180,300);//adaug nava pentru pseudo-animatie
        startTime=Ceas.acum();//initializez timpul de start
    }
    
    GifImage background=new GifImage("FUNDALnivel1.gif");//creez giful pentru fundal
    public void act()
    {  
        setBackground( background.getCurrentImage() );//actualizez fundalul
        long timpCurent=Ceas.acum();//imi iau o val pt timpul actual
        if((timpCurent-startTime)%100==0){
            addObject( new Indestruct(),1150,Greenfoot.getRandomNumber(550));
            //adaug cate un asteroid indestructibil
        }
        if(timpCurent-startTime==600)
        {
            addObject( new Indestruct(),1150,300);//adaug un asteroid indestructibil pe y-ul cu nava ca sa fiu sigur ca loveste nava
        }
    }
}
