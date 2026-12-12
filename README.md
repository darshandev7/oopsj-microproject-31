# oopsj-microproject-31
 micro project on Recursive string utility 


# Recursive String Utilities

## OOP with Java – Micro-Project

**Course Code:** 1BCS302  
**Project Title:** Recursive String Utilities  
**Statement Number:** 31  
**Difficulty Level:** Moderate

---

## 1. Team Details

| Name | USN | GitHub Username |

| Darshan Devamane | 2BL25CS034 |darshandev7|


---

## 2. Problem Statement

The objective of this project is to develop a Java application that performs different string operations using recursion instead of loops.

The program performs the following operations:

1. Reverses a given string using recursion.
2. Checks whether the given string is a palindrome using recursion.
3. Counts the number of vowels in a string using recursion.

Each recursive method reduces the problem into a smaller part until it reaches a base case.

The program accepts a string from the user and displays the original string, reversed string, palindrome result, and vowel count.

---

## 3. Objectives

- To understand the concept of recursion in Java.
- To implement recursive methods for string operations.
- To understand base cases and recursive cases.
- To perform string handling using Java methods.
- To develop a simple and user-friendly console application.

---

## 4. Concepts Used

| Concept | Description | Implemented In |
|---|---|---|
| Recursion | A method calls itself to solve a smaller problem. | RecursiveStringUtils.java |
| Base Case | Stops recursive calls when the terminating condition is reached. | All recursive methods |
| String Handling | Uses length(), charAt(), and substring(). | RecursiveStringUtils.java |
| Palindrome Checking | Compares characters recursively from both ends. | checkPalindrome() |
| Vowel Counting | Counts vowels by recursively examining each character. | countVowelsRecursive() |
| Methods | Separates operations into reusable methods. | Both Java files |
| Class and Objects | Organizes the application into separate classes. | Main.java and RecursiveStringUtils.java |

---

## 5. Project Structure

```text
oopsj-microproject-31/
│
├── README.md
│
├── src/
│   ├── Main.java
│   └── RecursiveStringUtils.java
│
├── output/
│   ├── Sample_Output.txt
│   ├── Test1_Palindrome.png
│   ├── Test2_NotPalindrome.png
│   └── Test3_EmptyString.png
│
├── report/
│   └── Recursive_String_Utilities_Report.pdf
│
├── out/
│
└── .gitignore
```

---

## 6. Description of Java Files

### Main.java

This is the driver class of the project.

Responsibilities:
- Accepts a string from the user.
- Calls the recursive methods.
- Displays the reversed string.
- Displays whether the string is a palindrome.
- Displays the total number of vowels.

### RecursiveStringUtils.java

This class implements the recursive string operations.

Methods:
- reverse() – Reverses the string recursively.
- isPalindrome() – Checks whether a string is a palindrome.
- checkPalindrome() – Recursively compares characters.
- countVowels() – Initiates recursive vowel counting.
- countVowelsRecursive() – Counts vowels recursively.
- isVowel() – Checks whether a character is a vowel.

---

## 7. How to Compile and Run

### Requirements

- Java Development Kit (JDK)
- Visual Studio Code or any Java-supported IDE
- Windows PowerShell or Command Prompt

### Step 1: Open the project folder

Open the terminal inside the main project directory.

### Step 2: Compile the Java files

```powershell
javac -d out .\src\Main.java .\src\RecursiveStringUtils.java
```

### Step 3: Execute the program

```powershell
java -cp .\out Main
```

### Step 4: Enter a string

Enter any string when the program asks for input.

---

## 8. Sample Input and Expected Output

### Test Case 1: Palindrome String

**Input:**

```text
Madam
```

**Expected Output:**

```text
====================================
       RECURSIVE STRING UTILITIES
====================================
Enter a string: Madam

----------- RESULTS ----------------
Original String : Madam
Reversed String : madaM
Palindrome      : Yes
Vowel Count     : 2
====================================
```

### Test Case 2: Non-Palindrome String

**Input:**

```text
Hello
```

**Expected Output:**

```text
Original String : Hello
Reversed String : olleH
Palindrome      : No
Vowel Count     : 2
```

### Test Case 3: Empty String

**Input:**

```text
(Press Enter without typing anything)
```

**Expected Output:**

```text
Original String :
Reversed String :
Palindrome      : Yes
Vowel Count     : 0
```

---

## 9. Features of the Project

- Performs three string operations using recursion.
- Uses separate methods for better code organization.
- Handles empty string input.
- Ignores spaces and special characters when checking palindromes.
- Performs palindrome checking without considering uppercase and lowercase differences.
- Displays clear and understandable results.

---

## 10. Conclusion

The Recursive String Utilities project demonstrates the use of recursion in Java for solving string-related problems.

Through this project, we learned how to implement recursive methods, define base cases, handle strings, reverse strings, check palindromes, and count vowels without using loops in the recursive operations.

This project improved our understanding of recursion and Java programming concepts. In the future, additional string operations such as counting consonants, removing duplicate characters, and checking anagrams can be included.

---

**Project:** Recursive String Utilities  
**Course:** OOP with Java (1BCS302)  
**Statement Number:** 31