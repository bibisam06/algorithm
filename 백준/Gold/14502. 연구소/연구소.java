
import java.util.*;

public class Main {
    static int[][] map;
    static boolean[][] visited;

    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};

    static List<int[]> list = new ArrayList<>();
    static List<int[]> virus = new ArrayList<>();
    static int N;
    static int M;

    static int first = 0;
    static int second = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        N = sc.nextInt();
        M = sc.nextInt();

        map = new int[N][M];
        for(int i=0; i<N; i++){
            for(int j=0; j<M; j++){
                map[i][j] = sc.nextInt();
                if(map[i][j] == 2){
                    virus.add(new int[]{i, j});
                    second ++;
                }

                if(map[i][j] == 1){
                    first ++;
                }
            }
        }

        int answer = Integer.MIN_VALUE;

        for(int i=0; i<N; i++){
            for(int j=0; j<M; j++){
                if(map[i][j] == 0){
                    list.add(new int[]{i, j});
                }
            }
        }

        //3개 고르기
        int size = list.size();


        for(int i=0; i<size; i++){
            for(int j=i+1; j<size; j++){
                for(int k=j+1; k<size; k++){
                    int[] a = list.get(i);
                    int[] b = list.get(j);
                    int[] c = list.get(k);
                    map[a[0]][a[1]] = 1;
                    map[b[0]][b[1]] = 1;
                    map[c[0]][c[1]] = 1;

                    answer = Math.max(answer, bfs(map, visited));
                    map[a[0]][a[1]] = 0;
                    map[b[0]][b[1]] = 0;
                    map[c[0]][c[1]] = 0;
                }
            }
        }

        System.out.println(answer);
    }

    static int bfs(int[][] map, boolean[][] visited){
        visited = new boolean[N][M];
        Deque<int[]> queue = new ArrayDeque<>();
        int count = 0;
        //퍼트리고 값계산해야함?
        for(int[] virus : virus){
            queue.offer(virus);
            visited[virus[0]][virus[1]] = true;
            while(!queue.isEmpty()){
                int[] cur = queue.poll();
                for(int i=0; i<4; i++){
                    int nx = cur[0] + dx[i];
                    int ny = cur[1] + dy[i];
                    if(nx >= 0 && nx < N && ny >= 0 && ny < M && !visited[nx][ny] && map[nx][ny] == 0){
                        queue.offer(new int[]{nx, ny});
                        visited[nx][ny] = true;
                        count++;
                    }
                }
            }
        }
        return (N*M) - second - first - count-3;
    }
}
