import java.util.*;
public class question5 {
    public static void main(String[] args) {
        String s="we test with sample words";
        String result[]=s.split(" ");
        String longest="";

        for(int i=0;i<result.length;i++){
            String word=result[i];
            if(word.length()%2==0){
                if(word.length()>longest.length()){
                       longest=word;
                }
                
            }}
         if(longest.equals("")){
            System.out.println("00");
         }
         else{

        
        System.out.println(longest);}
    }
    
}
