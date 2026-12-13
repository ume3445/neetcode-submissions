/*
Alright so this question we need to return a boolean if the word is present or not.
The rules are very simple that the word needs ot be within a path in the board with horizontally or vertically neighboring cells

So first you find the first letter of the word and then you have some options to check from. You check if the second letter is in the neighboring blocks if not you just skip that letter and go on to searching the first letter. This is actually a very peak example of backtracking question in my opinion. You keep going down as you find the different options that you have and you keep checking those and if you don't find something you come back to the last fork.

So now the 4 questions
What am I building? That's the path.
What I am planning to do is have a boolean operator which will start with false and if it finds the first letter turn it to true but then if it never finds the complete word then you turn it to false back and then you go through this loop you could use a string but that is just extra memory
What are my choices right now? That becomes the loop, or the ifs.

I have 4 choices at every block up down left right. In 2d array terms with this you go through each row find the first letter like we have c here and then you have the option to go i-1 i+1 j-1 j+1

When is it complete? That's the base case, where you save a copy.
It is complete when you have the string's length to be equal to the word that you are searching for. I think the extra memory that I was talking about before should be used to make this problem easier
When is it dead? That's pruning, where you return early.
When everything in the array has been gone through and you don't find the word to be there or when you have gone through the options and you don't find ti


*/

class Solution {
    public boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (dfs(board, word, i , j , 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int r, int c, int k) {
    if (k == word.length()) {
        return true;
    }
    if (r < 0 || c < 0 || r >= board.length || c >= board[0].length) {
        return false;
    }
    if (board[r][c] != word.charAt(k)) {
    return false;
    }

    char temp = board[r][c];
    board[r][c] = '#';
    boolean found = dfs(board, word, r - 1, c, k + 1)
             || dfs(board, word, r + 1, c, k + 1)
             || dfs(board, word, r, c - 1, k + 1)
             || dfs(board, word, r, c + 1, k + 1);
    board[r][c] = temp;
    return found;
}
}
