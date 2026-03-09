import java.util.*;
public class question2 {
    public static void main(String[] args) {
        ArrayList<String> list=new ArrayList<>();
        list.add("Apple");
        list.add("Orange");
        list.add("Umbra");
        list.add("echo");
        list.add("dad");
        int count=0;
        for(int i=0;i<list.size();i++){
            String word=list.get(i).toLowerCase();
            char start=word.charAt(0);
            char end=word.charAt(word.length()-1);
            if((start=='a' || start=='e' || start=='i' || start=='o' || start=='u')  && (end=='a' || end=='e' || end=='i' || end=='o' ||end=='u')){
                count++;
            }

        }
        System.out.println(count);
    }
    
}
