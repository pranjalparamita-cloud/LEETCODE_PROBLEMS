class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();

        for (char c : s.toCharArray()) {
            int n = sb.length();
            if (n > 0 && isConsecutive(sb.charAt(n - 1), c)) {
                sb.deleteCharAt(n - 1);
            } else {
                sb.append(c);
            }
        }

        return sb.toString();
    }

    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }
}