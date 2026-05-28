import os
import sys

class SokobanGame:
    def __init__(self):
        self.level = 0
        self.levels = [
            [
                "########",
                "#      #",
                "# .@$  #",
                "#   $. #",
                "#  $ . #",
                "#      #",
                "########"
            ],
            [
                "#########",
                "#       #",
                "# @ $   #",
                "#   $.  #",
                "# . $ $.#",
                "#   $   #",
                "# . .   #",
                "#       #",
                "#########"
            ],
            [
                "##########",
                "#        #",
                "#  @$$   #",
                "#  ...   #",
                "#        #",
                "##########"
            ]
        ]
        self.reset_level()
    
    def reset_level(self):
        self.map = [list(row) for row in self.levels[self.level]]
        self.find_player()
    
    def find_player(self):
        for y, row in enumerate(self.map):
            for x, char in enumerate(row):
                if char == '@':
                    self.player_pos = (x, y)
                    return
    
    def draw(self):
        os.system('cls' if os.name == 'nt' else 'clear')
        for row in self.map:
            print(''.join(row))
        print("\n使用方向键或WASD移动，Q退出")
    
    def move(self, dx, dy):
        x, y = self.player_pos
        nx, ny = x + dx, y + dy
        
        if self.map[ny][nx] == '#':
            return False
        
        if self.map[ny][nx] == '$':
            bx, by = nx + dx, ny + dy
            if self.map[by][bx] == '#' or self.map[by][bx] == '$':
                return False
            self.map[by][bx] = '$'
            self.map[ny][nx] = '@'
            self.map[y][x] = ' '
            self.player_pos = (nx, ny)
            return True
        
        self.map[ny][nx] = '@'
        self.map[y][x] = ' '
        self.player_pos = (nx, ny)
        return True
    
    def check_win(self):
        for row in self.map:
            if '$' in row:
                return False
        return True
    
    def next_level(self):
        self.level += 1
        if self.level >= len(self.levels):
            return False
        self.reset_level()
        return True
    
    def run(self):
        while True:
            self.draw()
            
            if self.check_win():
                print("\n恭喜过关！")
                if not self.next_level():
                    print("🎉 恭喜通关所有关卡！")
                    break
                continue
            
            if sys.platform == 'win32':
                import msvcrt
                key = msvcrt.getch()
                if key == b'\x1b':
                    key = msvcrt.getch()
                    if key == b'[':
                        key = msvcrt.getch()
                        if key == b'A':
                            self.move(0, -1)
                        elif key == b'B':
                            self.move(0, 1)
                        elif key == b'C':
                            self.move(1, 0)
                        elif key == b'D':
                            self.move(-1, 0)
                elif key == b'w' or key == b'W':
                    self.move(0, -1)
                elif key == b's' or key == b'S':
                    self.move(0, 1)
                elif key == b'd' or key == b'D':
                    self.move(1, 0)
                elif key == b'a' or key == b'A':
                    self.move(-1, 0)
                elif key == b'q' or key == b'Q':
                    break
            else:
                import termios
                import tty
                fd = sys.stdin.fileno()
                old_settings = termios.tcgetattr(fd)
                try:
                    tty.setraw(sys.stdin.fileno())
                    key = sys.stdin.read(1)
                    if key == '\x1b':
                        key = sys.stdin.read(2)
                        if key == '[A':
                            self.move(0, -1)
                        elif key == '[B':
                            self.move(0, 1)
                        elif key == '[C':
                            self.move(1, 0)
                        elif key == '[D':
                            self.move(-1, 0)
                    elif key == 'w' or key == 'W':
                        self.move(0, -1)
                    elif key == 's' or key == 'S':
                        self.move(0, 1)
                    elif key == 'd' or key == 'D':
                        self.move(1, 0)
                    elif key == 'a' or key == 'A':
                        self.move(-1, 0)
                    elif key == 'q' or key == 'Q':
                        break
                finally:
                    termios.tcsetattr(fd, termios.TCSADRAIN, old_settings)

if __name__ == "__main__":
    game = SokobanGame()
    game.run()