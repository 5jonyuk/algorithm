package lv2;

import java.util.*;

public class 최댓값과_최솟값 {
    public String solution(String s) {
        String[] sArr = s.split(" ");

        List<Integer> sList = Arrays.stream(sArr)
                .map(e -> Integer.valueOf(e))
                .sorted()
                .toList();

        return String.valueOf(sList.get(0)) + " " + String.valueOf(sList.get(sList.size() - 1));
    }
}
