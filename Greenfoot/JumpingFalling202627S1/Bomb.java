import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Bomb here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Bomb extends Actor
{
    int gr = 0;
    boolean onGround = false;
    int xSp = 4;

    public Bomb()
    {
        getImage().scale(20,20);
    }

    public void act()
    {
        // Horizontal movement
        turn(4);
        setLocation(getX() - xSp, getY());
        if (getX() < 5 || getX() > getWorld().getWidth() - 5)
        {
            xSp *= -1;
        }
        if (getY() > 410 && getX() > getWorld().getWidth() - 10)
        {
            getWorld().removeObject(this);
            return;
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
}
