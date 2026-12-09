import java.util.*;
public class Average {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n<=0){
            System.out.println("invalid size....");
            return;
        }
        int[] arr=new int[n];
        long sum=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            sum +=arr[i];
        }
        double avg=(double)sum/n;
        System.out.println("Average"+avg);
    }
}
