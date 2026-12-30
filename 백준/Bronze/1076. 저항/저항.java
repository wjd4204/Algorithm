import java.util.*;

class Main{
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String[] list = {"black", "brown", "red", "orange", "yellow",
                        "green", "blue", "violet", "grey", "white"};
        
        String n = "";
        long answer = 0;
        for(int i=0;i<3;i++){
            String str = sc.nextLine();
            int index = Arrays.asList(list).indexOf(str);
            if(i <= 1){
                n += index;
            }
            
            if(i==2){
                long num = 1;
                for(int j=0;j<index;j++){
                    num *= 10;
                }
                answer = Long.parseLong(n) * num;
            }
        }
        
        System.out.println(answer);
    }
}