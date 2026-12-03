import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Level1 extends World
{
    Tux tx = new Tux();
    SimpleTimer t1 = new SimpleTimer();
    SimpleTimer t2 = new SimpleTimer();
    SimpleTimer t3 = new SimpleTimer();
    Counter clock = new Counter();
    int balloonSpawnTime1 = 1000 + Greenfoot.getRandomNumber(1000);
    int balloonSpawnTime2 = 500 + Greenfoot.getRandomNumber(2000);
    
    public Level1()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 500, 1, false); 
        addObject(tx, 300, 440);
        addObject(clock, 60, 40);
        addObject(new Portal(), getWidth()/2, 40);
        
        // bottom platform (y=480)
        for (int x = 0; x < 30; x++)
        {
            addObject(new Brick(), 10 + 20*x, 480);
        }
        
        // first platform (y=280)
        for (int x = 5; x < 25; x++)
        {
            addObject(new Brick(), 10 + 20*x, 350);
        }
        
        // second platform (y=180)
        for (int x = 0; x < 10; x++)
        {
            addObject(new Brick(), 10 + 20*x, 230);
        }
        
        for (int x = 20; x < 30; x++)
        {
            addObject(new Brick(), 10 + 20*x, 230);
        }
        
        // third platform (y=80)
        for (int x = 5; x < 25; x++)
        {
            addObject(new Brick(), 10 + 20*x, 100);
        }
        
        
    }
    
    public void act()
    {
        if (t1.millisElapsed() > balloonSpawnTime1)
        {
            addObject(new Balloon(), 800, 400 + Greenfoot.getRandomNumber(getHeight() + 200));
            t1.mark();
            balloonSpawnTime1 = 1000 + Greenfoot.getRandomNumber(1000);
        }
        
        if (t2.millisElapsed() > balloonSpawnTime2)
        {
            addObject(new Balloon2(), -100, 300 + Greenfoot.getRandomNumber(getHeight() + 100));
            t2.mark();
            balloonSpawnTime2 = 500 + Greenfoot.getRandomNumber(1000);
        }
        
        if (t3.millisElapsed() > 100)
        {
            clock.add(1);
            t3.mark();
        }
    }
}
