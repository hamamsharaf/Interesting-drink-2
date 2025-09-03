import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int[]price=new int[n];
        for(int i=0;i<n;i++){
            price[i]=in.nextInt();
        }
        Arrays.sort(price);

        int q=in.nextInt();
        for(int i=0;i<q;i++){
            int coin=in.nextInt();
            int left=0,right=n-1;
            int shop=0;
            while(left<=right){
                int mid=left+(right-left)/2;
                if(coin>=price[mid]){
                    shop=mid+1;
                    left=mid+1;
                }else{
                    right=mid-1;
                }
            }
            System.out.println(shop);
        }
    }
}