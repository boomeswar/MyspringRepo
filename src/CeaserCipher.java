/******************************************************************************

 Online Java Compiler.
 Code, Compile, Run and Debug java program online.
 Write your code in this editor and press "Run" button to execute it.

 *******************************************************************************/

public class CeaserCipher {
    public static String caesarCipher(String text, int num) {
        StringBuilder result = new StringBuilder();

        for (char ch : text.toCharArray()) {
            if (Character.isLetter(ch)) {
                boolean isUpperCase = Character.isUpperCase(ch);
                ch = Character.toUpperCase(ch);

                int shifted = ch + num;

                if (shifted > 'Z') {
                    shifted -= 26;
                }

                if (!isUpperCase) {
                    shifted = shifted + 32;
                }

                result.append((char) shifted);
            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String inputStr = "Hello";
        int num = 2;
        String outputStr = caesarCipher(inputStr, num);
        String challengeToken = "20su56p1fa";
        String finalOutput = new StringBuilder(outputStr).reverse().toString() + ":" + new StringBuilder(challengeToken).reverse().toString();

        System.out.println("Input: \"" + inputStr + "\" & num " + num);
        System.out.println("Output: " + outputStr);
        System.out.println("Final Output: " + finalOutput);
    }
}