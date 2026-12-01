import java.util.Scanner;
public class Primenumber1 {
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        int count =0;
        for(int i = 1; i <= n; i++){
            if(n%i == 0){
                count++;
            }
        }
        if(count == 2){
            System.out.println("Prime number");
        }else{
            System.out.println("Not Prime number");
        }
    }
}
