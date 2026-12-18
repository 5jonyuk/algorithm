package lv2;

public class 카펫_marked {
    public int[] solution(int brown, int yellow) {

        for (int i = 1; i <= yellow; i++) {
            if (yellow % i == 0) {
                int width = yellow / i;
                int height = i;

                int totalWidth = width + 2;
                int totalHeight = height + 2;

                if (totalHeight * totalWidth - width * height == brown) {
                    return new int[] { totalWidth, totalHeight };
                }
            }
        }
        return new int[2];
    }
}
