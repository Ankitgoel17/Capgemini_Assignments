import java.util.*;

import javax.swing.plaf.synth.SynthPasswordFieldUI;

public class question5 {
    static boolean check_anagram(String s1,String s2){
        if(s1.length() != s2.length()){
            return false;
        }
        char[] ss=s1.toCharArray();
        char[] aa=s2.toCharArray();
        Arrays.sort(ss);
        Arrays.sort(aa);
        for(int i=0;i<ss.length;i++){
            if(ss[i]!=aa[i]){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        String s1="build";
        String s2="dubli";
        if(check_anagram(s1, s2)){
            System.out.println("YES");
        }
        else{
            System.out.print("NO");
        }

    }
    
}
