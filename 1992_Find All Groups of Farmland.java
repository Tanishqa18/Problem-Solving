
class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> list = new ArrayList<>();

        int m = land.length;
        int n = land[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {
                    int r = i;
                    int c = j;

                    while (c < n && land[i][c] == 1) {
                        c++;
                    }

                    while (r < m && land[r][j] == 1) {
                        r++;
                    }

                    list.add(new int[]{i, j, r - 1, c - 1});

                    for (int x = i; x < r; x++) {
                        for (int y = j; y < c; y++) {
                            land[x][y] = 0;
                        }
                    }
                }
            }
        }

        return list.toArray(new int[list.size()][]);
    }
}
