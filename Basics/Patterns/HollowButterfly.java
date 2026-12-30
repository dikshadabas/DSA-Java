public class HollowButterfly {
    public static void main(String args[]){
        int n = 4;
        //UPPER HALF
        for(int i=1 ; i<=n ; i++){
            //Stars
            for(int j=1 ; j<=i ; j++){
                if(j==1 || j==i){System.out.print("*");}
                else{System.out.print(" ");}
            }
            //spaces
            int spaces = 2*(n-i);
            for(int j=1 ; j<=spaces ; j++){
                System.out.print(" ");
            }
            //agian stars
            for(int j=1 ; j<=i ; j++){
                if(j==1 || j==i){System.out.print("*");}
                else{System.out.print(" ");}
            }
            System.out.println();
        }

        //LOWER HALF
        for(int i=n ; i>=1 ; i--){
            //Stars
            for(int j=1 ; j<=i ; j++){
                if(j==1 || j==i){System.out.print("*");}
                else{System.out.print(" ");}
            }
            //spaces
            int spaces = 2*(n-i);
            for(int j=1 ; j<=spaces ; j++){
                System.out.print(" ");
            }
            //agian stars
            for(int j=1 ; j<=i ; j++){
                if(j==1 || j==i){System.out.print("*");}
                else{System.out.print(" ");}
            }
            System.out.println();
        }
        
    }
}