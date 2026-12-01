public class ArrayOfLetters
{
    public static void main(String[] args)
    {
        char[][] myChars = new char[5][8];

        // Load the array with random uppercase letters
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