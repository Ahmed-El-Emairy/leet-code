public class P44_Wildcard_Matching {
    public boolean isMatch(String s, String p) {
        int stringLength = s.length();
        int patternLength = p.length();
        int stringPointer = 0;
        int patternPointer = 0;

        int lastStarPosition = -1;
        int starIntervalStart = -1;

        while (stringPointer < stringLength) {
            if (patternPointer < patternLength
                    && (s.charAt(stringPointer) == p.charAt(patternPointer)
                            || p.charAt(patternPointer) == '?')) {
                stringPointer++;
                patternPointer++;
            } else if (patternPointer < patternLength && p.charAt(patternPointer) == '*') {
                lastStarPosition = patternPointer;
                patternPointer++;
                starIntervalStart = stringPointer;
            } else if (lastStarPosition != -1) {
                patternPointer = lastStarPosition + 1;
                starIntervalStart++;
                stringPointer = starIntervalStart;
            } else
                return false;
        }

        while (patternPointer < patternLength && p.charAt(patternPointer) == '*')
            patternPointer++;

        return patternPointer == patternLength;
    }
}
