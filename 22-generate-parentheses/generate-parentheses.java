
class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> list = new ArrayList<>();
        generate(list, "", n, n);
        return list;
    }

    void generate(List<String> list, String s, int open, int close) {
        if (open == 0 && close == 0) {
            list.add(s);
            return;
        }
        if (open > 0) {
            generate(list, s + "(", open - 1, close);
        }
        if (close > open) {
            generate(list, s + ")", open, close - 1);
        }
    }
}