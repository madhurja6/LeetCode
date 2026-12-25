class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> list = new ArrayList<>();
        int arr[] = new int[nums.length];
        for (int i : nums) {
            if (arr[i - 1] == 1)
                list.add(i);
            arr[i - 1]++;
        }
        return list;
    }
}