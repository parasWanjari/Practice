package io.java.practice.DSAPractice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ArrayPractice {

    public static List<Integer> printMatrixInSpiral(int[][] matrix) {

        List<Integer> ansList = new ArrayList<>();

        int n = matrix.length;   // number of rows
        int m = matrix[0].length;    // number of columns;

        int top = 0;
        int left = 0;
        int bottom = n - 1;     // rows-1
        int right = m - 1;      // columns -1

        //System.out.println(bottom + " " + right);

        while (top <= bottom && left <= right) {

            for (int i = left; i <= right; i++) {
                ansList.add(matrix[top][i]);
            }
            top++;

            for (int i = top; i <= bottom; i++) {
                ansList.add(matrix[i][right]);
            }
            right--;

            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    ansList.add(matrix[bottom][i]);
                }
                bottom--;
            }

            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    ansList.add(matrix[i][left]);
                }
                left++;
            }
        }
        return ansList;
    }

    public static int findDuplicate(int[] nums) {

        Map<Integer, Integer> mpp = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            if (mpp.containsKey(nums[i])) {
                mpp.put(nums[i], mpp.get(nums[i]) + 1);
            } else {
                mpp.put(nums[i], 1);
            }
        }

        for (Map.Entry<Integer, Integer> map : mpp.entrySet()) {
            if (map.getValue() == 2) {
                return map.getKey();
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}};

        //ctrl + alt + v
        List<Integer> integerList = printMatrixInSpiral(matrix);
        System.out.println(integerList);
    }
}
