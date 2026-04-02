# week3andweek4assignment
Overview

This project applies sorting and searching algorithms to real-world banking scenarios like transaction audits, risk analysis, trade processing, and account lookup.

✅ Problems & Solutions
🔹
🔹 Algorithms Used
Bubble Sort
Insertion Sort
🔹 Features
In-place sorting (O(1) space)
problem1.Transaction Fee Sorting
Bubble Sort → fee ascending (small data ≤100)
Insertion Sort → fee + timestamp (stable)
Detect outliers (> $50)
problem2. Client Risk Ranking
Bubble Sort → riskScore ascending
Insertion Sort → riskScore DESC + balance
Identify Top 10 high-risk clients
Works well for small datasets (~500 clients)
Problem 3: Trade Volume Analysis
🔹 Objective
Sort trades by volume ascending (Merge Sort)
Sort trades by volume descending (Quick Sort)
Compute total trade volume
🔹 Algorithms Used
Merge Sort (Stable, O(n log n))
Quick Sort (Fast, in-place)
🔹 Features
Handles large datasets (1M+ records)
Efficient divide-and-conquer approach
Problem 4: Portfolio Return Sorting
🔹 Objective
Sort assets by returnRate ascending (Merge Sort)
Sort by returnRate DESC + volatility ASC (Quick Sort)
🔹 Algorithms Used
Merge Sort
Quick Sort (with custom comparison)
🔹 Features
Preserves order for equal returns (stable)
Supports multi-criteria sorting
Problem 5: Account ID Lookup
🔹 Objective
Perform Linear Search (unsorted data)
Perform Binary Search (sorted data)
Count number of comparisons
🔹 Algorithms Used
Linear Search (O(n))
Binary Search (O(log n))
🔹 Features
Handles duplicate account IDs
Useful for audit and compliance checks
Problem 6: Risk Threshold Lookup
🔹 Objective
Find floor (≤ target) and ceiling (≥ target) values
Compare Linear vs Binary Search performance
🔹 Algorithms Used
Binary Search (variants: floor & ceiling)
🔹 Features
Efficient threshold lookup
Used in risk band classification
Complexity Summary
Algorithm	Time Complexity	Space	Stable
Bubble Sort	O(n²)	O(1)	Yes
Insertion Sort	O(n²)	O(1)	Yes
Merge Sort	O(n log n)	O(n)	Yes
Quick Sort	O(n log n)*	O(1)	No
Linear Search	O(n)	O(1)	—
Binary Search	O(log n)	O(1)	—

*Worst case for Quick Sort: O(n²)

Use Cases
Banking transaction audits
Risk scoring & KYC prioritization
Fraud detection systems
Market trade analytics
Portfolio optimization
Compliance reporting
🛠 Technologies Used
Java
Core Data Structures (Arrays, ArrayList)
Sorting & Searching Algorithms
Conclusion

This project demonstrates how fundamental algorithms can be applied to real-world financial systems for efficient data processing, analysis, and decision-making.