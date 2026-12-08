# Text Encryption & Decryption Tool (Java)

A console-based Java application for encrypting and decrypting text messages using classical symmetric cryptography algorithms: the **Caesar Cipher** and the **Vigenère Cipher**.

---
## Perared By: Niiazov Amanbek SCA-25A

## Presentation, Video Link
[Click Here](https://drive.google.com/drive/folders/1hpiagRtSj7WAVpF2SZHz2ePT2O4h6tt5?usp=sharing)

Description
This Decryption/Encryption project is about Vigenere Cipher, and Caesar.
---
## Functionalities
- **Caesar Cipher:** Encrypts and decrypts text using a user-specified integer shift value (supports positive, negative, and wrap-around shifts).
- **Vigenère Cipher:** Encrypts and decrypts text using a repeating alphabetic keyword (`A–Z`), automatically normalizing the key.
- **Interactive Console Interface:** Menu-driven loop allowing users to choose the algorithm, mode (Encrypt / Decrypt), input message, and key.
- **Format & Case Preservation:** Preserves original uppercase/lowercase letters, spaces, digits, and punctuation marks.
- **Input Validation & Error Handling:** Gracefully handles invalid menu selections, non-integer Caesar shifts, and invalid Vigenère keywords without crashing.

---

## How the Algorithms Work

### 1. Caesar Cipher
Every letter in the plaintext is shifted by a fixed number of positions $k$ down or up the 26-letter English alphabet (`A = 0` ... `Z = 25`):
- **Shift Normalization:** $k_{norm} = ((k \bmod 26) + 26) \bmod 26$
- **Encryption:** $C_i = (P_i + k_{norm}) \bmod 26$
- **Decryption:** $P_i = (C_i - k_{norm} + 26) \bmod 26$

### 2. Vigenère Cipher
A polyalphabetic substitution cipher where each letter is shifted by a variable amount determined by the corresponding character of a repeating keyword:
- **Key Normalization:** Strips non-alphabetic characters and converts to uppercase (e.g., `"k e y 123!"` $\rightarrow$ `"KEY"`).
- **Encryption:** $C_i = (P_i + K_i) \bmod 26$
- **Decryption:** $P_i = (C_i - K_i + 26) \bmod 26$

*(Non-alphabetic characters are appended directly to the output without advancing the Vigenère keyword index.)*

---

## Project Structure
```text
├── src/
│   └── Main.java      # Source code with Caesar, Vigenere, and interactive CLI menu
├── tests/             # 10 paired input/output test cases (normal & edge cases)
│   ├── input1.txt
│   ├── output1.txt
│   └── ...
└── README.md          # Project documentation
```

---
## Screenshots
![img.png](img.png)
![img_1.png](img_1.png)
![img_2.png](img_2.png)
---
## Getting Started

### Prerequisites
- Java Development Kit (**JDK 8** or higher — or **JDK 11+** to run source files directly via `java src/Main.java`)

### Compilation & Execution || Tests
1. Compile the program:
   ```bash
   javac src/Main.java
   ```
2. Run interactively:
   ```bash
   java -cp src Main
   ```
3. Run an automated test file:
   ```bash
   java -cp src Main < tests/input1.txt > tests/output1.txt
   ```

### Sample Interaction
```text
=== Cryptography Tool ===
1. Caesar Cipher
2. Vigenere Cipher
0. Exit
Choose an algorithm: 2
Choose mode (1 - Encrypt, 2 - Decrypt): 1
Enter your message: Hello, World!
Enter keyword: SECRET
Encrypted: Zincs, Pgvnu!

=== Cryptography Tool ===
1. Caesar Cipher
2. Vigenere Cipher
0. Exit
Choose an algorithm: 0
Goodbye!
```