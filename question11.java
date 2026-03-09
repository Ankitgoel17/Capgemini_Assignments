import java.util.*;
public class question11 {
    public static void main(String[] args) {
        String s="abcabc";
        StringBuilder sb=new StringBuilder();
        char [] arr=s.toCharArray();

        HashMap<Character,Integer> map=new HashMap<>();
        for(char c:arr){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        for(char key:map.keySet()){
            sb.append(key);
            sb.append(map.get(key));
        }
        System.out.println(sb.toString());
        
}}
