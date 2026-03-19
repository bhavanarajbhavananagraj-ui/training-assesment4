package Assignement4;
    public class LongestWord {
        public static void main(String[] args) {
            String str = "Java is very easy to learn";
            String[] words = str.split(" ");

            String longest = "";

            for (String word : words) {
                if (word.length() > longest.length()) {
                    longest = word;
                }
            }

            System.out.println("Longest word: " + longest);
        }
    }

