class ReverseUsingStreams {
    public static void main(String[] args) {

        String str = "Hello";

        String reversed = str.chars()
                             .mapToObj(c -> String.valueOf((char) c))
                             .reduce("", (a, b) -> b + a).toString();

        System.out.println("Reversed String: " + reversed);
    }
}