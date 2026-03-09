import java.util.*;
public class question1 {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(4);
                list.add(2);
                        list.add(7);
        int operation=2;
        while(operation>0){
            int mindiffernce=Integer.MAX_VALUE;
            for(int i=0;i<list.size();i++){
                for(int j=i+1;j<list.size();j++){
                    if(list.get(i).equals(list.get(j))) continue;
                    int differnce=Math.abs(list.get(i)-list.get(j));
                    mindiffernce=Math.min(differnce,mindiffernce);
                }
            }
            list.add(mindiffernce);
            operation--;}
            System.out.println(Collections.min(list));
                    


    }
    
}
