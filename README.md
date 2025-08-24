## Java Coding Problems

### Swap Two Numbers Without Temporary Variable

**Purpose:**  
Demonstrates swapping two integer values without using a temporary variable.

**Input:**  
- Two integers entered by the user.

**Output:**  
- Prints the values before and after swapping.

**Logic:**  
The swap is performed using arithmetic operations:
1. Add both numbers and assign the result to the first variable.
2. Subtract the second variable from the new first variable to get the original first value in the second variable.
3. Subtract the new second variable from the new first variable to get the original second value in the first variable.

**Code Example:**
```java
import java.util.*;
class simple {
    public static void swap(int n, int m) {
        n = n + m;
        m = n - m;
        n = n - m;
        System.out.println("After the swap: " + n);
        System.out.println("After the swap: " + m);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        System.out.println("Before the swap: " + n);
        System.out.println("Before the swap: " + m);
        swap(n, m);
        sc.close();
    }
}
```

create a new repository (repo) for java
keep all the code inside this folder

git clone ""
git checkout -b "branch_name"
git add .
git commit -m "swap 2 nos"
git push
git pull