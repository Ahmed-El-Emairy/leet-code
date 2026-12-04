public class P3884_First_Matching_Character_From_Both_Ends {
    public int firstMatchingIndex(String s) {
        for (int i = 0; i < s.length() / 2 + 1; i++)
            if (s.charAt(i) == s.charAt(s.length() - i - 1))
                return i;

        return -1;
    }
}
