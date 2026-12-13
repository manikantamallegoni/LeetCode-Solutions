class Solution {
    public String replaceDigits(String s) {
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < s.length();) {

            char ch = s.charAt(i);
            i++;

            int num = 0;
            boolean found = false;

            while (i < s.length() && Character.isDigit(s.charAt(i))) {
                num = num * 10 + (s.charAt(i) - '0');
                i++;
                found = true;
            }

            ans.append(ch);

            if (found) {
                ans.append((char)(ch + num));
            }
        }

        return ans.toString();
    }
}