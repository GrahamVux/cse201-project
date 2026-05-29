# EIU Course Scheduler

## Problem Statement

Mr. Phước is a student at EIU.
Every semester, he struggles to arrange his subjects into a reasonable timetable. To reduce the need for manual academic advising, he wants to build an automated course registration assistant.

Each semester, the university opens N subjects.

Each subject contains:

* a unique subject code
* number of credits
* two fixed study days in a week
* starting time
* class duration
* number of subjects using it as a prerequisite

The registration system processes subjects according to the following priority rules:

1. Subjects with a larger prerequisite count are prioritized.
2. If equal, subjects with more credits are prioritized.
3. If still equal, subjects with lexicographically smaller subject codes are prioritized.

A subject can only be added if:

* its schedule does not conflict with already selected subjects
* the total number of credits does not exceed 20

A valid semester must contain between 12 and 20 credits inclusive.

Your task is to simulate the registration system and output the selected subjects.

---

## Input Format

* The first line contains an integer N — the number of subjects.

* The next N lines each contain:

code credits firstDay secondDay startTime duration req

Where:

* code: subject code
* credits: number of credits
* firstDay, secondDay: study days
* startTime: starting hour
* duration: number of continuous study hours
* req: number of subjects using this subject as a prerequisite

Days are represented as:

* 0 → Monday
* 1 → Tuesday
* 2 → Wednesday
* 3 → Thursday
* 4 → Friday
* 5 → Saturday

Two subjects conflict if their study times overlap on at least one common day.

---

## Output Format

* If a valid semester can be formed, print the selected subject codes in the order they are added.

* Otherwise, print:

No satisfied group of subjects

---

## Constraints

* 1 ≤ N ≤ 1000
* 1 ≤ credits ≤ 5
* 0 ≤ firstDay, secondDay ≤ 5
* 0 ≤ startTime ≤ 23
* 1 ≤ duration ≤ 6
* startTime + duration ≤ 24
* 0 ≤ req ≤ 1000

---

## Sample Test Cases

### Sample Input 1

5
MATH103 4 0 2 8 2 12
STAT101 3 1 3 9 2 10
PHYS101 4 0 2 9 2 8
BUS101 3 4 5 13 2 5
FIN239 5 1 3 14 2 15

### Sample Output 1

FIN239 MATH103 STAT101 BUS101

---

## Explanation

The subjects are processed in this order:

1. FIN239
2. MATH103
3. STAT101
4. PHYS101
5. BUS101

PHYS101 conflicts with MATH103 on Monday and Wednesday, so it is skipped.

The selected subjects produce a valid total of 15 credits.
