# Problem Analysis and Design

# 1. Real-World Context

At EIU, students must register subjects at the beginning of every semester.
The process is often difficult because students must:

* avoid timetable conflicts
* satisfy credit requirements
* prioritize important subjects
* create a balanced semester schedule

In real situations, students usually consult academic advisors to manually arrange their schedules. However, this process may:

* consume time
* create long waiting queues
* produce inconsistent scheduling decisions

Therefore, this problem models a simplified automatic course registration assistant.

The registration assistant attempts to:

* prioritize important subjects
* automatically detect timetable conflicts
* ensure semester credit limits are respected

The problem simulates how a real university scheduling support system could behave.

---

# 2. Problem Modeling

## 2.1 Subject Representation

Each subject contains multiple properties representing real academic information.

| Attribute | Meaning                                       |
| --------- | --------------------------------------------- |
| code      | Unique subject identifier                     |
| credits   | Number of semester credits                    |
| firstDay  | First weekly study day                        |
| secondDay | Second weekly study day                       |
| startTime | Starting hour                                 |
| duration  | Number of continuous study hours              |
| req       | Number of subjects using it as a prerequisite |

Example:

```text id="jlwm0t"
MATH103 4 0 2 8 2 12
```

This means:

| Property                | Value                |
| ----------------------- | -------------------- |
| Subject code            | MATH103              |
| Credits                 | 4                    |
| Study days              | Monday and Wednesday |
| Starting time           | 8:00                 |
| Duration                | 2 hours              |
| Prerequisite importance | 12                   |

---

## 2.2 Weekly Timetable Representation

The week contains 6 study days:

| Value | Day       |
| ----- | --------- |
| 0     | Monday    |
| 1     | Tuesday   |
| 2     | Wednesday |
| 3     | Thursday  |
| 4     | Friday    |
| 5     | Saturday  |

Each day stores 24 hourly slots:

```java id="zjnsjt"
boolean[24]
```

Meaning:

| Index | Time Interval |
| ----- | ------------- |
| 0     | 00:00 → 01:00 |
| 1     | 01:00 → 02:00 |
| ...   | ...           |
| 23    | 23:00 → 24:00 |

If:

```java id="8w6h4z"
occupied[i] == true
```

then that hour is already used by another subject.

---

# 3. Priority Rules

The registration system uses a greedy strategy.

Subjects are processed according to the following rules.

---

## 3.1 Higher Prerequisite Count

Subjects unlocking more future subjects are considered more important.

Reason:

In real academic systems, foundational subjects are prioritized because they affect future learning paths.

Example:

| Subject | req |
| ------- | --- |
| FIN239  | 15  |
| BUS101  | 4   |

FIN239 is processed first.

---

## 3.2 Higher Credits

If prerequisite counts are equal, subjects with larger credits are prioritized.

Reason:

Higher-credit subjects contribute more toward semester completion requirements.

Example:

| Subject | credits |
| ------- | ------- |
| PHYS101 | 4       |
| ENGL101 | 2       |

PHYS101 is processed first.

---

## 3.3 Lexicographical Order

If both req and credits are equal, subjects are sorted lexicographically.

Example:

```text id="o6c0rq"
BUS101 < CIVI101
```

Reason:

This guarantees deterministic output for the Online Judge system.

Without this rule, multiple valid outputs could exist, causing inconsistent judging behavior.

---

# 4. Greedy Registration Process

The registration assistant processes subjects one by one.

For every subject:

1. Extract the highest-priority subject
2. Check whether:

   * timetable conflict exists
   * credit limit would exceed 20
3. Add the subject if valid
4. Otherwise skip the subject

The process continues until all subjects are processed.

---

# 5. Conflict Detection

## 5.1 Definition of Conflict

Two subjects conflict if:

* they overlap in time
* on at least one common study day

---

## 5.2 Example

### Subject A

```text id="fyv5ar"
Monday Wednesday
8 -> 10
```

### Subject B

```text id="ry3jwf"
Monday Thursday
9 -> 11
```

Conflict occurs because:

```text id="svwv4j"
Monday:
9 -> 10 overlaps
```

Even though Thursday does not overlap.

Therefore, Subject B cannot be selected.

---

## 5.3 Conflict Checking Logic

For each hour:

```java id="4u0c5c"
for (int i = start;
     i < start + duration;
     i++)
```

the algorithm checks:

```java id="q8h4q7"
occupied[i]
```

If any hour is already occupied:

```java id="u8jlwm"
return false;
```

Otherwise the subject can be added safely.

---

# 6. Credit Constraints

The university requires:

```text id="4jh2tq"
12 <= totalCredits <= 20
```

---

## 6.1 Maximum Credit Rule

Before adding a subject:

```java id="d74x7n"
if (totalCredits + credits > 20)
```

the subject is skipped.

This guarantees the semester never exceeds the university limit.

---

## 6.2 Minimum Credit Rule

After processing all subjects:

* if total credits ≥ 12

  * output the selected subjects
