import java.util.*;

class Solution {
    public int countSubset(int[] arr, int k) {
        int n = arr.length;
        int mid = n / 2;

        int[] left = Arrays.copyOfRange(arr, 0, mid);
        int[] right = Arrays.copyOfRange(arr, mid, n);

        ArrayList<Integer> lsum = new ArrayList<>();
        ArrayList<Integer> rsum = new ArrayList<>();

        gen(left, 0, 0, lsum);
        gen(right, 0, 0, rsum);

        Collections.sort(rsum);

        int ans = 0;
        for (int s : lsum) {
            int need = k - s;
            ans += upper(rsum, need) - lower(rsum, need);
        }

        return ans;
    }

    void gen(int[] a, int i, int sum, ArrayList<Integer> list) {
        if (i == a.length) {
            list.add(sum);
            return;
        }
        gen(a, i + 1, sum, list);
        gen(a, i + 1, sum + a[i], list);
    }

    int lower(ArrayList<Integer> a, int x) {
        int l = 0, r = a.size();
        while (l < r) {
            int m = (l + r) / 2;
            if (a.get(m) < x) l = m + 1;
            else r = m;
        }
        return l;
    }

    int upper(ArrayList<Integer> a, int x) {
        int l = 0, r = a.size();
        while (l < r) {
            int m = (l + r) / 2;
            if (a.get(m) <= x) l = m + 1;
            else r = m;
        }
        return l;
    }
          }
