package org.example;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Day10 {

    private static final int MIN = 0;
    private static final int MAX = 99;
    private static final int HUND = 100;

    public void executeFirst(String name) throws IOException {
        try (InputStream resource = this.getClass().getResourceAsStream(name)) {
            assert resource != null;
            InputStreamReader streamReader = new InputStreamReader(resource, StandardCharsets.UTF_8);
            BufferedReader reader = new BufferedReader(streamReader);
            List<Long> buttonPresses = new ArrayList<>();
            for (String line; (line = reader.readLine()) != null; ) {
                int endIndex = line.indexOf(']');
                String lights = line.substring(line.indexOf('[') + 1, endIndex);
                System.out.println(lights);

                int i = line.indexOf('(', endIndex);
                List<List<Integer>> lightIndexGroups = new ArrayList<>();
                while (i != -1) {
                    endIndex = line.indexOf(')', i);
                    String button = line.substring(i + 1, endIndex);
                    String[] split = button.split(",");
                    List<Integer> indexGroup = new ArrayList<>();
                    System.out.println("button " + button);
                    for (String digit : split) {
                        indexGroup.add(Integer.parseInt(digit));
                    }
                    lightIndexGroups.add(indexGroup);

                    i = line.indexOf('(', endIndex);
                }
                String joltage = line.substring(line.indexOf('{') + 1, line.indexOf('}'));
                System.out.println("joltage " + joltage);

                StringBuilder turnedOffLightsBuilder = new StringBuilder();
                for (int j = 0; j < lights.length(); j++) {
                    turnedOffLightsBuilder.append('.');
                }
                String turnedOffLights = turnedOffLightsBuilder.toString();


                int minTries = 15;
                int tryCount = 0;

                String init = String.copyValueOf(turnedOffLights.toCharArray());
                tryCount  = clickButton(lightIndexGroups, init, 0, lights,null);

                buttonPresses.add((long) tryCount);
            }
            System.out.println("executeFirst " + buttonPresses.stream().reduce(Long::sum));


        }

    }

    public int clickButton(List<List<Integer>> indexGroup, String initial, int tryCount, String lights, Integer lastGroupIndex) {
        char[] charArray = initial.toCharArray();
        int isSuccessTry = Integer.MAX_VALUE;
        for (int j = 0; j < indexGroup.size(); j++) {
            if(lastGroupIndex != null) {
                if(lastGroupIndex == j) {
                    continue;
                }
            }
            List<Integer> g = indexGroup.get(j);
            for (int i : g) {
                char c = charArray[i];
                if (c == '.') {
                    c = '#';
                } else {
                    c = '.';
                }
                charArray[i] = c;
            }
            String result = String.valueOf(charArray);
            if (!result.equals(lights)) {
                if(tryCount > 5 ) {
                    return -1;
                }
                int resultCount = clickButton(indexGroup, result, tryCount + 1, lights, j);
                if(resultCount == -1) {
                    continue;
                } else {
                    tryCount = resultCount;
                    if(tryCount < isSuccessTry) {
                        isSuccessTry = tryCount;
                    }
                }

            } else {
                if(tryCount < isSuccessTry) {
                    isSuccessTry = tryCount;
                }
            }
        }
        if(isSuccessTry != Integer.MAX_VALUE) {
            return isSuccessTry;
        } else {
            return -1;
        }

    }

    public void executeSecond(String name) throws IOException {
        try (InputStream resource = this.getClass().getResourceAsStream(name)) {
            assert resource != null;
            InputStreamReader streamReader = new InputStreamReader(resource, StandardCharsets.UTF_8);
            BufferedReader reader = new BufferedReader(streamReader);

            for (String line; (line = reader.readLine()) != null; ) {
                char first = line.charAt(0);


            }
            System.out.println("executeSecond");

        }
    }
}
