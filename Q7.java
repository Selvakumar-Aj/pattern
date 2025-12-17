public class Q7 {
    
}
class ReverseLeftTriangle {
    public static void main(String[] args) {
        int n = 4;
        for(int i=n;i>=1;i--){
            for(int s=n-i;s>0;s--)
                System.out.print("  ");
            for(int j=1;j<=i;j++)
                System.out.print("* ");
            System.out.println();
        }
    }
}
