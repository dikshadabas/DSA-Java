public class Butterfly {
    public static void main(String args[]){
        //let us initialise n as 4
        int n = 4;
        //UPPER HALF
        for(int i=1 ; i<=n ; i++){
            //stars
            for(int j=1 ; j<=i ; j++){
                System.out.print("*");
            }
            //spaces
            int spaces = 2*(n-i);            //because spaces are 2*(n-i) in every line
            for(int j=1 ; j<=spaces ; j++){
                System.out.print(" ");
            }
            //stars again
            for(int j=1 ; j<=i ; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        //LOWER HALF    
        for(int i=n ; i>=1 ; i--){
            //rest will be same as upper half
            for(int j=1 ; j<=i ; j++){
                System.out.print("*");
            }
            //spaces
            int spaces = 2*(n-i);           
            for(int j=1 ; j<=spaces ; j++){
                System.out.print(" ");
            }
            //stars again
            for(int j=1 ; j<=i ; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
