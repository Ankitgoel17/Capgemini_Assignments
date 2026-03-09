import java.util.*;

public class question1 {
    public static void main(String[] args) {
        
    
    String str="abaabbcc";
    StringBuilder sb=new StringBuilder();
    for(int i=0;i<str.length();i++){
        char ch=str.charAt(i);
        if(ch=='a'){
            sb.append('b');
        }
        else if(ch=='b'){
            sb.append("a");
        }
        else{
            sb.append(ch);
        }
    }
    String result=sb.toString();
    System.out.println(result);
    
}
}