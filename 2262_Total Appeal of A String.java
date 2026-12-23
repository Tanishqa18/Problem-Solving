class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];

        long result = 0;
        long current = 0;

        for (int i = 0; i < 26; i++) {
            last[i] = -1;
        }

        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i) - 'a';

            current += i - last[ch];

            result += current;

            last[ch] = i;
        }

        return result;
    }
}
