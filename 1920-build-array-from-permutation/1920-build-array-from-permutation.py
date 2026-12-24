class Solution:
    # def buildArray(self, nums: list[int]) -> list[int]:
    #     ans=[]
    #     for i in nums:
    #         ans.append(nums[i])
    #     return ans

    def buildArray(self, nums: list[int]) -> list[int]:
        return [nums[i] for i in nums]
        