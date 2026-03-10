
import java.util.Arrays;
public class DpTabulation {
    static int[] fib;
    static int fibDt(int n){
        fib[0]=0;
        fib[1]=1;
        for(int i=2;i<=n;i++){
            fib[i]=fib[i-1]+fib[i-2];
        }
        return fib[n];
    }
    static int tribDt(int n){
        fib[0]=0;
        fib[1]=1;
        fib[2]=2;
        for(int i=3;i<=n;i++){
            fib[i]=fib[i-1]+fib[i-2]+fib[i-3];
        }
        return fib[n];
    }
    public static void main(String args[]){
        fib=new int[8];
        Arrays.fill(fib,-1);
        int fibs=fibDt(6);
        int trib=tribDt(6);
        System.out.println(fibs);
        System.out.println(trib);
    }
}
