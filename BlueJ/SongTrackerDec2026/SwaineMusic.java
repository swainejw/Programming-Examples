import java.util.ArrayList;
import java.util.Scanner;

public class SwaineMusic
{
    static ArrayList<Song> mySongs = new ArrayList<>();
    static Scanner s = new Scanner(System.in);
    
    public static void main(String[] args)
    {
        showMenu();
        int choice = Integer.parseInt(s.nextLine());
        while (choice != 3)
        {
            if (choice == 1)
            {
                System.out.print("Title? ");
                String t = s.nextLine();
                System.out.print("Band? ");
                String b = s.nextLine();
                System.out.print("Album? ");
                String a = s.nextLine();
    
                Song so = new Song(t, b, a);
                mySongs.add(so);
                
                System.out.println("Added!");
            }
            else if (choice == 2)
            {
                for (int x = 0; x < mySongs.size(); x++)
                {
                    System.out.println(mySongs.get(x).getTitle() + " " + mySongs.get(x).getBand());
                }
            }
            
            showMenu();
            choice = Integer.parseInt(s.nextLine());
        }
        System.out.println("Thanks for using SwaineMusic!");
    }

    public static void showMenu()
    {
        // Show Menu
        System.out.println("Welcome!  What do you want to do?");
        System.out.println("1. Add a song.");
        System.out.println("2. Show all songs.");
        System.out.println("3. Quit.");
    }

    
}