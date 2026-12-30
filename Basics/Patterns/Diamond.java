public class Diamond {
    public static void main(String args[]){
        //Upper Half
        int n=4;
        for(int i=1 ; i<=n ; i++){
            //spaces
            int spaces = n-i;
            for(int j=1 ; j<=spaces ; j++){
                System.out.print(" ");
            }
            //stars     beacuse stars in each line are 2*i-1 -> 1,3,5,7...
            int stars = 2*i-1;
            for(int j=1 ; j<=stars ; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        //Lower Half
        for(int i=n ; i>=1 ; i--){
            //spaces
            int spaces = n-i;
            for(int j=1 ; j<=spaces ; j++){
                System.out.print(" ");
            }
            //stars
            int stars = 2*i-1;
            for(int j=1 ; j<=stars ; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
