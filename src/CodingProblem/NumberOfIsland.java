package CodingProblem;

/**
 Given an m x n 2D binary grid grid which represents a map of '1's (land) and '0's (water), return the number of islands.

An island is surrounded by water and is formed by connecting adjacent lands horizontally or vertically. You may assume all four edges of the grid are all surrounded by water.

 

Example 1:

Input: grid = [
  ["1","1","1","1","0"],
  ["1","1","0","1","0"],
  ["1","1","0","0","0"],
  ["0","0","0","0","0"]
]
Output: 1
 */
public class NumberOfIsland {
public int numIslands(char[][] grid) {
        int count = 0;
        for(int i=0; i<grid.length; i++){
            for(int j =0; j<grid[i].length; j++){
                if(grid[i][j]=='1'){
                     count++;
                    isLands( grid, i, j);
                }
            }
        }
        return count;
    }
    public void isLands(char[][] grid, int i, int j){
        if(i<0 || i>grid.length-1 || j<0 || j> grid[i].length-1){
            return;
        }
        if(grid[i][j]=='1'){
            grid[i][j]='0';
        }
        else{
            return;
        }
        isLands(grid, i-1, j);
        isLands(grid, i+1, j);
        isLands(grid, i, j-1);
        isLands(grid,i,j+1);
    }
    
}