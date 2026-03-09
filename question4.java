import java.util.*;

public class question4 {
    public static void main(String[] args) {
        ArrayList<String> list1=new ArrayList<>();
        ArrayList<String>list2=new ArrayList<>();
        list1.add("buy now buy");
        list1.add("limited time offer");
        list1.add("hello friend");
        list2.add("buy");
        list2.add("offer");
        list2.add("free");

        for(String subject:list1){
            int count=0;
            for(String word:list2){
                 if(subject.toLowerCase().contains(word.toLowerCase())){
                   count++;
                 }
                
            }
            if(count>=2){
                System.out.println("spam");
            }
            else{
                System.out.println("not spam");
            }
        }
    

    }
    
}
 