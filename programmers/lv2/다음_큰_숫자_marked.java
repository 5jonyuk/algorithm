package lv2;

public class 다음_큰_숫자_marked {
    // private int getOneCount(int num) {
    // int count = 0;

    // while (num > 0) {
    // if (num % 2 == 1) {
    // count++;
    // }
    // num /= 2;
    // }
    // return count;
    // }

    public int solution(int n) {
        int start = n + 1;
        int nOneCount = Integer.bitCount(n);

        while (true) {
            // if (nOneCount == getOneCount(start)) {
            // return start;
            // }
            if (nOneCount == Integer.bitCount(start)) {
                return start;
            }
            start++;
        }
    }
}
