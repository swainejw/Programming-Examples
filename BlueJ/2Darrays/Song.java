public class Song
{
    // Instance variables - replace the example below with your own
    private String title;
    private String band;
    private String album;
    private double length;
    private int rating;
    private String genre;

    // Constructor for objects of class Song
    public Song(String ti, String ba, String al)
    {
        title = ti;
        band = ba;
        album = al;
    }
    
    // Constructor for objects of class Song
    public Song(String ti)
    {
        title = ti;
    }

    // Method
    public String getTitle()
    {
        return title;
    }
    
    public String getBand()
    {
        return band;
    }
}