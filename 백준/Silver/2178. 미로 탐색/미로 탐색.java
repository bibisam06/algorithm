
import java.util.*;
public class Main {
    public static boolean[][] visited;
    public static int[][] dist;
    public static int[] dx = {-1, 1, 0, 0};
    public static int[] dy = {0, 0, -1, 1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int M = sc.nextInt();
        int[][] map = new int[N][M];

        for(int i=0; i<N; i++){
            String str = sc.next();
            char[] chars = str.toCharArray();
            for(int j=0; j<M; j++){
                map[i][j] = Integer.parseInt(String.valueOf(chars[j]));
            }
        }

        visited = new boolean[N][M];
        dist = new int[N][M];
        dist[0][0] = 1;
        // bfs
        bfs(visited, N, M, map);

        System.out.println(dist[N-1][M-1]);
    }

    static void bfs(boolean[][] visited, int N, int M, int[][] map){
        Deque<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{0, 0});

        while(!queue.isEmpty()){
            int[] cur = queue.poll();
            int cx = cur[0];
            int cy = cur[1];

            for(int i=0; i<4; i++){
              int nx = cx + dx[i];
               int ny = cy + dy[i];
               if(nx >= 0 &&  nx < N && ny >= 0 && ny < M ){
                   if(map[nx][ny] == 1 && !visited[nx][ny]){
                      visited[nx][ny] = true;
                      dist[nx][ny] = dist[cx][cy] + 1;
                      queue.offer(new int[]{nx, ny});
                   }
               }
             }

        }
    }
}
