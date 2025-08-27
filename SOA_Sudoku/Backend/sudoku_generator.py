import random
import math

def generate_sudoku(n):
    base = int(math.sqrt(n))
    board = [[0 for _ in range(n)] for _ in range(n)]

    def is_valid(board, row, col, num):
        for i in range(n):
            if board[row][i] == num or board[i][col] == num:
                return False
        start_row, start_col = row - row % base, col - col % base
        for i in range(start_row, start_row + base):
            for j in range(start_col, start_col + base):
                if board[i][j] == num:
                    return False
        return True

    def solve(board):
        for row in range(n):
            for col in range(n):
                if board[row][col] == 0:
                    numbers = list(range(1, n+1))
                    random.shuffle(numbers)
                    for num in numbers:
                        if is_valid(board, row, col, num):
                            board[row][col] = num
                            if solve(board):
                                return True
                            board[row][col] = 0
                    return False
        return True

    solve(board)
    return board

