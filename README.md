# Vigenere Cipher (Java)

A clean, console-based Java implementation of the classic **Vigenere Cipher** for encrypting and decrypting English text while preserving letter case, spaces, and punctuation.
## Overview

The Vigenere cipher is a polyalphabetic substitution cipher that encrypts text using a repeating keyword. Unlike the Caesar cipher (which shifts every letter by the same amount), the Vigenere cipher shifts each letter by a different amount based on the corresponding letter of the keyword.

## Key Features

* **Case Preservation:** Maintains original uppercase (`A–Z`) and lowercase (`a–z`) formatting.
* **Non-Alphabetic Handling:** Spaces, numbers, and punctuation marks remain unchanged without advancing the keyword index.
* **Key Normalization:** Automatically strips non-alphabetic characters and converts the keyword to uppercase (`normalizeKey`).
* **Input Validation:** Throws an `IllegalArgumentException` if the provided keyword contains no valid English letters (`A–Z`).

## How It Works

1. **Alphabet Indexing (0-based):**
   Each English letter is mapped to a zero-based index (`A = 0`, `B = 1`, ..., `Z = 25`).

2. **Key Normalization & Cycling:**
   The keyword is cleaned (`"k e y 123!"` $\rightarrow$ `"KEY"`) and repeated cyclically over the letters of the input text using modulo arithmetic (`keyIndex % normalizedKey.length()`).

3. **Encryption Formula:**
   $$C_{i} = (P_{i} + K_{i}) \pmod{26}$$
   *(Shifts the plaintext letter forward by the keyword letter's index.)*

4. **Decryption Formula:**
   $$P_{i} = (C_{i} - K_{i} + 26) \pmod{26}$$
   *(Shifts the ciphertext letter backward, adding 26 before modulo to prevent negative results.)*

## Example Trace

* **Plaintext:** `HELLO`
* **Keyword:** `KEY` (`K = 10`, `E = 4`, `Y = 24`)

| Plaintext | Index | Key Char | Shift | Calculation | Ciphertext |
| :---: | :---: | :---: | :---: | :---: | :---: |
| **H** | 7 | K | +10 | `(7 + 10) % 26 = 17` | **R** |
| **E** | 4 | E | +4 | `(4 + 4) % 26 = 8` | **I** |
| **L** | 11 | Y | +24 | `(11 + 24) % 26 = 9` | **J** |
| **L** | 11 | K | +10 | `(11 + 10) % 26 = 21` | **V** |
| **O** | 14 | E | +4 | `(14 + 4) % 26 = 18` | **S** |

* **Encrypted Output:** `RIJVS`
* **Decrypted Output:** `HELLO`

## Project Structure

```text
.
├── Main.java          # Core cipher logic and console interface
└── tests/
    └── input1.txt     # Sample input file for automated testing
```

## Compilation & Execution

1. **Compile the program:**
   ```bash
   javac Main.java
   ```

2. **Run interactively:**
   ```bash
   java Main
   ```

3. **Or run using a test file:**
   ```bash
   java Main < tests/input1.txt
   ```

## Sample Run

```text
Enter your word
Hello, World!
Enter your key word
SECRET
Encrypted:   Zincs, Pgvnu!
Decrypted:   Hello, World!
```

## Edge Cases Covered

* Keywords longer than the plaintext (`HI` + `VERYLONGKEY`)
* Zero-shift keys (`A`) and maximum-shift wrap-around keys (`Z`)
* Strings containing only numbers and symbols (`12345 !@#$%`)
* Empty input strings
* Unnormalized keywords with spaces, digits, and lowercase letters (`"k e y 123!"`)
* Invalid keywords without Latin characters (throws `IllegalArgumentException`)