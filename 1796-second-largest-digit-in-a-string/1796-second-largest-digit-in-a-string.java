class Solution {
    public int secondHighest(String s) {
        int first = -1, second = -1;
        for (char c : s.toCharArray()) {
            if (c >= '0' && c <= '9') {
                int n = c - '0';
                if (first < n) {
                    second = first;
                    first = n;
                } else if (n > second && n < first)
                    second = n;
            }
        }
        return second;
    }
}