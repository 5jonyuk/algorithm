package lv2;

import java.util.*;

public class 점프와_순간_이동_marked {

    public int solution(int n) {
        int answer = 0;

        while (n > 0) {
            if (n % 2 == 0) {
                n /= 2;
            } else {
                answer++;
                n -= 1;
            }
        }

        return answer;
    }

    // 0-1 BFS (메모리, 시간초과)
    // private record Info(int destination, int energy) {
    // }

    // public int solution(int n) {
    // Deque<Info> q = new ArrayDeque<>();
    // int[] dist = new int[n + 1];

    // Arrays.fill(dist, Integer.MAX_VALUE);

    // dist[0] = 0;
    // q.addLast(new Info(0, 0));

    // while (!q.isEmpty()) {
    // Info current = q.pollFirst();

    // int position = current.destination();
    // int energy = current.energy();

    // if (position == n) {
    // return energy;
    // }
    // // 순간이동
    // int teleport = position * 2;
    // if (teleport <= n && dist[teleport] > energy) {
    // dist[teleport] = energy;
    // q.addFirst(new Info(teleport, energy));
    // }
    // // 직진
    // int walk = position + 1;
    // if (walk <= n && dist[walk] > energy + 1) {
    // dist[walk] = energy + 1;
    // q.addLast(new Info(walk, energy + 1));
    // }
    // }

    // return -1;
    // }
}
