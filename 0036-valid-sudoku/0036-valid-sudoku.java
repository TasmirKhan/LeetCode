class Solution {
    public boolean isValidSudoku(char[][] board) {
        int n = board.length;

        for(int i = 0 ; i < 9 ; i++){
            Set<Character> set = new HashSet<>();
            for(int row = 0 ; row < 9 ; row++){
                if(board[row][i] == '.') continue;
                if(set.contains(board[row][i])) return false;
                set.add(board[row][i]);
            }

            Set<Character> set2 = new HashSet<>();
            for(int col = 0 ; col < 9 ; col++){
                if(board[i][col] == '.') continue;
                if(set2.contains(board[i][col])) return false;
                set2.add(board[i][col]);
            }
        }

        for(int i = 0 ; i <= 6 ; i+=3){
            Set<Character> set = new HashSet<>();
            for(int row = i; row <= i+2 ; row++){
                for(int col = 0 ; col <= 2 ; col++){
                    if(board[row][col] == '.')continue;
                    if(set.contains(board[row][col]))return false;
                    set.add(board[row][col]);
                }
            }

            Set<Character> set2 = new HashSet<>();
            for(int row = i; row <= i+2 ; row++){
                for(int col = 3 ; col <= 5 ; col++){
                    if(board[row][col] == '.')continue;
                    if(set2.contains(board[row][col]))return false;
                    set2.add(board[row][col]);
                }
            }

            Set<Character> set3 = new HashSet<>();
            for(int row = i; row <= i+2 ; row++){
                for(int col = 6 ; col <= 8 ; col++){
                    if(board[row][col] == '.')continue;
                    if(set3.contains(board[row][col]))return false;
                    set3.add(board[row][col]);
                }
            }


        }


        return true;
        // for(int i = 0 ; i < n ; i++){
        //     boolean[] arr = new boolean[10];
        //     // row check
        //     for(int row = i ; row < 9 ; row++){
        //         if(board[row][i] == '.')continue;
        //         else{
        //             int x = board[row][i] - '0';
        //             if(arr[x]) return false;
        //             else{ arr[x] = true; }
        //         }
        //     }

        //     // column check
        //     arr = new boolean[10];
        //     for(int col = i ; col < 9 ; col++){
        //         if(board[i][col] == '.')continue;
        //         else{
        //             int x = board[i][col] - '0';
        //             if(arr[x]) return false;
        //             else{ arr[x] = true; }
        //         }
        //     }

        // }
        // return true;
    }
}