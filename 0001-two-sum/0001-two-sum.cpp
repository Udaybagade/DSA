class Solution {
public:
    vector<int> twoSum(vector<int>& nums, int target) {
        vector<int> ans;
        unordered_map<int,int> map;
        for(int i=0;i<nums.size();i++){
            int tar=target-nums[i];
            if(map.find(tar) != map.end()){
                ans.push_back(map[tar]);
                ans.push_back(i);
                break;
            }
            map[nums[i]]=i;
        }
        return ans;
    }
};