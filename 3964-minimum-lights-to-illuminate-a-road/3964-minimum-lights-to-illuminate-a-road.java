class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Mark ranges covered by existing working bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left] += 1;
                diff[right + 1] -= 1;
            }
        }

        // Convert diff array into actual illumination count at each position
        int curr = 0;
        for (int i = 0; i < n; i++) {
            curr += diff[i];
            diff[i] = curr;
        }

        // 2. Greedily place new bulbs to cover dark positions
        int added = 0;
        int i = 0;
        while (i < n) {
            if (diff[i] > 0) {
                i++;
            } else {
                // Place bulb at i + 1 to cover i, i + 1, and i + 2
                added++;
                i += 3;
            }
        }

        return added;
    }
}