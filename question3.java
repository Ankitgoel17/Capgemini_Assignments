import java.util.*;

public class question3 {
    public static void main(String[] args) {
        String s="101101110";
        StringBuilder sb=new StringBuilder();
        String [] a= s.split("0");
    
        for(String word:a){
            int length=word.length();
          char  ch= (char)('A' + length - 1);
          sb.append(ch);
        }
        System.out.println(sb.toString());

    }
    
}
