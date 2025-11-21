public class Board
{  
  private static String[] tileValues = {"lion", "lion",
                                        "penguin", "penguin",
                                        "dolphin", "dolphin",
                                        "fox", "fox",
                                        "monkey", "monkey",
                                        "turtle", "turtle"}; 
  private Tile[][] gameboard = new Tile[3][4];

  public Board()
  {
    int tileCount = 0;
    for (int r = 0; r < gameboard.length; r++)
    {
      for (int c = 0; c < gameboard[r].length; c++)
      {
        gameboard[r][c] = new Tile(tileValues[tileCount]);
        tileCount++;
      }
    }
  }

  public String toString()
  {
    String result = "";
    for (Tile[] row : gameboard)
    {
      for (Tile t : row)
      {
        if (t.isShowingValue())
          result += t.getValue() + "\t";
        else
          result += t.getHidden() + "\t";
      }
      result += "\n";
    }
    return result;
  }

  public boolean allTilesMatch()
  {
    for (Tile[] row : gameboard)
      for (Tile t : row)
        if (!t.matched())
          return false;
    return true;
  }

  public void showValue(int row, int column)
  {
    gameboard[row][column].show();
  }

  public String checkForMatch(int row1, int col1, int row2, int col2)
  {
    Tile t1 = gameboard[row1][col1];
    Tile t2 = gameboard[row2][col2];

    if (t1.equals(t2))
    {
      t1.foundMatch();
      t2.foundMatch();
      return "Tiles match!";
    }
    else
    {
      t1.hide();
      t2.hide();
      return "Not a match.";
    }
  }

  public boolean validateSelection(int row, int col)
  {
    if (row < 0 || row >= gameboard.length)
      return false;
    if (col < 0 || col >= gameboard[0].length)
      return false;
    if (gameboard[row][col].matched())
      return false;
    return true;
  }
}
