import java.util.*;
public class gayathirirs27_KthElementofTwoSortedArrays{
    public static int solve(int n, int m,int k, int[] a, int[] b){
        int []c= new int[n+m];
        int i=0,j=0,x=0;
        
        while(i<n && j<m){
            if(a[i]<= b[j]){
                c[x]= a[i];
                i++;
            }
            else{
                c[x]= b[j];
                j++;
            }
            x++;
        }
        while(i<n){
            c[x]= a[i];
            x++;i++;
        }
        while(j<m){
            c[x]= b[j];
            x++;j++;
        }
        return c[k-1];
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        int k = sc.nextInt();

        int [] a= new int[n];
        int [] b= new int[m];

        for(int i=0;i<n;i++)
            a[i] = sc.nextInt();

        for(int i=0;i<m;i++)
            b[i] = sc.nextInt();

        int r = solve(n, m,k, a,b);

        System.out.println(r);
        sc.close();
        
    }
}