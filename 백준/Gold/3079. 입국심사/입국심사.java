

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        long M = sc.nextInt();

        int[] times = new int[N];
        int top = Integer.MIN_VALUE;

        for(int i=0; i<N; i++){
            times[i] = sc.nextInt();
            top = Math.max(top, times[i]);
        }

        long right = top * M;
        long left = 0;
        long result = Integer.MAX_VALUE;
        while(left <= right){
            long mid =  (left+right) / 2 ;

            if(check(mid, times, M)){
                result = mid;
                right = mid-1;
            }else{
                left = mid+1;
            }
        }

        System.out.println(result);
    }

    static boolean check(long mid, int[] times, long M){
        long count = 0;
        for(int time : times){

            count += (mid / time);
            if(count >= M) return true;
        }
        return false;
    }
}
