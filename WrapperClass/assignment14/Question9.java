package assignment14;

import java.util.ArrayList;

public class Question9{
    public static void main(String[] args) {

        Object[] inputs = {"85", 95, Integer.valueOf(88), "null", "abc", null};

        ArrayList<Integer> validMarks = new ArrayList<>();

        for (Object obj : inputs) {
            if (obj == null) {
                continue;
            }

            try {
                if (obj instanceof Integer) {
                    validMarks.add((Integer) obj);
                } else if (obj instanceof String) {
                    String str = (String) obj;

                    if (str.equals("null")) {
                        continue;
                    }

                    int value = Integer.parseInt(str);
                    validMarks.add(value);
                }
            } catch (NumberFormatException e) {
            }
        }

        int sum = 0;
        for (int mark : validMarks) {
            sum += mark;
        }

        double avg = validMarks.size() > 0 ? (double) sum / validMarks.size() : 0;

        System.out.println("Valid Marks: " + validMarks);
        System.out.println("Average Marks: " + avg);
    }
}