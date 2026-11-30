class Solution(object):
    def reverseString(self, s):
        """
        :type s: List[str]
        :rtype: None Do not return anything, modify s in-place instead.
        """
# Start Here
        start = 0 # int
        end = len(s) - 1 # int
        while (start < end):
            temp = s[start] # int
            s[start] = s[end]
            s[end] = temp
            start += 1
            end -= 1
# End Here
"""
Java Tabs: 
2
Java Start:
class Solution {
    public void reverseString(char[] s) {
Java End:
    }
}
JavaScript Tabs:
1
JavaScript Start:
/**
 * @param {character[]} s
 * @return {void} Do not return anything, modify s in-place instead.
 */
var reverseString = function(s) {
JavaScript End:
    } 
};
Ruby Tabs:
1
Ruby Start:
# @param {Character[]} s
# @return {Void} Do not return anything, modify s in-place instead.
def reverse_string(s)
Ruby End:
    end
end
"""