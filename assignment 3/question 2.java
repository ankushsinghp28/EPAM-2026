//solution for ques2 in java

import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        if(n==1){
            System.out.print(arr[0]);
            return;
        }

        int[] dp=new int[n];

        dp[0]=arr[0];
        dp[1]=Math.max(arr[0],arr[1]);

        for (int i = 2; i < n; i++) {
    int Skip = dp[i - 1];               
    int Pick = arr[i] + dp[i - 2];  
    
    dp[i] = Math.max(Skip, Pick);  
}

System.out.println(dp[n - 1]);
 }}
