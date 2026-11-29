import java.util.*;

class Solution {
    public String replaceWords(List<String> dictionary, String sentence) {
        Set<String> set = new HashSet<>(dictionary);

        StringBuilder result = new StringBuilder();

        String[] words = sentence.split(" ");

        for (String word : words) {
            String root = word;

            for (int i = 1; i <= word.length(); i++) {
                String prefix = word.substring(0, i);

                if (set.contains(prefix)) {
                    root = prefix;
                    break;
                }
            }

            if (result.length() > 0) {
                result.append(" ");
            }

            result.append(root);
        }

        return result.toString();
    }
}