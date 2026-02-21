# Assignment Outputs

## Test Case 1 Output

### Input (testcase1.json)
```json
{
  "keys": {
    "n": 4,
    "k": 3
  },
  "1": {"base": "10", "value": "4"},
  "2": {"base": "2", "value": "111"},
  "3": {"base": "10", "value": "12"},
  "6": {"base": "4", "value": "213"}
}
```

### Decoded Points
- Point 1: x=1, y=4 (base 10)
- Point 2: x=2, y=7 (base 2: "111" = 7)
- Point 3: x=3, y=12 (base 10)
- Point 6: x=6, y=39 (base 4: "213" = 39)

### Result
**Secret (constant term c): 3**

---

## Test Case 2 Output

### Input (testcase2.json)
```json
{
  "keys": {
    "n": 10,
    "k": 7
  },
  "1": {"base": "6", "value": "13444211440455345511"},
  "2": {"base": "15", "value": "aed7015a346d635"},
  "3": {"base": "15", "value": "6aeeb69631c227c"},
  "4": {"base": "16", "value": "e1b5e05623d881f"},
  "5": {"base": "8", "value": "316034514573652620673"},
  "6": {"base": "3", "value": "2122212201122002221120200210011020220200"},
  "7": {"base": "3", "value": "20120221122211000100210021102001201112121"},
  "8": {"base": "6", "value": "20220554335330240002224253"},
  "9": {"base": "12", "value": "45153788322a1255483"},
  "10": {"base": "7", "value": "1101613130313526312514143"}
}
```

### Decoded Points
- Point 1: x=1, y=995085094601491
- Point 2: x=2, y=320923294898495900
- Point 3: x=3, y=196563650089608567
- Point 4: x=4, y=1016509518118225951
- Point 5: x=5, y=3711974121218449851
- Point 6: x=6, y=10788619898233492461
- Point 7: x=7, y=26709394976508342463
- Point 8: x=8, y=58725075613853308713
- Point 9: x=9, y=117852986202006511971
- Point 10: x=10, y=220003896831595324801

### Result
**Secret (constant term c): -6290016743746469796**

---

## Summary

| Test Case | Secret Value |
|-----------|--------------|
| Test Case 1 | 3 |
| Test Case 2 | -6290016743746469796 |

## Verification Method
The secret is calculated using Lagrange Interpolation:
- Select k points from the n available points
- Apply Lagrange interpolation formula to find f(0)
- f(0) represents the constant term of the polynomial, which is the secret
