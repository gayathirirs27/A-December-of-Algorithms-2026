import java.util.*;

public class gayathirirs27_SnackPairCounter {
    public static int solve(int n, int []a, int t){
        HashMap<Integer,Integer> m =new HashMap<>();
        int c=0;
        for(int i= 0;i<n;i++){
            if(i>=2){
                m.put(a[i-2],m.getOrDefault(a[i-2],0)+1);
            }
            int x= t-a[i];
            if(m.containsKey(x)){
                c+=m.get(x);
            }
        }
        return c;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n= sc.nextInt();
        int []a= new int[n];

        for(int i=0;i<n;i++)
            a[i] = sc.nextInt();

        int t= sc.nextInt();

        int r = solve(n,a,t);

        System.out.println(r);
        sc.close();

    }
    
}
