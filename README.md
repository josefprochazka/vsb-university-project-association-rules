# VSB University Project – Association Rules

This repository contains a simple Java implementation of **frequent itemset mining** and **association rule discovery**, created as part of my university studies (VSB – Technical University of Ostrava, 2017).

⚠️ **Disclaimer:**  
This is an **old student project** (almost 10 years old).  
The code quality, structure, and style do **not** represent my current professional programming skills.  
I share it only as part of my learning history and portfolio.

---

## Project Overview
- Input: CSV datasets (`dataset21.csv`, `dataset22.csv`) with binary values (0/1).  
- Columns represent attributes (A–E).  
- Rows represent transactions (presence/absence of attributes).  

The program:
- Finds **frequent itemsets** (pairs, triplets, quadruplets).  
- Calculates their **support** (frequency) and **confidence** (probability of rule holding).  
- Outputs discovered **association rules**, e.g.:  
