package com.javamastery.fundamentals.basics;

/**
 * CONTROL FLOW DI JAVA
 * Mengontrol alur eksekusi program berdasarkan kondisi atau perulangan.
 */
public class ControlFlow {

    public static void main(String[] args) {
        System.out.println("=== JAVA CONTROL FLOW ===\n");

        conditionalStatements();
        switchStatement();
        loopStatements();
        jumpStatements();
    }

    // IF-ELSE STATEMENTS
    public static void conditionalStatements() {
        System.out.println("🔀 CONDITIONAL STATEMENTS");
        System.out.println("-".repeat(40));

        int nilai = 85;

        // Simple if
        if (nilai >= 60) {
            System.out.println("Nilai " + nilai + ": LULUS");
        }

        // If-else
        if (nilai >= 90) {
            System.out.println("Grade: A (Sangat Baik)");
        } else {
            System.out.println("Grade: Belum A");
        }

        // If-else-if ladder
        String grade;
        if (nilai >= 90) {
            grade = "A";
        } else if (nilai >= 80) {
            grade = "B";
        } else if (nilai >= 70) {
            grade = "C";
        } else if (nilai >= 60) {
            grade = "D";
        } else {
            grade = "F";
        }
        System.out.println("Final Grade: " + grade);

        // Nested if
        boolean hadir = true;
        if (hadir) {
            if (nilai >= 60) {
                System.out.println("Status: Lulus dan Hadir");
            }
        }
    }

    // SWITCH STATEMENT
    public static void switchStatement() {
        System.out.println("\n🔄 SWITCH STATEMENT");
        System.out.println("-".repeat(40));

        // Traditional switch
        int hari = 3;
        String namaHari;

        switch (hari) {
            case 1:
                namaHari = "Senin";
                break;
            case 2:
                namaHari = "Selasa";
                break;
            case 3:
                namaHari = "Rabu";
                break;
            case 4:
                namaHari = "Kamis";
                break;
            case 5:
                namaHari = "Jumat";
                break;
            case 6:
            case 7:
                namaHari = "Weekend";
                break;
            default:
                namaHari = "Invalid";
        }
        System.out.println("Hari ke-" + hari + " = " + namaHari);

        // Switch expression (Java 14+)
        String tipeHari = switch (hari) {
            case 1, 2, 3, 4, 5 -> "Hari Kerja";
            case 6, 7 -> "Weekend";
            default -> "Invalid";
        };
        System.out.println("Tipe: " + tipeHari);

        // Switch dengan String
        String bulan = "Maret";
        int jumlahHari = switch (bulan) {
            case "Januari", "Maret", "Mei", "Juli",
                    "Agustus", "Oktober", "Desember" ->
                31;
            case "April", "Juni", "September", "November" -> 30;
            case "Februari" -> 28;
            default -> -1;
        };
        System.out.println(bulan + " memiliki " + jumlahHari + " hari");
    }

    // LOOP STATEMENTS
    public static void loopStatements() {
        System.out.println("\n🔁 LOOP STATEMENTS");
        System.out.println("-".repeat(40));

        // FOR LOOP
        System.out.println("For Loop:");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // ENHANCED FOR (for-each)
        System.out.println("\nEnhanced For (for-each):");
        String[] buah = { "Apel", "Jeruk", "Mangga" };
        for (String b : buah) {
            System.out.print(b + " ");
        }
        System.out.println();

        // WHILE LOOP
        System.out.println("\nWhile Loop:");
        int counter = 1;
        while (counter <= 5) {
            System.out.print(counter + " ");
            counter++;
        }
        System.out.println();

        // DO-WHILE LOOP
        System.out.println("\nDo-While Loop (selalu eksekusi minimal 1x):");
        int num = 1;
        do {
            System.out.print(num + " ");
            num++;
        } while (num <= 5);
        System.out.println();

        // NESTED LOOP
        System.out.println("\nNested Loop (pola bintang):");
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // JUMP STATEMENTS
    public static void jumpStatements() {
        System.out.println("\n⏭️ JUMP STATEMENTS");
        System.out.println("-".repeat(40));

        // BREAK
        System.out.println("Break (keluar dari loop):");
        for (int i = 1; i <= 10; i++) {
            if (i == 6)
                break;
            System.out.print(i + " ");
        }
        System.out.println("<- berhenti di 5");

        // CONTINUE
        System.out.println("\nContinue (skip iterasi):");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0)
                continue; // skip genap
            System.out.print(i + " ");
        }
        System.out.println("<- hanya ganjil");

        // LABELED BREAK
        System.out.println("\nLabeled Break:");
        outer: for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) {
                    System.out.println("Break at i=" + i + ", j=" + j);
                    break outer;
                }
                System.out.println("i=" + i + ", j=" + j);
            }
        }
    }
}
