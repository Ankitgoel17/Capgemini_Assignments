import java.util.*;

public class question7 {
    public static void main(String[] args) {
        String s="aaannnkkkiiiitttt";
        char[] arr=s.toCharArray();
        HashSet<Character> set=new LinkedHashSet<>();
        for(char ch:arr){
            set.add(ch)  ;      
        }
        for (char ch : set) {
            System.out.print(ch);
        }
    }
    
}
