import java.util.*;

public class LeecodeMain {
    public static void main(String[] args) {
        int [] nums = {-1,0,1,2,-1,-4};
        List<List<Integer>> lists = new ArrayList<>();
        Solution15 solution15 = new Solution15();
        lists = solution15.threeSum(nums);
        System.out.println("lists = " + lists);
    }



    // 283. 移动零
    class Solution283 {
        public static void moveZeroes(int[] nums) {
            int zeroCounter = 0;
            int len = nums.length;
            for(int i = 0; i < len; i++ ){
                if(nums[i] == 0){
                    zeroCounter++;
                }
                else{
                    nums[i-zeroCounter] = nums[i];
                }
            }
            while(zeroCounter!=0){
                nums[--len] = 0;
                zeroCounter--;
            }
        }
    }

    // 11. 盛最多水的容器
    class Solution11 {
        public static int maxArea(int[] height) {
            int l = 0, r = height.length - 1;
            int ans = 0;
            while (l < r) {
                int area = Math.min(height[l], height[r]) * (r - l);
                ans = Math.max(ans, area);
                if (height[l] <= height[r]) {
                    ++l;
                }
                else {
                    --r;
                }
            }
            return ans;
        }
    }

    // 15. 三数之和
     static class Solution15 {
        public List<List<Integer>> threeSum(int[] nums) {
            List<List<Integer>> ans = new ArrayList();
            int len = nums.length;
            if(nums == null || len < 3) return ans;
            Arrays.sort(nums); // 排序
            for (int i = 0; i < len ; i++) {
                if(nums[i] > 0) break; // 如果当前数字大于0，则三数之和一定大于0，所以结束循环
                if(i > 0 && nums[i] == nums[i-1]) continue; // 第一部去重i指针，遍历过的主元素不用重复做
                int L = i+1;
                int R = len-1;
                while(L < R){
                    int sum = nums[i] + nums[L] + nums[R];
                    if(sum == 0){
                        ans.add(Arrays.asList(nums[i],nums[L],nums[R]));
                        while (L<R && nums[L] == nums[L+1]) L++; // 在元素部分进行去重，从而省去数组去重的步骤
                        while (L<R && nums[R] == nums[R-1]) R--; // 去重
                        L++;
                        R--;
                    }
                    else if (sum < 0) L++;
                    else if (sum > 0) R--;
                }
            }
            return ans;
        }
    }

    static class Solution3 {// 3. 无重复字符的最长子串
        public int lengthOfLongestSubstring(String s) {
            char [] ss = s.toCharArray();
            Set < Character > set = new HashSet < > ();//去重
            int res = 0;
            for (int i = 0, j = 0; i < ss.length; ++i){//每一轮右端点都扩一个。
                char ch = ss[i]; //right指向的元素，也是当前要考虑的元素
                while (set.contains(ch)){//set中有ch，则缩短左边界，同时从set集合出元素
                    set.remove(ss[j]);
                    j++;
                }
                set.add(ch);//别忘。将当前元素加入
                res = Math.max(res, i - j + 1);//计算当前不重复子串的长度。
            }
            return res;
        }
    }

}
