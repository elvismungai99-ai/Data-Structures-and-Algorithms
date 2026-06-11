public class StringBuilderExample {
    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder();
        String[] words = {"data", "and", "algorithm"};

        for (String w : words) {
            sb.append(w).append(" ");
        }
        String result = sb.toString().trim();

        System.out.println(result);
    }
}
