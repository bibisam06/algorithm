
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int M = sc.nextInt();
        int answer = 0;

        int[] guitars = new int[N];
        for(int i=0; i<N; i++){
            guitars[i] = sc.nextInt();
        }

        int sum = 0;
        int dd = Integer.MIN_VALUE;

        for(int i=0; i<N; i++){
            sum += guitars[i];
            if(guitars[i] > dd){
                dd= guitars[i];
            }
        }

        int left = dd;
        int right = sum;
        int result = 0;

        while(left <= right){
            int mid = (left + right) / 2;

            if(check(mid, guitars, M)){

                result = mid;
                right = mid-1;
            }else{
                left = mid + 1;
            }
        }

        System.out.println(result);
    }

    static boolean check(int mid, int[] guitars, int M){
        //M장안에 다 들어가는지?
        int count = 1;
        int sum = 0;
        for (int guitar : guitars) {
            sum += guitar;
            if (sum > mid) {
                count++;
                sum = guitar;
            }
        }
        return count <= M;
    }
}
