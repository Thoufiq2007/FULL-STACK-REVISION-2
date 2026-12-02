# JavaBasics3 - Basic Java Programming Practice Set 3

This folder contains 60 independent Java programs. Each program is in a separate
`.java` file, and the public class name matches the file name.

## How to compile and run

Open Command Prompt in this folder.

Compile one program:
```bash
javac WorkingHoursCalculator.java
```

Run it:
```bash
java WorkingHoursCalculator
```

You can compile all programs together with:
```bash
javac *.java
```
Then run any one class using `java ClassName`.

## Notes
- Programs use `Scanner` for input where input is required.
- Currency amounts are shown in Indian rupees.
- Pattern programs use 5 or 6 rows based on the displayed sample.
- In the student result menu, grade boundaries are assumed because the question
  does not specify them: A >= 90, B >= 75, C >= 60, D >= 40, otherwise Fail.
- The mobile recharge question does not specify plan prices, so sample plans
  ₹199, ₹299 and ₹399 are used; enter the applicable tax percentage.
- For the number-series question, the pattern is n(n+1): 2, 6, 12, 20, ...
- For the alternate-position sum, positions 1, 3, 5, ... are added.
- For the pattern questions, the text formatting in the supplied assignment is
  ambiguous, so standard readable interpretations are used.
- Prime factors are added with repetition in SumOfPrimeFactors.
- Circular prime checking rotates digits to the right.
- The array positive/negative rearrangement starts with the sign that has more
  elements and preserves the original relative order within each sign group.
