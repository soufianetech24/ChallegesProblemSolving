import java.util.Arrays;

import static java.util.Arrays.sort;

public class Challenge5 {
    public static void main(String[] args) {
        int[] tab={5,6,8,3,9,10,0,1};

        Arrays.sort(tab);
        System.out.println(Arrays.toString(tab));
        int n= tab.length;
        System.out.println("le deuxiéme plus grand élément est: "+tab[n-2]);

      }
 }