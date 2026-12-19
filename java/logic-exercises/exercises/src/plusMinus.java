import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class plusMinus {
    //Integer [] arr = {-4, 3, -9, 0, 4, 1};

    public static void main(String[] args) {
        ArrayList arr  = new ArrayList<>();
        arr.add(-4);
        arr.add(3);
        arr.add(-9);
        arr.add(0);
        arr.add(4);
        arr.add(1);

    plusMinus(arr);
    }
    public static void plusMinus(List<Integer> arr) {
        int negatives = 0;
        int positives = 0;
        int zeros = 0;
       for(int i = 0; i < arr.size(); i++) {
           int num = arr.get(i);
           if(arr.get(i) > 0) {
               positives++;
               double result = positives/(double)num;
               System.out.println(result);
           }
           if(arr.get(i) < 0) {
               negatives++;
               double result = negatives/(double)num;
               System.out.println(result);
           }
           if(arr.get(i) == 0) {
               zeros++;
               double result = zeros/(double)num;
               System.out.println(result);
           }
           System.out.println(negatives+positives+zeros);
       }


    }
}