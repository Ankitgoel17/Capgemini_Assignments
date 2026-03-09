/*Q9. String Compression by Consecutive Repetition Problem:
Compress a string by replacing consecutive repeating characters with the character followed by the count. Input:
•	"aaabccdee"Output:
•	"a3b1c2d1e2"	Question 9: Constructor Overloading
Create a class Product with overloaded constructors.
Sample Input:
Product p1 = new Product();
Product p2 = new Product("Laptop");
Sample Output:/* */
import java.util.*;
public class question9 {
    public static void main(String[] args) {
        String s="aaabccdee";
        StringBuilder sb=new StringBuilder();
        char [] arr=s.toCharArray();
        int count=1;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]==arr[i+1]){
                count++;
            }
            else{
                sb.append(arr[i]);
                sb.append(count);
                count=1;
            }
        }
        System.out.println(sb.toString());
    }
    
}
