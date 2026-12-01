import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class MyWorld extends World
{
    Tux tx = new Tux();
    SimpleTimer t = new SimpleTimer();
    
    public MyWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 500, 1, false); 
        addObject(tx, 300, 440);
        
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
        if (t.millisElapsed() > 1000)
        {
            addObject(new Balloon(), 800, Greenfoot.getRandomNumber(100));
            t.mark();
        }
    }
}
