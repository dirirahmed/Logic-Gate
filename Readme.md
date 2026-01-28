# Logic-Gate
A Java-based CLI utility for automating the generation of Truth Tables, specifically tailored for **uOttawa CSI 2101 (Discrete Structures)** coursework.

## Features
- **3-Variable Support:** Generates all 8 permutations ($2^3$) for propositions $p, q,$ and $r$.
- **Bitwise Permutation:** Uses bitwise AND masking to derive truth values from integer counters, optimizing memory usage.
- **Logical Mapping:** Implements complex propositions including Conjunction, Disjunction, and Material Implication.

## How to Run
1. Compile the source: `javac LogicGate.java`
2. Run the application: `java LogicGate`
3. Select an operation to see the generated table.