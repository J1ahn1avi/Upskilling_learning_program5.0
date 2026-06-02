import java.util.*;
class ArraySumAvg{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n=scan.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the elements of the array:");
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
        }
        double avg=(double)sum/n;
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + avg);
    }
}