* otherwise:

  * print:

```text id="2v70ol"
No satisfied group of subjects
```

---

# 7. Why Greedy Instead of Backtracking?

A globally optimal scheduler could use:

* subset search
* dynamic programming
* backtracking

However, those approaches would significantly increase:

* implementation complexity
* debugging difficulty
* time complexity

This assignment instead models a practical real-world heuristic scheduling assistant.

Advantages of the greedy approach:

| Advantage     | Explanation                               |
| ------------- | ----------------------------------------- |
| Simple        | Easy to implement and understand          |
| Efficient     | Suitable for large input sizes            |
| Deterministic | Produces stable outputs                   |
| Realistic     | Similar to practical registration systems |

Therefore, greedy scheduling is sufficient for this problem.

---

# 8. Data Structures Used

# 8.1 PriorityQueue

The PriorityQueue automatically maintains subject ordering.

Comparator logic:

```java id="bh8n3f"
req descending
credits descending
code ascending
```

---

## Why PriorityQueue?

Advantages:

* automatic sorting
* efficient insertion/removal
* clean implementation

Complexities:

| Operation | Complexity |
| --------- | ---------- |
| insert    | O(log N)   |
| remove    | O(log N)   |

---

# 8.2 Boolean Schedule Arrays

Each weekday uses:

```java id="8jgz7g"
boolean[24]
```

Advantages:

* constant-time access
* low memory usage
* fast overlap checking

Alternative structures such as interval trees or linked lists would unnecessarily increase complexity for this assignment.

---

# 9. Correctness Discussion

The algorithm guarantees several important properties.

---

## 9.1 No Timetable Overlap

A subject is added only after checking every occupied hour.

Therefore:

* no selected subjects overlap

---

## 9.2 Credit Limit Safety

Subjects exceeding 20 credits are skipped.

Therefore:

```text id="xkc1gz"
totalCredits <= 20
```

always holds.

---

## 9.3 Deterministic Output

Tie-breaking rules ensure:

* same input
* same output

This is important for automatic judging systems.

---

## 9.4 Valid Semester Verification

The system outputs subjects only if:

```text id="9jlwm9"
12 <= totalCredits <= 20
```

Otherwise:

```text id="j19a5m"
No satisfied group of subjects
```

is printed.

---

# 10. Complexity Analysis

# 10.1 Priority Queue Construction

For N subjects:

```text id="71kzj1"
O(N log N)
```

because every insertion requires logarithmic complexity.

---

# 10.2 Conflict Checking

Each subject checks at most:

```text id="k4v6n4"
duration <= 6
```

hours on two days.

Thus the checking cost is effectively constant.

---

# 10.3 Overall Complexity

The dominant operation is PriorityQueue processing.

Final complexity:

```text id="o5n3t8"
O(N log N)
```

This is efficient for:

```text id="t8l4y2"
N <= 1000
```

---

# 11. Space Complexity

## 11.1 Subject Storage

The priority queue stores all subjects:

```text id="kqxqhr"
O(N)
```

---

## 11.2 Weekly Schedule

The timetable stores:

```java id="rj4fyf"
6 * 24
```

boolean values.

This requires constant memory:

```text id="x8rmju"
O(1)
```

---

# 12. Test Case Design

The official test suite is designed to evaluate both correctness and robustness.

---

# 12.1 Basic Valid Cases

Purpose:

* verify normal scheduling behavior

Characteristics:

* no overlaps
* valid credit range

---

# 12.2 Timetable Conflict Cases

Purpose:

* verify overlap detection

Cases include:

* exact overlap
* partial overlap
* overlap on only one day

---

# 12.3 Boundary Credit Cases

Purpose:

* verify semester limits

Cases include:

* exactly 12 credits
* exactly 20 credits

---

# 12.4 Tie-Breaking Cases

Purpose:

* verify comparator correctness

Cases include:

* same req
* same credits
* lexicographical ordering

---

# 12.5 Impossible Cases

Purpose:

* verify invalid semester handling

Examples:

* all subjects overlap
* total credits never reach 12

Expected output:

```text id="wpkjlwm"
No satisfied group of subjects
```

---

# 12.6 Stress Tests

Purpose:

* verify performance
* verify stability

Characteristics:

```text id="5rrfjl"
N = 1000
```

with randomized schedules.

---

# 13. Edge Cases

## Edge Case 1 — Single Subject

A single subject may:

* satisfy requirements
* fail minimum credits

Both situations must be handled correctly.

---

## Edge Case 2 — Subject Exceeding Credit Limit

A subject may be valid individually but still skipped because:

```text id="jry3gp"
totalCredits + credits > 20
```

---

## Edge Case 3 — Full-Day Occupation

One subject may occupy many hours and block several future subjects.

---

## Edge Case 4 — Overlap on One Day Only

Conflict must still be detected even if the second study day does not overlap.

---

## Edge Case 5 — Equal Priorities

Comparator tie-breaking must remain deterministic.
