import java.util.*;

public class question4 {
    public static void main(String[] args) {
        String s="abcdd";
        char ans=' ';
        int max =Integer.MIN_VALUE;
        for(int i=0;i<s.length();i++){
            int count=0;
            char ch=s.charAt(i);
            for(int j=0;j<s.length();j++){
                  if(ch==s.charAt(j)){
                      count++;
                  }
            }
            if(count>max){
                max=count;
                ans=ch;
            }
        }
        System.out.println(ans);
    }
    
}
