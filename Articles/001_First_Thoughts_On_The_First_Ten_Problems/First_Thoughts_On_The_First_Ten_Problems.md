C > C++ > Rust > Go >
Swift > Dart > C# >
Java > Kotlin > Scala >
Racket > Erlang > Elixir >
Ruby > Python > PHP > JavaScript > TypeScript

## Unconditional Beginning Portion:

| Language | Unconditional Beginning Portion |
| -------- | ------------------------------- |
| C++      | class Solution {<br>public:     |
| Rust     | impl Solution {                 |
| Swift    | class Solution {                |
| Dart     | class Solution {                |
| C#       | public class Solution {         |
| Java     | class Solution {                |
| Kotlin   | class Solution {                |
| Scala    | object Solution {               |
| Elixir   | defmodule Solution do           |
| Python3  | class Solution:                 |
| Python   | class Solution(object):         |
| PHP      | class Solution {                |

| Not Applicable |
| -------------- |
| C              |
| Go             |
| Racket         |
| Erlang         |
| Ruby           |
| JavaScript     |
| TypeScript     |

## First Unconditional Variable Portion:

| Language   | First Unconditional Variable Portion                                                                                                                                                                                                                |
| ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| C          | variableType functionName(variableType variableName, ...) {                                                                                                                                                                                         |
| C++        | varialbeType functionName(variableType variableName, ...) {                                                                                                                                                                                         |
| Rust       | pub fn functionName(variableName: variableType, ...) -> variableType {                                                                                                                                                                              |
| Go         | func functionName(variableName variableType, ...) variableType {                                                                                                                                                                                    |
| Swift      | func functionName(\_ variableName: variableType, ...) -> variableType {                                                                                                                                                                             |
| Dart       | variableType functionName(variableType variableName, ...) {                                                                                                                                                                                         |
| C#         | public variableType functionName (variableType varialbeName, ...) {                                                                                                                                                                                 |
| Java       | public variableType functionName (variableType variableName, ...) {                                                                                                                                                                                 |
| Kotlin     | fun functionName(variableName: variableType, ...): variableType{                                                                                                                                                                                    |
| Scala      | def functionName(variableName: variableType, ...): variableType = {                                                                                                                                                                                 |
| Racket     | (define/contract (function-name variable-name ...)<br>&nbsp;&nbsp;&nbsp;&nbsp;(-> variable-type? ...)<br>&nbsp;&nbsp;&nbsp;&nbsp;)                                                                                                                  |
| Erlang     |                                                                                                                                                                                                                                                     |
| Elixir     |                                                                                                                                                                                                                                                     |
| Ruby       |                                                                                                                                                                                                                                                     |
| Python 3   | def functionName(self, variableName: variableType, ...) -> variableType:                                                                                                                                                                            |
| Python     | def functionName(self, variableName, ...):<br>&nbsp;&nbsp;&nbsp;&nbsp;"""<br>&nbsp;&nbsp;&nbsp;&nbsp;:type variableName: variableType<br>&nbsp;&nbsp;&nbsp;&nbsp;...<br>&nbsp;&nbsp;&nbsp;&nbsp;:rtype: variableType<br>&nbsp;&nbsp;&nbsp;&nbsp;""" |
| PHP        |                                                                                                                                                                                                                                                     |
| JavaScript |                                                                                                                                                                                                                                                     |
| TypeScript |                                                                                                                                                                                                                                                     |

| Not Applicable |
| -------------- |
|                |

| To Be Covered Later |
| ------------------- |

| Scala Pattern functionPattern = Pattern.compile(
"(\\w+)\\s+(\\w+)\\(([^)]_)\\)\\s_\\{"
);Pattern functionPattern = Pattern.compile(
"(\\w+)\\s+(\\w+)\\(([^)]_)\\)\\s_\\{"
);Pattern functionPattern = Pattern.compile(
"(\\w+)\\s+(\\w+)\\(([^)]_)\\)\\s_\\{"
);asdasdfPattern functionPattern = Pattern.compile(
"(\\w+)\\s+(\\w+)\\(([^)]_)\\)\\s_\\{"
);Pattern functionPattern = Pattern.compile(
"(\\w+)\\s+(\\w+)\\(([^)]_)\\)\\s_\\{";

## Ending Portion:

| Language   | Ending Portion                  |
| ---------- | ------------------------------- |
| C          | }                               |
| C++        | &nbsp;&nbsp;&nbsp;&nbsp;}<br>}; |
| Rust       |                                 |
| Go         |                                 |
| Swift      |                                 |
| Dart       |                                 |
| C#         | &nbsp;&nbsp;&nbsp;&nbsp;}<br>}  |
| Java       |                                 |
| Kotlin     |                                 |
| Scala      |                                 |
| Racket     |                                 |
| Erlang     |                                 |
| Elixir     |                                 |
| Ruby       |                                 |
| PHP        |                                 |
| JavaScript |                                 |
| TypeScript |                                 |

| Not Applicable |
| -------------- |
| Python3        |
| Python         |

## Conditional Beginning Portion:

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

### Erlang:

```
%% Definition for singly-linked list.
%%
%% -record(list_node, {val = 0 :: integer(),
%%                     next = null :: 'null' | #list_node{}}).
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

## Variable Types:

| Variable            | \|  | C                 | C++         | Rust                  | Go         | Swift | Dart      | C#    | Java  | Kotlin | Scala | Racket | Erlang | Elixir | Ruby | Python3 | Python | PHP | JavaScript | TypeScript |
| ------------------- | --- | ----------------- | ----------- | --------------------- | ---------- | ----- | --------- | ----- | ----- | ------ | ----- | ------ | ------ | ------ | ---- | ------- | ------ | --- | ---------- | ---------- |
| Problem 1<br>Return | \|  | int\*             | vector<int> | Vec<i32>              | []int      | [Int] | List<int> | int[] | int[] |        |       |        |        |        |      |         |        |     |            |            |
| Nums                | \|  | int\*             | vector<int> | Vec<i32>              | []int      | [Int] | List<int> | int[] | int[] |        |       |        |        |        |      |         |        |     |            |            |
| Target              | \|  | int               | int         | i32                   | int        | Int   | int       | int   | int   |        |       |        |        |        |      |         |        |     |            |            |
| Problem 2<br>Return | \|  | struct ListNode\* | ListNode\*  | Option<Box<ListNode>> | \*ListNode |       |           |       |       |        |       |        |        |        |      |         |        |     |            |            |
| l1                  | \|  | struct ListNode\* | ListNode\*  | Option<Box<ListNode>> | \*ListNode |       |           |       |       |        |       |        |        |        |      |         |        |     |            |            |
| l2                  | \|  | struct ListNode\* | ListNode\*  | Option<Box<ListNode>> | \*ListNode |       |           |       |       |        |       |        |        |        |      |         |        |     |            |            |
|                     | \|  |                   |             |                       |            |       |           |       |       |        |       |        |        |        |      |         |        |     |            |            |
|                     | \|  |                   |             |                       |            |       |           |       |       |        |       |        |        |        |      |         |        |     |            |            |
|                     | \|  |                   |             |                       |            |       |           |       |       |        |       |        |        |        |      |         |        |     |            |            |
|                     | \|  |                   |             |                       |            |       |           |       |       |        |       |        |        |        |      |         |        |     |            |            |
|                     | \|  |                   |             |                       |            |       |           |       |       |        |       |        |        |        |      |         |        |     |            |            |
|                     | \|  |                   |             |                       |            |       |           |       |       |        |       |        |        |        |      |         |        |     |            |            |
|                     | \|  |                   |             |                       |            |       |           |       |       |        |       |        |        |        |      |         |        |     |            |            |
|                     | \|  |                   |             |                       |            |       |           |       |       |        |       |        |        |        |      |         |        |     |            |            |
|                     | \|  |                   |             |                       |            |       |           |       |       |        |       |        |        |        |      |         |        |     |            |            |
|                     | \|  |                   |             |                       |            |       |           |       |       |        |       |        |        |        |      |         |        |     |            |            |

## Just C:

Problem 1:

```
/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
```
