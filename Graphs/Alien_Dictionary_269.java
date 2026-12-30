import java.util.*;

public class Alien_Dictionary_269 {


    public static void main(String[] args) {

        // Test 1: Normal ordering
        String[] words1 = {"wrt", "wrf", "er", "ett", "rftt"};

        // Test 2: Simple ordering
        String[] words2 = {"z", "x"};

        // Test 3: Invalid cycle
        String[] words3 = {"z", "x", "z"};

        // Test 4: Invalid prefix ordering
        String[] words4 = {"abc", "ab"};

        // Test 5: Multiple independent constraints
        String[] words5 = {"abc", "abd", "bce"};

        // Test 6: Single word with multiple characters
        String[] words6 = {"abcd"};

        System.out.println("Test 1: " + solve(words1));
        System.out.println("Test 2: " + solve(words2));
        System.out.println("Test 3: " + solve(words3));
        System.out.println("Test 4: " + solve(words4));
        System.out.println("Test 5: " + solve(words5));
        System.out.println("Test 6: " + solve(words6));
    }

    static String solve(String[] words) {
        Map<Character, List<Character>> adj = new HashMap<>();
        int[] indegree = new int[26];

        return alienDict(words, adj, indegree).toString();
    }


    static StringBuilder  alienDict(String[] words, Map<Character,List<Character>> adj, int[] indegree){

        StringBuilder result = new StringBuilder();

        //compare adj words

        for(int i=0; i< words.length-1;i++){
            String first = words[i];
            String second = words[i+1];

            //wrf
            //er

            //prefix check - This handles cases like ["abc", "ab"]
            if(first.length() > second.length() && first.startsWith(second)){
                return new StringBuilder();
            }
            for(int j=0; j< Math.min(first.length(),second.length()); j++){
                char ch1 = first.charAt(j);
                char ch2 = second.charAt(j);

                if(ch1!=ch2){
                    adj.computeIfAbsent(ch1, k -> new ArrayList<>());

                    if( !adj.get(ch1).contains(ch2)){
                        adj.get(ch1).add(ch2);
                        indegree[ch2-'a']++;
                    }
                    break; //when found diff characters, no need to go further.
                }
            }
        }
        //2. boolean array to track chracters present in input
        boolean[] present = new boolean[26];

        for(String word : words){
            for(int i=0; i<word.length(); i++){
               present[word.charAt(i) - 'a'] = true;
            }
        }

        //queue - add chars which are present and have indegree zero
        Queue<Character> q = new LinkedList<>();

        for(int i=0; i<present.length; i++){

            if(present[i]== true  && indegree[i]==0){
                q.offer( (char)(i + 'a') );
            }
        }

        while(!q.isEmpty()){

            char current = q.poll();

            result.append(current);

            List<Character> neighbors = adj.get(current);
            if(neighbors==null) {
                continue; //skip the neighbors part
            }
            for(char nei : neighbors){
                indegree[nei-'a']--;
                if(indegree[nei-'a']==0){
                    q.offer(nei);
                }
            }
        }

        //cycle check
        //cycle: z → x → z

        int totalCharsInInput = 0;
        for(boolean isPresent : present){
            if(isPresent==true){
                totalCharsInInput++;  //calculate total chars input
            }
        }
        //compare with chars in result
        if(totalCharsInInput != result.length()){
            return new StringBuilder();
        }

        return result;

    }


}
