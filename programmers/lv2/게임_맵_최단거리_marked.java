package lv2;

import java.util.*;

public class 게임_맵_최단거리_marked {
    record Point(int x, int y) {
    }

    public int[][] bfs(int[][] maps) {
        int[][] distance = new int[maps.length][maps[0].length];

        int[] dx = { -1, 1, 0, 0 };
        int[] dy = { 0, 0, -1, 1 };

        Deque<Point> q = new ArrayDeque<>();
        q.addLast(new Point(0, 0));
        distance[0][0] = 1;

        while (!q.isEmpty()) {
            Point point = q.pollFirst();

            for (int i = 0; i < 4; i++) {
                int nx = point.x() + dx[i];
                int ny = point.y() + dy[i];

                if (nx >= 0 && ny >= 0 && nx < maps.length && ny < maps[0].length) {
                    if (maps[nx][ny] != 0 && distance[nx][ny] == 0) {
                        distance[nx][ny] = distance[point.x()][point.y()] + 1;
                        q.addLast(new Point(nx, ny));
                    }
                }
            }
        }

        return distance;
    }

    public int solution(int[][] maps) {
        int row = maps.length - 1;
        int col = maps[0].length - 1;
        int[][] distance = bfs(maps);

        return distance[row][col] == 0 ? -1 : distance[row][col];
    }
}
