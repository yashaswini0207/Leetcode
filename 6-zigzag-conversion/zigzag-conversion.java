class Solution {
    public String convert(String s, int numRows) {
        if (numRows == 1 || numRows >= s.length())
            return s;

        StringBuilder[] a = new StringBuilder[numRows];

        for (int i = 0; i < numRows; i++)
            a[i] = new StringBuilder();

        int r = 0, d = 1;

        for (char ch : s.toCharArray()) {
            a[r].append(ch);

            if (r == 0) d = 1;
            if (r == numRows - 1) d = -1;

            r += d;
        }

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < numRows; i++)
            ans.append(a[i]);

        return ans.toString();
    }
}