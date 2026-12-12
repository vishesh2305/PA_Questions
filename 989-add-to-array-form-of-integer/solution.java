// 989. Add to Array-Form of Integer
// https://leetcode.com/problems/add-to-array-form-of-integer/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-13 00:21:36
// Runtime:    2 ms (beats 99.81%)
// Memory:     47.3 MB (beats 36.74%)
// Topics:     Array, Math

class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
        List<Integer> result = new ArrayList<>();

        int carry = 0;

        for(int i=num.length-1; i>=0; i--){
            int sum = num[i] + (k%10) + carry;
            k /= 10;
            carry = sum / 10;
            num[i] = sum%10;
        }

        while(k > 0 || carry > 0){
            int sum = (k%10) + carry;
            k/=10;
            result.add(sum % 10);
            carry = sum/10;
        }

        Collections.reverse(result);
        for(int i : num){
            result.add(i);
        }
        return result;
    }
}
