import java.util.*;

public class question2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s1=sc.nextLine();
        String[] word=s1.split(" ");
        for(int i=word.length-1;i>=0;i--){
            System.out.print(word[i]+" ");
        }
    }
}
