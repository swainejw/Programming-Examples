public class JaggedArray
{
    public static void main(String[] args)
    {
        char[][] myChars = new char[5][];

        // Create rows of different lengths
        myChars[0] = new char[3];
        myChars[1] = new char[7];
        myChars[2] = new char[2];
        myChars[3] = new char[8];
        myChars[4] = new char[5];

        // Load with random uppercase letters
        for (int row = 0; row < myChars.length; row++)
        {
            for (int col = 0; col < myChars[row].length; col++)
            {
                myChars[row][col] = (char)((int)(Math.random() * 26) + 65);
            }
        }

        // Print the array
        for (int row = 0; row < myChars.length; row++)
        {
            for (int col = 0; col < myChars[row].length; col++)
            {
                System.out.print(myChars[row][col] + " ");
            }
            System.out.println();
        }
    }
}