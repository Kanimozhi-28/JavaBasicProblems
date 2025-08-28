public class stringpalindrome {public class StringPalindrome {
    public static void main(String[] args) {
        String s = "madam";
        String rev = "";

        for (int i = s.length() - 1; i >= 0; i--) {
            rev += s.charAt(i);
        }

        if (s.equals(rev))
            System.out.println(s + " is Palindrome");
        else
            System.out.println(s + " is Not Palindrome");
    }
}

    
}
