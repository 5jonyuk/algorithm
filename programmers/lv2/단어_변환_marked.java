package lv2;

import java.util.*;

public class 단어_변환_marked {
    private record Node(String word, int count) {
    }

    private boolean canConvert(String word, String current) {
        int matchCount = 0;

        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) != current.charAt(i)) {
                matchCount++;
            }
        }

        return matchCount <= 1;
    }

    private int bfs(String begin, String target, String[] words) {
        Deque<Node> q = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        q.addLast(new Node(begin, 0));
        visited.add(begin);

        while (!q.isEmpty()) {
            Node current = q.pollFirst();

            if (current.word().equals(target)) {
                return current.count();
            }

            for (String word : words) {
                if (visited.contains(word)) {
                    continue;
                }
                if (canConvert(word, current.word())) {
                    visited.add(word);
                    q.addLast(new Node(word, current.count() + 1));
                }
            }
        }
        return 0;
    }

    public int solution(String begin, String target, String[] words) {
        return bfs(begin, target, words);
    }
}
