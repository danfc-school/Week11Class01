package org.example;


import java.util.*;

public class Main {
    public static void main(String[] args) {
        /*
        Data Structures
            Collections
                List
                Queue
                Stack
                Set: HashSet, LinkedHashSet, TreeSet
            Map
            Binary Search Tree

                add       remove        get                 set
        List    add()     remove()     get()                set()
        Queue   add()     remove()     peek()               X
        Stack   push()    poll()       peek()               X
        Set     add()     pop()        X                    X
        Map     put()     remove       get()/getOrDefault() put()

            Generics T, E, K, V

            {NextWeek}
                Stream
                Lamba Express

                Sorting
         */

        //count the frequency of digits
       /*
     Map<Integer, Integer> map1 = new TreeMap<>();
        //count the frequency of characters
        Map<Character, Integer> map2 = new TreeMap<>();
        //calculate the average price of products in different categories
        //class named "Product" enum of Category
        Map<Product.Category, Double> map3 = new TreeMap<>();
        //group students based on their letter scores
        Map<Character, List<Student>> map4 = new TreeMap<>();
        */
        String str = "I have a cat and he has another cat";

        List<Integer> nums = new ArrayList<>(Arrays.asList(1,2,3,2,2,2,2,1,3,5,4));
        Map<Integer,Integer> map = countDigitFrequencyNew(nums);
        System.out.println(map);
        System.out.println(map.entrySet());
        //map does not support enhanced for loop diretly
        int max = 0;
        int mostFrequentDigit = 0;
        for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int frequency = entry.getValue();
            if(frequency > max ) {
                max = frequency;
                mostFrequentDigit = entry.getKey();
            }
        }
        System.out.println(mostFrequentDigit);
    }
    public static Map<Integer, Integer> countDigitFrequency(List<Integer> nums) {
        Map <Integer, Integer> map = new TreeMap<>();

        //1st way
        for (int num : nums) {
            //map.put(num, map.getOrDefault(num, 0) + 1);

            //Second way
            if(map.get(num) == null) {
                map.put(num,0);
            }
            map.put(num, map.get(num) + 1);
        }
        return map;
    }

    /**
     * Counts the frequencies of english letters in a sentence (case-insensitive)
     * no space, no number, no special characters
     * @param str the input string
     * @return the frequencies of letters in a sentence
     * a=1
     * e=2
     * h=2
     * l=2
     * r=1
     * o=3
     * u=1
     * w=1
     * y=1
     */
    //only english letters, no space, no number, no special characters
    //case-insensitive
    //hello how are you

    public static Map<Character, Integer> countLetterFrequency(String str) {
        Map<Character, Integer> map = new TreeMap<>();

        for (char c : str.toLowerCase().toCharArray()) {
            if (Character.isLetter(c)) {
                map.put(c, map.getOrDefault(c, 0) + 1);
            }

        }
        return map;
    }
        /**group words in a sentence into a different groups based on the first letter of each word
         * I have a cat and he has another cat
         *case-insensitive
         * if repeated values are expected in the result, returns Map<Integer, List<String>> {c = [cat,cat]}
         * if unique values are expected in the result,return Map<Integer, Set<String>>     {c = [cat]}
         * c = [cat,cat]                                                                  {c = [cat2]}
         * if the frequency of each word is also saved, returns Map<Character, Map<String>, Integer>>
         *
         */
    public static Map<Character, Set<String>> groundWords (String str) {
        Map<Character, Set<String>> map = new TreeMap<>();

        String[]  words = str.toLowerCase().split("");

        for(String word : words){
            char firstLetter = word.charAt(0);
            //first time
            if(map.get(firstLetter) == null)
            map.put(firstLetter, new TreeSet<>());  //h=[]
            map.get(firstLetter).add(word);

            //other
            map.get(firstLetter).add(word);
        }

        return map;
    }
    //FINAL EXAM 100% 1 QUESTION ON MAP
    //if the frequency of each word is also saved, returns Map<Character, Map<String>, Integer>>
    //TEACH SAID PRACTICE THIS ONE BY YOURSELF

    //KeySet() takes the left column and Values() takes the right column

    //get rid of yellow line
    public static Map<Integer, Integer> countDigitFrequencyNew(List<Integer> nums) {
        Map <Integer, Integer> map = new TreeMap<>();

        //1st way
        for (int num : nums) {
            //map.put(num, map.getOrDefault(num, 0) + 1);

            //Second way
            if(!map.containsKey(num)) {
                map.put(num,0);
            }
            map.put(num, map.get(num) + 1);
        }
        return map;
    }

    //Part 2 of Class
    //BST
    /*
    Binary Tree: each node can only have maximum 2 children

    A BT with depth of n can hold maximum 2^n - 1 elements.

    FullTree: All nodes have 2 children except the leafs

    BinarySearchTree (BST)
    small values go to the left
    big values go to the right

     */

    Set<Integer> nums = new TreeSet<>();
    nums.add(1);
    nums.add(2);
    nums.add(3);

    //Set<Cat> cats = new TreeSet<>();   Cat must be comparable or provide a comparable
    /*
    Iteration order:
    Pre order: root-left-right
    In order: left-root-right
    Post Order: left-right-root

   EXAMPLE. In camera roll
     */
}






