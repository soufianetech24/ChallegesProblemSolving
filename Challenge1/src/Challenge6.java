import java.util.Arrays;

public class Challenge6{
    public static void main(String[] args) {
        int[] tab={5,6,8,3,9,10,0,1};
        int[] reversedTab = new int[tab.length];
        int j = 0;

        for (int i = tab.length - 1; i >= 0; i--) {
            reversedTab[j] = tab[i];
            j++;
        }
             System.out.println(Arrays.toString(reversedTab));

      }
}
