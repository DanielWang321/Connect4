# connect4.py

import random

# Board constants
ROWS = 6
COLS = 7
PLAYER_PIECE = 'P'
COMPUTER_PIECE = 'C'
EMPTY_SLOT = ' '

def create_board():
    #Creates an empty 6x7 Connect4 board.
    return [[EMPTY_SLOT for _ in range(COLS)] for _ in range(ROWS)]

def display_board(board):
    #Displays the board in a user-friendly format.
    print(" 1 2 3 4 5 6 7")
    print("---------------")
    for r in reversed(range(ROWS)):
        row_str = "|"
        for c in range(COLS):
            row_str += board[r][c] + "|"
        print(row_str)
    print("---------------")

def drop_piece(board, row, col, piece):
    #Places a piece on the board at the specified location.
    board[row][col] = piece

def is_valid_location(board, col):
    #Checks if a chosen column is not full.
    return board[ROWS - 1][col] == EMPTY_SLOT

def get_next_open_row(board, col):
    #Finds the next available row in a given column.
    for r in range(ROWS):
        if board[r][col] == EMPTY_SLOT:
            return r
    return -1 # Should not happen if is_valid_location is called first

def check_winner(board, piece):
    #Checks if the given piece has won the game.
    # Check horizontal win
    for c in range(COLS - 3):
        for r in range(ROWS):
            if all(board[r][c + i] == piece for i in range(4)):
                return True
    # Check vertical win
    for c in range(COLS):
        for r in range(ROWS - 3):
            if all(board[r + i][c] == piece for i in range(4)):
                return True
    # Check positive diagonal win (/)
    for c in range(COLS - 3):
        for r in range(3, ROWS):
            if all(board[r - i][c + i] == piece for i in range(4)):
                return True
    # Check negative diagonal win (\)
    for c in range(COLS - 3):
        for r in range(ROWS - 3):
            if all(board[r + i][c + i] == piece for i in range(4)):
                return True
    return False

def is_board_full(board):
    #Checks if the board is full, resulting in a tie.
    return EMPTY_SLOT not in board[ROWS - 1]

def player_turn(board):
    #Handles all logic for the player's turn.
    while True:
        try:
            col = int(input(f"Player {PLAYER_PIECE}, choose a column (1-{COLS}): ")) - 1
            if 0 <= col < COLS:
                if is_valid_location(board, col):
                    row = get_next_open_row(board, col)
                    drop_piece(board, row, col, PLAYER_PIECE)
                    break
                else:
                    print("This column is full. Please choose another one.")
            else:
                print(f"Invalid column. Please enter a number between 1 and {COLS}.")
        except ValueError:
            print("Invalid input. Please enter a number.")

def computer_turn(board):
    #Handles the computer's turn by choosing a random valid column.
    valid_cols = [c for c in range(COLS) if is_valid_location(board, c)]
    col = random.choice(valid_cols)
    row = get_next_open_row(board, col)
    drop_piece(board, row, col, COMPUTER_PIECE)
    print(f"Computer {COMPUTER_PIECE} chose column {col + 1}")

def main():
    #Main game loop to run Connect4.
    board = create_board()
    game_over = False
    turn_is_player = True

    while not game_over:
        display_board(board)

        if turn_is_player:
            player_turn(board)
            if check_winner(board, PLAYER_PIECE):
                display_board(board)
                print(f"Congratulations! Player {PLAYER_PIECE} wins!")
                game_over = True
        else:
            computer_turn(board)
            if check_winner(board, COMPUTER_PIECE):
                display_board(board)
                print(f"Computer {COMPUTER_PIECE} wins! Better luck next time.")
                game_over = True
        
        if not game_over and is_board_full(board):
            display_board(board)
            print("The game is a tie!")
            game_over = True

        turn_is_player = not turn_is_player

if __name__ == "__main__":
    main()