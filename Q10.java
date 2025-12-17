public class Q10 {
    
}
class ReverseHollowPyramid {
    public static void main(String[] args) {
        int n = 4;
        for(int i=n;i>=1;i--){
            for(int s=n-i;s>0;s--)
                System.out.print("  ");
            for(int j=1;j<=2*i-1;j++){
                if(i==n || j==1 || j==2*i-1)
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
    }
}
