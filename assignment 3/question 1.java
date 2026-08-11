//we will add the elements to the array first
//we will sort the array and calculate the sum 
//now comapre the sum and return the count

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int b=sc.nextInt();

        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        int sum=0;
        int count=0;
        
        for(int i=0;i<n;i++){
            if(sum+arr[i]<=b){
            sum+=arr[i];
            count++;
            }
            else{
                break;
            }
        }

            System.out.print(count);
    }}










    }
}3
