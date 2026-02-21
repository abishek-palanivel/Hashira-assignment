# Shamir's Secret Sharing - Assignment Solution

## Overview
This project implements **Shamir's Secret Sharing** algorithm to reconstruct a secret from polynomial roots encoded in various number bases.

## Problem Statement
Given a set of points (x, y) where:
- x-coordinates are provided as JSON keys
- y-values are encoded in different bases (binary, octal, decimal, hexadecimal, etc.)
- A polynomial f(x) = a_n*x^n + ... + a_1*x + c passes through these points
- The secret is the constant term c = f(0)

## Algorithm
1. **Decode y-values**: Convert each value from its specified base to decimal
2. **Select k points**: Use exactly k points (minimum required) for interpolation
3. **Lagrange Interpolation**: Calculate f(0) using the Lagrange interpolation formula:
   ```
   f(x) = Σ y_i * L_i(x)
   where L_i(x) = Π (x - x_j) / (x_i - x_j) for all j ≠ i
   ```
4. **Extract secret**: The result f(0) is the secret constant term

## Technology Stack
- **Language**: Java 11
- **Build Tool**: Maven
- **JSON Library**: Gson 2.10.1

## Project Structure
```
.
├── pom.xml
├── testcase1.json
├── testcase2.json
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── shamir/
│                   └── ShamirSecretSharing.java
└── README.md
```

## How to Run

### Prerequisites
- Java 11 or higher
- Maven 3.6+

### Compilation and Execution
```bash
# Compile the project
mvn clean compile

# Run the program
mvn exec:java
```

## Test Case Outputs

### Test Case 1
```
=== Test Case 1 ===
Reading file: testcase1.json
JSON parsed successfully
n (total roots): 4
k (minimum required): 3
Point: x=1, y=4 (decoded from base 10)
Point: x=2, y=7 (decoded from base 2)
Point: x=3, y=12 (decoded from base 10)
Point: x=6, y=39 (decoded from base 4)
Secret (constant term c): 3
```

**Output for Test Case 1: 3**

### Test Case 2
```
=== Test Case 2 ===
Reading file: testcase2.json
JSON parsed successfully
n (total roots): 10
k (minimum required): 7
Point: x=1, y=995085094601491 (decoded from base 6)
Point: x=2, y=320923294898495900 (decoded from base 15)
Point: x=3, y=196563650089608567 (decoded from base 15)
Point: x=4, y=1016509518118225951 (decoded from base 16)
Point: x=5, y=3711974121218449851 (decoded from base 8)
Point: x=6, y=10788619898233492461 (decoded from base 3)
Point: x=7, y=26709394976508342463 (decoded from base 3)
Point: x=8, y=58725075613853308713 (decoded from base 6)
Point: x=9, y=117852986202006511971 (decoded from base 12)
Point: x=10, y=220003896831595324801 (decoded from base 7)
Secret (constant term c): -6290016743746469796
```

**Output for Test Case 2: -6290016743746469796**

*Note: The negative value suggests the polynomial may have been constructed with specific coefficients. In practical Shamir's Secret Sharing implementations, modular arithmetic is often used to ensure positive results.*

## Key Implementation Details

1. **BigInteger Usage**: All calculations use `BigInteger` to handle large numbers without overflow
2. **Base Conversion**: The `BigInteger(String value, int radix)` constructor handles conversion from any base (2-36)
3. **Exact Division**: Lagrange interpolation uses exact integer division since the polynomial has integer coefficients
4. **Point Selection**: Uses the first k points from the available n points

## Feedback About the Process

### What Went Well
- Clear problem statement with well-defined inputs and expected behavior
- JSON format made parsing straightforward
- Test cases provided good coverage (simple and complex scenarios)
- Shamir's Secret Sharing is an elegant cryptographic concept to implement

### Challenges Faced
- Ensuring exact arithmetic with large numbers (solved using BigInteger)
- Handling various number bases correctly (bases 2-16 with alphanumeric digits)
- Integer division in Lagrange interpolation requires careful handling

### Suggestions for Improvement
- Provide expected outputs for validation
- Clarify whether modular arithmetic should be used
- Specify if negative results are acceptable or if absolute values should be taken
- Include edge cases (e.g., k = n, minimum k = 2)

## GitHub Repository
[https://github.com/abishek-palanivel/Hashira-assignment](https://github.com/abishek-palanivel/Hashira-assignment)

## Author
Abishek Palanivel

## License
This project is created for educational purposes as part of a placement assignment.
