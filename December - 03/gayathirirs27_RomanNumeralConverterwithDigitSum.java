import java.util.*;
public class gayathirirs27_RomanNumeralConverterwithDigitSum {

    public static int[] solve(String s){
        int a[] = new int[2];
        int sum=0;
        for(int i=s.length()-1;i>=0;i--){
            char x =s.charAt(i);
            if(i!=s.length()-1 && x=='I' && (s.charAt(i+1)=='V' || s.charAt(i+1)=='X')){
                sum-=1;
            }
            else if(x=='I'){
                sum = sum+1;
            }
            else if(x=='V'){
                sum+=5;
            }
            else if(x=='X' && i!=s.length()-1 && (s.charAt(i+1)=='C' || s.charAt(i+1)=='L')){
                sum-=10;
            }
            else if(x=='X'){
                sum = sum+10;
            }
            else if(x=='L'){
                sum+=50;
            }
            else if(x=='C' && i!=s.length()-1 && (s.charAt(i+1)=='D' || s.charAt(i+1)=='M')){
                sum-=100;
            }
            else if(x=='C'){
                sum = sum+100;
            }
            else if(x=='D'){
                sum+=500;
            }
            else if(x=='M'){
                sum+=1000;
            }
        }
        a[0]=sum;
        
        while(sum>0){
             a[1]+= sum%10;
            sum=sum/10;
        }

        return a;
    }
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        String s= sc.nextLine(); 

        int ans[] = solve(s);

        for(int i=0;i<ans.length; i++)
            System.out.print(ans[i]+" ");  

        sc.close();  

    }
}
