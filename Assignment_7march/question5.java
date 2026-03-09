import java.util.*;

public class question5 {
    public static void main(String[] args) {
        String str="apples";
        char ch1='a';
        char ch2='p';
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch==ch1){
                sb.append(ch2);
            }
            else if(ch==ch2){
                sb.append(ch1);
            }
            else{
                sb.append(ch);
            }

        }
        System.out.println(sb.toString());

    }
    
}
