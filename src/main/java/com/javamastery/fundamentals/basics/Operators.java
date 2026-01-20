package com.javamastery.fundamentals.basics;

/**
 * OPERATORS DI JAVA
 * Operator adalah simbol untuk melakukan operasi pada operand.
 */
public class Operators {

    public static void main(String[] args) {
        System.out.println("=== JAVA OPERATORS ===\n");

        arithmeticOperators();
        comparisonOperators();
        logicalOperators();
        bitwiseOperators();
        ternaryOperator();
    }

    // ARITHMETIC OPERATORS
    public static void arithmeticOperators() {
        System.out.println("🔢 ARITHMETIC OPERATORS");
        System.out.println("-".repeat(40));

        int a = 17, b = 5;
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("a + b = " + (a + b)); // 22
        System.out.println("a - b = " + (a - b)); // 12
        System.out.println("a * b = " + (a * b)); // 85
        System.out.println("a / b = " + (a / b)); // 3 (integer division)
        System.out.println("a % b = " + (a % b)); // 2 (modulus)

        // Increment/Decrement
        int x = 10;
        System.out.println("\nx awal = " + x);
        System.out.println("x++ = " + x++); // post-increment: 10, lalu x=11
        System.out.println("++x = " + ++x); // pre-increment: x=12, tampil 12
        System.out.println("x-- = " + x--); // post-decrement
        System.out.println("--x = " + --x); // pre-decrement

        // Compound Assignment
        System.out.println("\nCompound Assignment:");
        int y = 10;
        y += 5;
        System.out.println("y += 5 -> " + y); // 15
        y -= 3;
        System.out.println("y -= 3 -> " + y); // 12
        y *= 2;
        System.out.println("y *= 2 -> " + y); // 24
        y /= 4;
        System.out.println("y /= 4 -> " + y); // 6
        y %= 4;
        System.out.println("y %= 4 -> " + y); // 2
    }

    // COMPARISON OPERATORS
    public static void comparisonOperators() {
        System.out.println("\n⚖️ COMPARISON OPERATORS");
        System.out.println("-".repeat(40));

        int a = 10, b = 20;
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("a == b : " + (a == b)); // false
        System.out.println("a != b : " + (a != b)); // true
        System.out.println("a > b  : " + (a > b)); // false
        System.out.println("a < b  : " + (a < b)); // true
        System.out.println("a >= b : " + (a >= b)); // false
        System.out.println("a <= b : " + (a <= b)); // true

        // String comparison
        System.out.println("\nString Comparison:");
        String s1 = "hello";
        String s2 = new String("hello");
        System.out.println("s1 == s2      : " + (s1 == s2)); // false (different objects)
        System.out.println("s1.equals(s2) : " + s1.equals(s2)); // true (same content)
    }

    // LOGICAL OPERATORS
    public static void logicalOperators() {
        System.out.println("\n🔀 LOGICAL OPERATORS");
        System.out.println("-".repeat(40));

        boolean p = true, q = false;
        System.out.println("p = " + p + ", q = " + q);
        System.out.println("p && q : " + (p && q)); // AND: false
        System.out.println("p || q : " + (p || q)); // OR: true
        System.out.println("!p     : " + (!p)); // NOT: false
        System.out.println("!q     : " + (!q)); // NOT: true

        // Short-circuit evaluation
        System.out.println("\nShort-Circuit:");
        int x = 5;
        boolean result = (x > 10) && (++x > 0); // x++ tidak dieksekusi
        System.out.println("(x > 10) && (++x > 0) = " + result);
        System.out.println("x tetap = " + x + " (short-circuit)");
    }

    // BITWISE OPERATORS
    public static void bitwiseOperators() {
        System.out.println("\n💾 BITWISE OPERATORS");
        System.out.println("-".repeat(40));

        int a = 12; // 1100
        int b = 10; // 1010

        System.out.println("a = " + a + " (binary: 1100)");
        System.out.println("b = " + b + " (binary: 1010)");
        System.out.println("a & b  = " + (a & b)); // 1000 = 8
        System.out.println("a | b  = " + (a | b)); // 1110 = 14
        System.out.println("a ^ b  = " + (a ^ b)); // 0110 = 6
        System.out.println("~a     = " + (~a)); // complement
        System.out.println("a << 2 = " + (a << 2)); // 110000 = 48
        System.out.println("a >> 2 = " + (a >> 2)); // 0011 = 3

        // Praktis: cek genap/ganjil
        int num = 7;
        System.out.println("\n" + num + " genap? " + ((num & 1) == 0));
    }

    // TERNARY OPERATOR
    public static void ternaryOperator() {
        System.out.println("\n❓ TERNARY OPERATOR");
        System.out.println("-".repeat(40));

        // Sintaks: kondisi ? nilaiTrue : nilaiFalse
        int umur = 20;
        String status = umur >= 18 ? "Dewasa" : "Anak-anak";
        System.out.println("umur = " + umur);
        System.out.println("status = " + status);

        // Nested ternary
        int nilai = 75;
        String grade = nilai >= 90 ? "A" : nilai >= 80 ? "B" : nilai >= 70 ? "C" : nilai >= 60 ? "D" : "F";
        System.out.println("nilai = " + nilai + ", grade = " + grade);
    }
}
