import java.util.*;


public class question6 {
    static boolean check_palindrome(String s){
        StringBuilder sb=new StringBuilder(s);
        String a=sb.reverse().toString();
        return s.equals(a);
    }
    public static void main(String[] args) {
        String s="this is level 71";
        String[] arr=s.split(" ");
        int count=0;
        for(int i=0;i<arr.length;i++){
            String word=arr[i];
            if(check_palindrome(word)){
                count++;
            }
        }
        System.out.println(count);
        
    }
    
}
