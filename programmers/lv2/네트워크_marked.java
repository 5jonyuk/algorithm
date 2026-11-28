package lv2;

import java.util.*;

public class 네트워크_marked {

    private void dfs(int n, int[][] computers, boolean[] visited, int index) {
        visited[index] = true;

        for (int i = 0; i < n; i++) {
            if (computers[index][i] == 1 && !visited[i]) {
                dfs(n, computers, visited, i);
            }
        }
    }

    private void bfs(int n, int[][] computers, boolean[] visited, int index) {
        Deque<Integer> deque = new ArrayDeque<>();

        deque.addLast(index);
        visited[index] = true;

        while (!deque.isEmpty()) {
            int current = deque.pollFirst();

            for (int i = 0; i < n; i++) {
                if (computers[current][i] == 1 && !visited[i]) {
                    visited[i] = true;
                    deque.addLast(i);
                }
            }
        }
    }

    public int solution(int n, int[][] computers) {
        int answer = 0;
        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                answer++;
                bfs(n, computers, visited, i);
            }
        }

        return answer;
    }
}
