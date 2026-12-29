import java.util.*;

class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        int N = sc.nextInt();
        sc.nextLine();
        
        String st = "";
        for(int i=0;i<N;i++){
            String str = sc.nextLine();
            if(i == 0){
                st = str;
                continue;
            }
            
            st = makeDiff(st, str);
        }
        
        System.out.println(st);
        
    }
    
    public static String makeDiff(String s1, String s2){
        StringBuilder sb = new StringBuilder();
        
        for(int i=0;i<s1.length();i++){
            if(s1.charAt(i) == s2.charAt(i)){
                sb.append(s1.charAt(i));
            } else {
                sb.append('?');
            }
        }
        
        return sb.toString();
    }
}