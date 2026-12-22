class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> hp = new HashMap<>();

        for (char x : s.toCharArray()) {
            hp.put(x, hp.getOrDefault(x, 0) + 1);
        }

        int extra = hp.size() - k;
        if (extra <= 0) return 0;

        List<Integer> counts = new ArrayList<>(hp.values());
        Collections.sort(counts);

        int deletions = 0;
        for (int i = 0; i < extra; i++) {
            deletions += counts.get(i);
        }

        return deletions;
    }
}