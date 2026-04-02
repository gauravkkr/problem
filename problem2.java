import java.util.*;

public class Problem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Use nextLine() for strings and fix typo 'nextline' to 'nextLine'
        String beginWord = sc.nextLine();
        String endWord = sc.nextLine();
        
        List<String> wordList = new ArrayList<>();
        while (sc.hasNextLine()) {
            String word = sc.nextLine();
            if (word.isEmpty()) break; // Stop reading on empty line
            wordList.add(word);
        }
        
        // Execute the search and print the result
        int result = onlyOneDiff(beginWord, endWord, wordList);
        System.out.println(result);
    }

    // public static int onlyOneDiff(String start, String end, List<String> wordList) {
    //     for(int i=0; i<Start.length; i++){
    //         for(int j =0; j<end.length; j++){
    //             if(Start.charAt(i).equals(end.charAt(i))){
    //                 System.exit();
    //             }
    //         }
    //     }
    // }