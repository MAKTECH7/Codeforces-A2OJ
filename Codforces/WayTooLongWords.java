import java.util.*;
public class WayTooLongWords{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(); // for test cases
        for(int i = 0;i<t;i++){
            String s = sc.next(); // for input 
            int l = s.length();
            if(l>10){
                s = s.charAt(0)+""+ (s.length()-2) + s.charAt(l-1);
                System.out.println(s);
            }else{
                System.out.println(s);
            }
        }
    }
}