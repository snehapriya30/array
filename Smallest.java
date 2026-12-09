import java.util.Scanner;
public class Smallest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n<=0){
            System.out.println("invalid index....");
            return;
        }
        int[] arr=new int[n];
        int smallest=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if(arr[i]>smallest){
                smallest=arr[i];
            }
        }
        System.out.println("smallest:"+smallest);

    }
}
