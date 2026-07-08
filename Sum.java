import java.util.*;
class Sum{
    public static int sum(int n){
        if(n==0){
            return n;
        }
        int last = n % 10;
        int remain = n / 10;
        return (last + sum(remain));
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        int num = sc.nextInt();
        System.out.println(sum(num));
    }
}