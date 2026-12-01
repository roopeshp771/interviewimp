import java.util.Scanner;
public class Sumofdigits {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int a = obj.nextInt();
        int sum = 0;
        while(a > 0){
            int digit = a % 10;
            sum = sum + digit;
            a = a / 10;
        }
        System.out.println(sum);
    }
}
