public class ReverseWordsWhenStringHavingDoubleQuotes {
    static void main(String[] args) {
        String input = "\"I Love Java\"";
        input = input.replace("\"","");
        String[] strArr = input.split(" "); // split into words

        // reverse and print
        String reverse = "";
        for(int i= strArr.length-1 ; i>=0 ; i--)
        {
            String temp = "";
            for(int j = strArr[i].length()-1 ; j>=0 ;j--)
            {
                temp = temp + strArr[i].charAt(j);
            }
            reverse = reverse+temp + " ";
        }
        System.out.println(reverse.toString());
    }
}
