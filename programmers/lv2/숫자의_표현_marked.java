package lv2;

public class 숫자의_표현_marked {
    public int solution(int n) {
        int answer = 0;

        for (int i = 1; i <= n; i++) {
            if (i == n) {
                answer++;
                break;
            }

            int sum = i;

            for (int j = i + 1; j <= n; j++) {
                if (sum > n) {
                    break;
                }
                if (sum == n) {
                    answer++;
                    break;
                }
                sum += j;
            }
        }

        return answer;
    }
}
