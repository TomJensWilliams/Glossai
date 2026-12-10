## Unconditional Beginning Portion:

| Language | Unconditional Beginning Portion                     |
| -------- | --------------------------------------------------- |
| Python3  | class Solution:                                     |
| Python   | class Solution(object):                             |
| C++      | class Solution {<br>&nbsp;&nbsp;&nbsp;&nbsp;public: |
| Java     | class Solution {                                    |
| C#       | public class Solution {                             |
| Swift    | class Solution {                                    |
| Rust     | impl Solution {                                     |
| Kotlin   | class Solution {                                    |
| Scala    | object Solution {                                   |
| PHP      | class Solution {                                    |
| Dart     | class Solution {                                    |
| Elixir   | defmodule Solution do                               |

| Not Applicable |
| -------------- |
| C              |
| Go             |
| JavaScript     |
| TypeScript     |
| Ruby           |
| Erlang         |
| Racket         |

## First Unconditional Variable Portion:

| Language | Unconditional Beginning Portion                                                                                                                                                                                                                     |
| -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Python 3 | def functionName(self, variableName: variableType, ...) -> variableType:                                                                                                                                                                            |
| Python   | def functionName(self, variableName, ...):<br>&nbsp;&nbsp;&nbsp;&nbsp;"""<br>&nbsp;&nbsp;&nbsp;&nbsp;:type variableName: variableType<br>&nbsp;&nbsp;&nbsp;&nbsp;...<br>&nbsp;&nbsp;&nbsp;&nbsp;:rtype: variableType<br>&nbsp;&nbsp;&nbsp;&nbsp;""" |
| C        | variableType functionName(variableType variableName, ...) {                                                                                                                                                                                         |
|          |                                                                                                                                                                                                                                                     |
|          |                                                                                                                                                                                                                                                     |
|          |                                                                                                                                                                                                                                                     |
|          |                                                                                                                                                                                                                                                     |
|          |                                                                                                                                                                                                                                                     |

| Not Applicable |
| -------------- |
|                |

    vector<int> twoSum(vector<int>& nums, int target) {
    ListNode* addTwoNumbers(ListNode* l1, ListNode* l2) {
    int lengthOfLongestSubstring(string s) {
    double findMedianSortedArrays(vector<int>& nums1, vector<int>& nums2) {
            string longestPalindrome(string s) {
    string convert(string s, int numRows) {
    int reverse(int x) {

## Ending Portion:

| Language | Unconditional Beginning Portion |
| -------- | ------------------------------- |
| C        | }                               |
| C++      | &nbsp;&nbsp;&nbsp;&nbsp;}<br>}; |
| Java     |                                 |
| C#       | &nbsp;&nbsp;&nbsp;&nbsp;}<br>}  |
|          |                                 |
|          |                                 |
|          |                                 |
|          |                                 |
|          |                                 |

| Not Applicable |
| -------------- |
| Python3        |
| Python         |

## Conditional Beginning Portion:

### Python3:

```
# Definition for singly-linked list.
# class ListNode(object):
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
```

### Python:

```
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
```

### C:

```
/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */
```

### C++:

```
/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode() : val(0), next(nullptr) {}
 *     ListNode(int x) : val(x), next(nullptr) {}
 *     ListNode(int x, ListNode *next) : val(x), next(next) {}
 * };
 */
```

### Java:

```
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
```

### C#:

```
/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */
```

### Go:

```
/**
 * Definition for singly-linked list.
 * type ListNode struct {
 *     Val int
 *     Next *ListNode
 * }
 */
```

### Swift:

```
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     public var val: Int
 *     public var next: ListNode?
 *     public init() { self.val = 0; self.next = nil; }
 *     public init(_ val: Int) { self.val = val; self.next = nil; }
 *     public init(_ val: Int, _ next: ListNode?) { self.val = val; self.next = next; }
 * }
 */
```

### Rust:

```
// Definition for singly-linked list.
// #[derive(PartialEq, Eq, Clone, Debug)]
// pub struct ListNode {
//   pub val: i32,
//   pub next: Option<Box<ListNode>>
// }
//
// impl ListNode {
//   #[inline]
//   fn new(val: i32) -> Self {
//     ListNode {
//       next: None,
//       val
//     }
//   }
// }
```

### Kotlin:

```
/**
 * Example:
 * var li = ListNode(5)
 * var v = li.`val`
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */
```

### Scala:

```
/**
 * Definition for singly-linked list.
 * class ListNode(_x: Int = 0, _next: ListNode = null) {
 *   var next: ListNode = _next
 *   var x: Int = _x
 * }
 */
```

### PHP:

```
/**
 * Definition for a singly-linked list.
 * class ListNode {
 *     public $val = 0;
 *     public $next = null;
 *     function __construct($val = 0, $next = null) {
 *         $this->val = $val;
 *         $this->next = $next;
 *     }
 * }
 */
```

### JavaScript:

```
/**
 * Definition for singly-linked list.
 * function ListNode(val, next) {
 *     this.val = (val===undefined ? 0 : val)
 *     this.next = (next===undefined ? null : next)
 * }
 */
```

### TypeScript:

```
/**
 * Definition for singly-linked list.
 * class ListNode {
 *     val: number
 *     next: ListNode | null
 *     constructor(val?: number, next?: ListNode | null) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.next = (next===undefined ? null : next)
 *     }
 * }
 */
```

### Ruby:

```
# Definition for singly-linked list.
# class ListNode
#     attr_accessor :val, :next
#     def initialize(val = 0, _next = nil)
#         @val = val
#         @next = _next
#     end
# end
```

### Dart:

```
/**
 * Definition for singly-linked list.
 * class ListNode {
 *   int val;
 *   ListNode? next;
 *   ListNode([this.val = 0, this.next]);
 * }
 */
```

### Elixir:

```
# Definition for singly-linked list.
#
# defmodule ListNode do
#   @type t :: %__MODULE__{
#           val: integer,
#           next: ListNode.t() | nil
#         }
#   defstruct val: 0, next: nil
# end
```

### Erlang:

```
%% Definition for singly-linked list.
%%
%% -record(list_node, {val = 0 :: integer(),
%%                     next = null :: 'null' | #list_node{}}).
```

### Racket:

```
; Definition for singly-linked list:
#|

; val : integer?
; next : (or/c list-node? #f)
(struct list-node
  (val next) #:mutable #:transparent)

; constructor
(define (make-list-node [val 0])
  (list-node val #f))

|#
```

## Just C:

Problem 1:

```
/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
```
