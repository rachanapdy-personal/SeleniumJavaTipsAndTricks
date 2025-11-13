public class SplitExample {
    static void main(String[] args) {
        String str = "abc-2019";
        String[] input = str.split("-");

        for(String part : input) {
            System.out.println("[" + part + "] ");
            System.out.println();
        }
    }
}
