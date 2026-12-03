import greenfoot.*;

public class Tux2 extends Actor
{
    int gr = 0;
    int jumpStrength = -18;
    boolean onGround = false;

    public Tux2()
    {
        getImage().scale(30, 40);
    }
    public void act()
    {
        // Horizonal movement
        mvLeftRight();

        // Jump if you can
        if (Greenfoot.isKeyDown("space") && onGround)
        {
            gr = jumpStrength;
            onGround = false;
        }

        // Vertical movement
        setLocation(getX(), getY() + gr);

        // Check platform collisions (lots to look at here)
        checkPlatforms();

        // Apply gravity if not on ground
        if (onGround == false)
        {
            gr++;
        }

        // Check for balloon intersection
        checkBalloon();
        
    }

    public void checkPlatforms()
    {
        Brick b = (Brick) getOneIntersectingObject(Brick.class);
        // if you DID hit a brick, we need to know - going up OR down.
        if (b != null)
        {
            // Landing on a platform (going down)
            if (gr > 0)
            {
                // As long as you're intersecting with the brick, move up
                // until you're not
                while (b != null)
                {
                    setLocation(getX(), getY() - 1);
                    b = (Brick) getOneIntersectingObject(Brick.class);
                }

                gr = 0;
                onGround = true;
            }

            // Hitting the underside of a platform (hitting your head)
            else if (gr < 0)
            {
                // As long as you're intersecting with the brick, move down
                // until you're not
                while (b != null)
                {
                    setLocation(getX(), getY() + 1);
                    b = (Brick) getOneIntersectingObject(Brick.class);
                }

                gr = 0;
                onGround = false;
            }
        }
        else
        {
            // if you DID NOT hit a brick, is there a brick right below you?
            // This is a test to see if you're "standing" on a platform
            Brick below = (Brick) getOneObjectAtOffset(
                0, getImage().getHeight() / 2 + 1, Brick.class
            );

            // if there is a brick below you, be still
            if (below != null)
            {
                gr = 0;
                onGround = true;
            }
            else // if not, you're not on the ground - keep falling
            {
                onGround = false;
            }
        }
    }

    public void mvLeftRight()
    {
        if (Greenfoot.isKeyDown("right"))
        {
            setLocation(getX() + 5, getY());
            if (getX() > getWorld().getWidth())
            {
                setLocation(0, getY());
            }
        }

        if (Greenfoot.isKeyDown("left"))
        {
            setLocation(getX() - 5, getY());
            if (getX() < 0)
            {
                setLocation(getWorld().getWidth(), getY());
            }
        }
    }
    
    public void checkBalloon()
    {
        // Remove balloon if touching one
        Balloon bal1 = (Balloon) getOneIntersectingObject(Balloon.class);
        if (bal1 != null)
        {
            setLocation(300, 440);
            getWorld().removeObject(bal1);
        }
        
        // Remove balloon if touching one
        Bomb b = (Bomb) getOneIntersectingObject(Bomb.class);
        if (b != null)
        {
            setLocation(300, 440);
            getWorld().removeObject(b);
        }
        
        Portal2 p = (Portal2) getOneIntersectingObject(Portal2.class);
        if (p != null)
        {
            Greenfoot.setWorld(new WinWorld());
        }
    }
}
