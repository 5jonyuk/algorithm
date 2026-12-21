package lv2;

import java.util.Arrays;

public class 귤_고르기_marked {
    private int[] init(int[] tangerine) {
        int max = Arrays.stream(tangerine).max().getAsInt();
        int[] arr = new int[max + 1];

        for (int i = 0; i < tangerine.length; i++) {
            arr[tangerine[i]]++;
        }

        return arr;
    }

    public int solution(int k, int[] tangerine) {
        int[] countArr = init(tangerine);

        Arrays.sort(countArr);

        if (k == 1) {
            return 1;
        }

        for (int i = countArr.length - 1; i >= 1; i--) {
            if (k - countArr[i] <= 0) {
                return countArr.length - i;
            }

            k -= countArr[i];
        }

        return -1;
    }
}
