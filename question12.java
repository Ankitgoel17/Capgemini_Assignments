import java.util.*;
/*Most Frequent Digit in String

Input: "a1b2c2d3"

Output: 2

Count digit frequency.  */
public class question12 {
    public static void main(String[] args) {
        String s="a1b2c2d3";
        int max=0;
        char result=' ';
        ArrayList<Integer>list=new ArrayList<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int count=0;
                for(int j=0;j<s.length();j++){
                    char ch1=s.charAt(j);
                    if(Character.isDigit(ch1)){
                        if(ch==ch1){
                            count++;
                        }
                    }
                    if(count>max){
                        max=count;  
                        result=ch;

                    }
                }
            }}
            System.out.println(result);

    }}
