import java.util.*;

class Solution {
    public int kthSmallest(int[][] matrix, int k) {

        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < matrix.length; i++) {//row
            for (int j = 0; j < matrix[0].length; j++) {//col

                list.add(matrix[i][j]);
            }
        }

        Collections.sort(list);

        return list.get(k - 1);
    }
}