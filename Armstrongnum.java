import java.util.Scanner;
public class Armstrongnum {
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        int temp = n;
        int sum = 0;
        while(temp > 0){
            int digit = temp % 10;
            sum = sum + (digit*digit*digit);
            temp = temp/10;
        }
        if(sum == n){
            System.out.println("Armstrong");
        }else{
            System.out.println("not Armstrong");
        }
    }    
}
