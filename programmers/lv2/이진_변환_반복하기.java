package lv2;

import java.util.*;

public class 이진_변환_반복하기 {
    private String generateBinary(int length) {

        Deque<Integer> stack = new ArrayDeque<>();
        String binary = "";

        while (length > 0) {
            stack.push(length % 2);
            length /= 2;
        }

        while (!stack.isEmpty()) {
            binary += stack.pop();
        }

        return binary;
    }

    private String removeZero(String s) {
        return s.replaceAll("0", "");
    }

    public int[] solution(String s) {
        int zeroCount = 0;

        int i = 0;
        while (!s.equals("1")) {
            int originalLength = s.length();
            s = removeZero(s);
            int removeAfterLength = s.length();
            zeroCount += originalLength - removeAfterLength;
            s = generateBinary(removeAfterLength);
            i++;
        }

        return new int[] { i, zeroCount };
    }
}
