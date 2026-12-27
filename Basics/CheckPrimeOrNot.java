import java.util.*;
public class CheckPrimeOrNot {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n  = sc.nextInt();
        boolean isPrime = true;
        for(int i=2 ; i<=n/2 ; i++){
            if(n % i == 0){
                isPrime = false;
            break;} //This will not check it further once a divisor is found
        }
            if(isPrime){
                if(n==1){System.out.println("This is neither Prime nor Composite");}
                else{System.out.println("This is Prime");}
            }
            else{System.out.println("This is not an Prime number");}
        
    }
}
