import java.util.ArrayList;

public class Arrays
{
    public static void main(String[] args)
    {
        Integer[] example = new Integer[8];
        int[] example2 = new int[8];
        example[4];
        
        ArrayList<Integer> example3 = new ArrayList<>();
        example3.get(4);
        
        
        // int[] example = new int[8];
        
        // for (int i = 0; i < 8; i++)
        // {
            // example[i] = i+1;
        // }
        
        // for (int i = 0; i < 8; i++)
        // {
            // System.out.println(example[i]);
        // }
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        int[][] myNums = new int[2][4];
        
        int count = 55;
        for (int x = 0; x < 2; x++)
        {
            for (int y = 0; y < 4; y++)
            {
                myNums[x][y] = count;
                count+=10;
            }
        }
        
        for (int x = 0; x < 2; x++)
        {
            for (int y = 0; y < 4; y++)
            {
                System.out.print(myNums[x][y] + " ");
            }
            System.out.println();
        }
    }
}