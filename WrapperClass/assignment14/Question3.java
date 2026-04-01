package assignment14;

import java.util.ArrayList;

public class Question3 {
    public void autoBoxing()
    {
        ArrayList<Integer> list=new ArrayList<Integer>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        System.out.println("List :-"+list);

        int sum=0;
        for(Integer num: list)
        {
            sum+=num;
        }
        System.out.println("Sum :-"+sum);

    }
    public static void main(String[] args){
        Question3 q3=new Question3();
        q3.autoBoxing();
    }
}
