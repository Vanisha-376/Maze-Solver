import java.util.*;

public class MazeSolver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter maze size (rows cols):");
        int rows = sc.nextInt(), cols = sc.nextInt();
        int[][] maze = new int[rows][cols];
        System.out.println("Enter the maze grid (0 = path open, 1 = wall):");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                maze[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter START position (row col):");
        int[] start = {sc.nextInt(), sc.nextInt()};
        System.out.println("Enter EXIT position (row col):");
        int[] end = {sc.nextInt(), sc.nextInt()};
           if (maze[start[0]][start[1]] == 1) {
            System.out.println("Start position is a wall! You cannot enter the maze.");
            return;
        }
        if (maze[end[0]][end[1]] == 1) {
            System.out.println("Exit position is a wall! You cannot reach the goal.");
            return;
        }
        Queue<List<int[]>> queue = new LinkedList<>();
        List<int[]> firstPath = new ArrayList<>();
        firstPath.add(start);
        queue.add(firstPath);

        boolean[][] visited = new boolean[rows][cols];
        visited[start[0]][start[1]] = true;


        int[][] moves = {{0,1},{1,0},{0,-1},{-1,0}};

        while (!queue.isEmpty()) {
            List<int[]> path = queue.poll();
            int[] current = path.get(path.size()-1); 
            int rowNow = current[0], colNow = current[1];

            if (rowNow == end[0] && colNow == end[1]) {
                System.out.println("Path found! Follow these steps:");
                for (int i = 0; i < path.size(); i++) {
                    int[] spot = path.get(i);
                    System.out.print("(" + spot[0] + "," + spot[1] + ")");
                    if (i < path.size()-1) System.out.print(" -> ");
                }
                System.out.println("\nYou reached the exit!Congrats");
                return;
            }

            for (int[] move : moves) {
                int newRow = rowNow + move[0], newCol = colNow + move[1];
                if (newRow >= 0 && newRow < rows && newCol >= 0 && newCol < cols &&
                    maze[newRow][newCol] == 0 && !visited[newRow][newCol]) {
                    visited[newRow][newCol] = true;
                    List<int[]> newPath = new ArrayList<>(path);
                    newPath.add(new int[]{newRow, newCol});
                    queue.add(newPath);
                }
            }
        }

        System.out.println("No path found. Try another maze!");
    }
}
