class FreqStack {
    int[] arr;
    int top;
    HashMap<Integer, Integer> map;

    public FreqStack() {
        arr = new int[200001];
        top = 0;
        map = new HashMap<>();
    }

    public void push(int val) {
        arr[top++] = val;
        map.put(val, map.getOrDefault(val, 0) + 1);
    }

    public int pop() {
        int th = 0;
        int val = -1;
        int k = 0;

        // Find maximum frequency
        for (int i : map.keySet()) {
            th = Math.max(th, map.get(i));
        }

        // Find the most recent element with max frequency
        for (int i = top - 1; i >= 0; i--) {
            if (map.get(arr[i]) == th) {
                val = arr[i];
                k = i;
                break;
            }
        }

        // Shift remaining elements
        for (int i = k; i < top - 1; i++) {
            arr[i] = arr[i + 1];
        }

        top--;

        // Update frequency
        map.put(val, map.get(val) - 1);

        if (map.get(val) == 0) {
            map.remove(val);
        }

        return val;
    }
}