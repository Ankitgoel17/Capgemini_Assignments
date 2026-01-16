import java.util.*;

class Palindrome_checker{
    String text;

Palindrome_checker(String text1){
    this.text=text1;
}

String check_palindrome(){
    int left=0;
    int right=text.length()-1;
    while(left<=right){
        if(text.charAt(left)!=text.charAt(right)){
            return "Not palindrome";
            
        }
        left++;
        right--;

    }
    return "Palindrome";
}
void display_result(){
    System.out.println(text);
    System.out.println(check_palindrome());
}
}

public class question8 {
    public static void main(String[] args) {
        Palindrome_checker p1=new Palindrome_checker("naman");
        p1.display_result();
    }
    
}
