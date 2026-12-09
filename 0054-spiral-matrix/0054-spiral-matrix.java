class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int top = 0, left = 0, bottom = matrix.length - 1, right = matrix[0].length - 1;
        List<Integer> lst = new ArrayList<>();

        while(top <= bottom && right >= left ){
            for(int col = left ; col <= right ; col++){
                lst.add(matrix[top][col]);
            }
            top++;

            for(int row = top ; row <= bottom ; row++){
                lst.add(matrix[row][right]);
            }
            right--;

            if(top <= bottom){
            for(int col = right; col >= left ; col--){
                lst.add(matrix[bottom][col]);
            }
            bottom--;
            }
            if(left <= right){
            for(int row = bottom ; row >= top ; row--){
                lst.add(matrix[row][left]);
            }
            left++;
            }
        }

        return lst;

        // int top = 0, bottom = matrix.length, right = 0, left = matrix[0].length;
        // int i = 0 , j = 0;
        // List<Integer> lst = new ArrayList<>();
        // while(i >= top && i < bottom && j >= right && j < left){
        //     while( j < left){
        //         lst.add(matrix[i][j]);
        //         j++;
        //     }
        //     top++; j--; i++;

        //     while(i < bottom){
        //         lst.add(matrix[i][j]);
        //         i++;
        //     }
        //     left++; i--; j--;

        //     while(j >= right){
        //         lst.add(matrix[i][j]);
        //         j--;
        //     }
        //     bottom--; j++; i--;

        //     while(i >= top){
        //         lst.add(matrix[i][j]);
        //         i--;
        //     }
        //     right++; i--; j++;
            
        // }

        // return lst;
    }
}