// 901. Online Stock Span
// Difficulty: Medium
// Topics: Stack, Design, Monotonic Stack, Data Stream
// Problem: https://leetcode.com/problems/online-stock-span/

class StockSpanner {

    Stack<Integer> prices;
    Stack<Integer> spans;

    public StockSpanner() {
        prices = new Stack<>();
        spans = new Stack<>();
    }

    public int next(int price) {

        int span = 1;

        while (!prices.isEmpty() && prices.peek() <= price) {
            prices.pop();
            span += spans.pop();
        }

        prices.push(price);
        spans.push(span);

        return span;
    }
}
