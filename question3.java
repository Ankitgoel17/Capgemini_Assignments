import java.util.*;
//Q3. Most Frequent ASCII Character Problem:
//Write a function maximumOccurringCharacter that returns the character that occurs most frequently in the string (case-sensitive). If there's a tie, return the character that appears first in the string.
//Input:
//•	input = "TestStringSS"Output:•	S

public class question3 {
    public static void main(String[] args) {
        String s="TestStringSS";
        int maxcount=0;
        char max=s.charAt(0);
        int finalcount=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int count=0;
            for(int j=0;j<s.length();j++){
                if(ch==s.charAt(j)){
                count++;
            
         }}
         if(count>maxcount){
            maxcount=count;
            max=ch;
         }

        
        }
        System.out.println(max);
    

     
}}
