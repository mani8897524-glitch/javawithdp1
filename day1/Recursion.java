public class Recursion {
    static int factr(int n){
        if(n==1){
            return 1;
        }
        return n*factr(n-1);
    }
    static int fibr(int n){
        if(n==0){
            return 0;
        }
        if(n==1){
            return 1;
        }
        return fibr(n-1)+fibr(n-2);
    }
    static int tribr(int n){
        if(n==0){
            return 0;
        }
        if(n==1||n==2){
            return 1;
        }
        return tribr(n-1)+tribr(n-2)+tribr(n-2);
    }
    public static void main(String[] args) {
        int a=factr(15);
        int b=fibr(4);
        int c=tribr(4);
        System.out.println(a);
        System.err.println(b);
        System.out.println(c);
    }
    
}
