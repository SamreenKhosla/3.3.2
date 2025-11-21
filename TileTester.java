/*
 * Activity 3.3.1
 */
public class TileTester
{
  private static String[] tileValues =
  { "lion", "lion",
    "penguin", "penguin",
    "dolphin", "dolphin",
    "fox", "fox",
    "monkey", "monkey",
    "turtle", "turtle" }; 

  public static void main(String[] args)
  {
    // Step 3: create 3x4 gameboard
    Tile[][] gameboard = new Tile[3][4];

    // Step 4: fill with tileValues using counter
    int tileCount = 0;
    for (int r = 0; r < gameboard.length; r++)
    {
      for (int c = 0; c < gameboard[r].length; c++)
      {
        gameboard[r][c] = new Tile(tileValues[tileCount]);
        tileCount++;
      }
    }

    // Step 6: display gameboard contents
    for (int r = 0; r < gameboard.length; r++)
    {
      for (int c = 0; c < gameboard[r].length; c++)
      {
        System.out.print(gameboard[r][c] + " ");
      }
      System.out.println();
    }
  }
}
