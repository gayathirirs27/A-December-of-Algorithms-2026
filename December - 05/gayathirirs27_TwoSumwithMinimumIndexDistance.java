
import java.util.*;

public class gayathirirs27_TwoSumwithMinimumIndexDistance {

    public static int[] solve(int[] a, int N, int T, int D) {
        HashMap<Integer,Integer> m =new HashMap<>();
        for(int i=0;i<a.length;i++){
            int x = T - a[i];
            if(m.containsKey(x)){
                if((i-m.get(x))>= D){
                    return new int[] {m.get(x),i} ;
                }
            }
            if(!m.containsKey(a[i]))
                m.put(a[i],i);
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int T = sc.nextInt();
        int D = sc.nextInt();

        int[] A = new int[N];

        for (int i = 0; i < N; i++) 
            A[i] = sc.nextInt();
        
        int[] result = solve(A, N, T, D);

        System.out.println(result[0] + " " + result[1]);

        sc.close();
    }

}
