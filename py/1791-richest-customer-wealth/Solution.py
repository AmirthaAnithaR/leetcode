class Solution(object):
    def maximumWealth(self, accounts):
        """
        :type accounts: List[List[int]]
        :rtype: int
        """
        s = []
        for i in range(0,len(accounts)):
            s.append(sum(accounts[i]))  
        return max(s)