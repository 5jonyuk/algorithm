package lv2;

import java.util.Arrays;

public class 구명보트_marked {
    public int solution(int[] people, int limit) {
        int answer = 0;
        Arrays.sort(people);

        int start = 0;
        int end = people.length - 1;

        while (start < end) {
            if (people[start] + people[end] > limit) {
                answer++;
                end--;
            }

            else if (people[start] + people[end] <= limit) {
                answer++;
                start++;
                end--;
            }
        }

        if (start == end) {
            answer++;
        }

        return answer;
    }
}
