import java.util.*;
public class Main {
    public static void main(String[] args) {
        String s1="Care";
        String s2="Race";
        s1=s1.toLowerCase();
        s2=s2.toLowerCase();
        char[] a1=s1.toCharArray();
        char[] a2=s2.toCharArray();
        Arrays.sort(a1);
        Arrays.sort(a2);
        if(Arrays.equals(a1,a2)){
            System.out.println("true");
        }
        else{
            System.out.println("false");
        }
    }
}