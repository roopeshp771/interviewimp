import java.util.Scanner;
public class Palindromenum {
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
        int num = obj.nextInt();
        int temp = num;
        int rev = 0;
        while(num > 0){
            int digit = num % 10;
            rev = rev*10 + digit;
            num = num / 10;
        }
        if(num == rev){
            System.out.println("its a palindrome");
        }else{
            System.out.println("its not palindrome");
        }
    }
}
