# Problem Analysis and Design

## Real-World Context

University students often face difficulties arranging semester schedules manually. This problem simulates a simplified automatic course registration system where subjects are selected based on importance and schedule availability.

The system reflects real-world constraints such as:

* limited weekly study time
* course importance
* maximum semester workload
* schedule conflicts

---

## Problem Modeling

Each subject contains:

* subject code
* credits
* two study days
* start time
* duration
* prerequisite importance

The registration system behaves greedily:

1. Subjects are sorted by:

   * prerequisite count descending
   * credits descending
   * lexicographical order ascending

2. A subject is selected only if:

   * it does not overlap with existing schedules
   * total credits remain ≤ 20

3. The final semester is valid only if total credits are between 12 and 20 inclusive.

---

## Expected Solution

### Data Structures

* PriorityQueue for subject prioritization
* Boolean arrays for timetable simulation

### Greedy Scheduling

The algorithm repeatedly:

1. Extracts the highest-priority subject
2. Checks for schedule conflicts
3. Adds the subject if valid

### Time Complexity

Priority queue operations:

O(N log N)

Schedule checking:

O(duration)

Overall complexity:

O(N log N)

### Space Complexity

O(N)

---

## Test Case Design

The official test cases cover:

* normal scheduling
* overlapping subjects
* exact 12-credit semesters
* exact 20-credit semesters
* impossible schedules
* tie-breaking conditions
* large stress tests

---

## Edge Cases

### 1. No valid semester

All subjects conflict or credits never reach 12.

### 2. Exact 20 credits

The system must allow exactly 20 credits.

### 3. Same priority values

Subjects with equal req and credits must be sorted lexicographically.

### 4. Conflict on only one study day

Two subjects may overlap on one day but not the other.

### 5. Subject exceeding limit

A subject causing total credits > 20 must be skipped.
