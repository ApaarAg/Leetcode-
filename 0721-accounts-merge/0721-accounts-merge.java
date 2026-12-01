
class Solution {

    int[] parent;
    int[] rank;

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public void union(int x, int y) {
        int px = find(x);
        int py = find(y);

        if (px == py) return;

        if (rank[px] < rank[py]) {
            parent[px] = py;
        } 
        else if (rank[px] > rank[py]) {
            parent[py] = px;
        } 
        else {
            parent[py] = px;
            rank[px]++;
        }
    }

    public List<List<String>> accountsMerge(
        List<List<String>> accounts) {

        int n = accounts.size();

        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        HashMap<String, Integer> map = new HashMap<>();

        // Step 1: Connect accounts sharing emails
        for (int i = 0; i < n; i++) {

            for (int j = 1; j < accounts.get(i).size(); j++) {

                String email = accounts.get(i).get(j);

                if (map.containsKey(email)) {
                    union(i, map.get(email));
                } 
                else {
                    map.put(email, i);
                }
            }
        }

        // Step 2: Group emails by DSU parent
        HashMap<Integer, TreeSet<String>> groups =
            new HashMap<>();

        for (String email : map.keySet()) {

            int root = find(map.get(email));

            groups.putIfAbsent(root, new TreeSet<>());
            groups.get(root).add(email);
        }

        // Step 3: Construct answer
        List<List<String>> result = new ArrayList<>();

        for (int root : groups.keySet()) {

            List<String> merged = new ArrayList<>();

            merged.add(accounts.get(root).get(0));
            merged.addAll(groups.get(root));

            result.add(merged);
        }

        return result;
    }
}
