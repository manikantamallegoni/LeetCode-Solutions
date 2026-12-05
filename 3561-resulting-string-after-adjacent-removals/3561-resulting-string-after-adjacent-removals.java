
class Solution {
    public String resultingString(String s) {

        int n = s.length();

        char[] st = new char[n];
        int top = 0;

        for (int i = 0; i < n; i++) {

            char curr = s.charAt(i);

            if (top > 0 &&
                (Math.abs(st[top - 1] - curr) == 1 ||
                 Math.abs(st[top - 1] - curr) == 25)) {

                top--;
            }
            else {
                st[top] = curr;
                top++;
            }
        }

        return new String(st, 0, top);
    }
}
