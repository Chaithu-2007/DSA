package DSAWITHPS;

import java.util.*;

public class FrequencyOptimal {
    public static void main(String[] args) {
        int arr[] = {4, 2, 4, 3, 2, 4, 2};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int maxFreq = 0;
        int answer = Integer.MAX_VALUE;

        for (int num : map.keySet()) {
            int count = map.get(num);

            if (count > maxFreq ||
                (count == maxFreq && num < answer)) {
                maxFreq = count;
                answer = num;
            }
        }

        System.out.println(answer);
    }
}

