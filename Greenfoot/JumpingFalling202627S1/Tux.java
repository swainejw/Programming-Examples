import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Tux extends Actor
{
    int gr = 0;
    boolean onGround = true;
    
    public void act()
    {
        // allow user to move Tux L and R
        mvLeftRight();
        
        // is the user trying to jump?
        if (Greenfoot.isKeyDown("space") && onGround)
        {
            // set y move variable to -20
            gr = -20;
            onGround = false;
        }
        
        // move in the y-direction by 'gr' (remember that
        // gr is 0 if we're on the platform)
        setLocation(getX() , getY() + gr);
        // keep adding 1 to gr (remember, it resets to 
        // 0 if on the platform)
        gr++;
        
        checkBalloon();
        checkBrick();
        
    }
    
    public void mvLeftRight()
    {
        if (Greenfoot.isKeyDown("right"))
        {
            setLocation(getX() + 5, getY());
        }
        if (Greenfoot.isKeyDown("left"))
        {
            setLocation(getX() - 5, getY());
        }
    }
    
    public void checkBalloon()
    {
        // did Tux hit a balloon
        Balloon bal = (Balloon) getOneIntersectingObject(Balloon.class);
        if (bal != null)
        {
            getWorld().removeObject(bal);
        }
    }
    
    public void checkBrick()
    {
        // did Tux hit a brick?
        Brick b = (Brick) getOneIntersectingObject(Brick.class);
        if (b != null)
        {
            gr = 0;
            onGround = true;
        }
    }
}
