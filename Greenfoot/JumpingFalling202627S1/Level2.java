import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Level2 extends World
{
    Tux2 tx = new Tux2();
    SimpleTimer t1 = new SimpleTimer();
    SimpleTimer t2 = new SimpleTimer();
    int bombSpawnTime1 = 1000 + Greenfoot.getRandomNumber(1000);
    
    public Level2()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 500, 1, false); 
        addObject(tx, 300, 440);
        addObject(new Portal2(), getWidth() - 40, 40);
        
        // bottom platform (y=480)
        for (int x = 0; x < 30; x++)
        {
            addObject(new Brick(), 10 + 20*x, 480);
        }
        
        // first platform (y=280)
        for (int x = 10; x < 30; x++)
        {
            addObject(new Brick(), 10 + 20*x, 400);
        }
        
        // second platform (y=180)
        for (int x = 0; x < 10; x++)
        {
            addObject(new Brick(), 10 + 20*x, 320);
        }
        
        for (int x = 20; x < 30; x++)
        {
            addObject(new Brick(), 10 + 20*x, 320);
        }
        
        // third platform (y=80)
        for (int x = 2; x < 20; x++)
        {
            addObject(new Brick(), 10 + 20*x, 240);
        }
        
        
        // four platform (y=80)
        for (int x = 0; x < 10; x++)
        {
            addObject(new Brick(), 10 + 20*x, 160);
        }
        
        for (int x = 15; x < 30; x++)
        {
            addObject(new Brick(), 10 + 20*x, 160);
        }
        
        // four platform (y=80)
        for (int x = 10; x < 30; x++)
        {
            addObject(new Brick(), 10 + 20*x, 80);
        }
        
        for (int x = 10; x < 30; x++)
        {
            addObject(new Brick(), 10 + 20*x, 80);
        }
        
    }
    
    public void act()
    {
        if (t1.millisElapsed() > bombSpawnTime1)
        {
            addObject(new Bomb(), 300, 0);
            t1.mark();
            bombSpawnTime1 = 1000 + Greenfoot.getRandomNumber(4000);
        }
                
    }
}
