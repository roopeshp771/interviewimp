import java.util.Scanner;
public class Strongnum {
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        int temp = n;
        int sum = 0;
        while(temp > 0){
            int digit = temp%10;
            int fact = 1;
        for(int i = 1; i <= digit; i++){
            fact = fact*i;
        }
        sum = sum + fact;
        temp = n / 10;
    }
    if(sum == n){
        System.out.println("Strong number");
    }else{
        System.out.println("Not a strong number");
    }
    }
}
