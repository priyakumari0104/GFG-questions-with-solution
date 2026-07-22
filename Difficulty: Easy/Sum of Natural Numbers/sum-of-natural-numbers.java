import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // code here
        int sum=0;
        if(n==0){
            System.out.print(0);
        }
        for(int i=1;i<=n;i++){
            sum+=i;
        }
        if(n>0){
            System.out.print(sum);
        }
    }
}