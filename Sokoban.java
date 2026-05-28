import java.util.Scanner;

public class Sokoban {
    public static void main(String[] args) {
        char[][] map = {
            "########".toCharArray(),
            "#      #".toCharArray(),
            "# $ $  #".toCharArray(),
            "# .@.  #".toCharArray(),
            "#  $$ #".toCharArray(),
            "#  .  #".toCharArray(),
            "########".toCharArray()
        };
        
        int playerX = 3, playerY = 3;
        Scanner scanner = new Scanner(System.in);
        int boxesOnTarget = 0, totalTargets = 0;
        
        for (char[] row : map) {
            for (char c : row) {
                if (c == '.') totalTargets++;
            }
        }
        
        System.out.println("=== 推箱子游戏 ===");
        System.out.println("操作: W(上) A(左) S(下) D(右) R(重置) Q(退出)");
        System.out.println("目标: 将所有 $ 推到 . 位置");
        
        while (true) {
            System.out.println("\n当前状态:");
            for (int i = 0; i < map.length; i++) {
                for (int j = 0; j < map[i].length; j++) {
                    if (i == playerY && j == playerX) {
                        System.out.print('@');
                    } else {
                        System.out.print(map[i][j]);
                    }
                }
                System.out.println();
            }
            
            boxesOnTarget = 0;
            for (char[] row : map) {
                for (char c : row) {
                    if (c == '*') boxesOnTarget++;
                }
            }
            
            if (boxesOnTarget == totalTargets) {
                System.out.println("\n恭喜! 你赢了!");
                break;
            }
            
            System.out.print("剩余箱子: " + boxesOnTarget + "/" + totalTargets + " > ");
            String input = scanner.nextLine().toUpperCase();
            
            if (input.equals("Q")) {
                System.out.println("游戏退出");
                break;
            }
            
            if (input.equals("R")) {
                map = new char[][] {
                    "########".toCharArray(),
                    "#      #".toCharArray(),
                    "# $ $  #".toCharArray(),
                    "# .@.  #".toCharArray(),
                    "#  $$ #".toCharArray(),
                    "#  .  #".toCharArray(),
                    "########".toCharArray()
                };
                playerX = 3;
                playerY = 3;
                System.out.println("游戏已重置");
                continue;
            }
            
            int dx = 0, dy = 0;
            switch (input) {
                case "W": dy = -1; break;
                case "S": dy = 1; break;
                case "A": dx = -1; break;
                case "D": dx = 1; break;
                default: System.out.println("无效输入"); continue;
            }
            
            int newX = playerX + dx;
            int newY = playerY + dy;
            
            if (map[newY][newX] == '#') continue;
            
            if (map[newY][newX] == '$' || map[newY][newX] == '*') {
                int boxNewX = newX + dx;
                int boxNewY = newY + dy;
                
                if (map[boxNewY][boxNewX] == '#' || map[boxNewY][boxNewX] == '$' || map[boxNewY][boxNewX] == '*') {
                    continue;
                }
                
                char boxOld = map[newY][newX];
                char boxNewCell = map[boxNewY][boxNewX];
                
                map[newY][newX] = (boxOld == '*') ? '.' : ' ';
                map[boxNewY][boxNewX] = (boxNewCell == '.') ? '*' : '$';
            }
            
            if (map[newY][newX] == '.' || map[newY][newX] == ' ') {
                if (map[playerY][playerX] == '@') {
                    map[playerY][playerX] = ' ';
                } else if (map[playerY][playerX] == '+') {
                    map[playerY][playerX] = '.';
                }
                
                if (map[newY][newX] == ' ') {
                    map[newY][newX] = '@';
                } else if (map[newY][newX] == '.') {
                    map[newY][newX] = '+';
                }
                
                playerX = newX;
                playerY = newY;
            }
        }
        scanner.close();
    }
}
