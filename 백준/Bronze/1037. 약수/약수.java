import java.util.*;

class Main{
    
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        
        int[] str = new int[N];
        for (int i = 0; i < N; i++) {
            str[i] = sc.nextInt(); // 숫자로 바로 입력받기 (split 불필요)
        }
        
        Arrays.sort(str);
        int a = str[0];
        int b = str[str.length - 1];
        
        System.out.println(a*b);
    }
}