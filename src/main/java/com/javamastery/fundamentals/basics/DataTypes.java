package com.javamastery.fundamentals.basics;

/**
 * =============================================================================
 * DATA TYPES DI JAVA
 * =============================================================================
 * 
 * Java adalah bahasa yang strongly-typed, artinya setiap variabel harus
 * dideklarasikan dengan tipe data yang spesifik.
 * 
 * Terdapat 2 kategori tipe data utama:
 * 1. Primitive Types - tipe data dasar yang disimpan langsung di memory
 * 2. Reference Types - menyimpan referensi (alamat) ke objek di memory
 * 
 * @author Java Mastery Project
 */
public class DataTypes {

    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("        JAVA DATA TYPES - PEMBELAJARAN LENGKAP");
        System.out.println("=".repeat(60));
        
        demonstratePrimitiveTypes();
        demonstrateWrapperClasses();
        demonstrateTypeCasting();
        demonstrateStringOperations();
    }

    // =========================================================================
    // PRIMITIVE TYPES
    // =========================================================================
    
    /**
     * Mendemonstrasikan 8 tipe data primitif di Java.
     * 
     * Tipe Numerik Integer:
     * - byte   : 8-bit  (-128 sampai 127)
     * - short  : 16-bit (-32,768 sampai 32,767)
     * - int    : 32-bit (-2^31 sampai 2^31-1)
     * - long   : 64-bit (-2^63 sampai 2^63-1)
     * 
     * Tipe Numerik Floating-Point:
     * - float  : 32-bit (precision ~6-7 digit)
     * - double : 64-bit (precision ~15-16 digit)
     * 
     * Tipe Lainnya:
     * - char    : 16-bit Unicode character
     * - boolean : true atau false
     */
    public static void demonstratePrimitiveTypes() {
        System.out.println("\n📦 PRIMITIVE TYPES");
        System.out.println("-".repeat(60));
        
        // === TIPE INTEGER ===
        byte umurBayi = 2;                    // Untuk nilai kecil, hemat memory
        short tahunKelahiran = 2023;          // Untuk nilai medium
        int populasiKota = 10_000_000;        // Underscore untuk readability
        long populasiDunia = 8_000_000_000L;  // Suffix L untuk long
        
        System.out.println("Tipe Integer:");
        System.out.println("  byte  umurBayi      = " + umurBayi + " (range: -128 to 127)");
        System.out.println("  short tahunKelahiran = " + tahunKelahiran);
        System.out.println("  int   populasiKota  = " + populasiKota);
        System.out.println("  long  populasiDunia = " + populasiDunia);
        
        // === TIPE FLOATING-POINT ===
        float nilaiUjian = 85.5f;             // Suffix f untuk float
        double pi = 3.141592653589793;        // Default untuk desimal
        
        System.out.println("\nTipe Floating-Point:");
        System.out.println("  float  nilaiUjian = " + nilaiUjian + " (precision: ~7 digit)");
        System.out.println("  double pi         = " + pi + " (precision: ~15 digit)");
        
        // === CHAR DAN BOOLEAN ===
        char grade = 'A';
        char emoji = '\u2764';                // Unicode heart symbol
        boolean lulus = true;
        
        System.out.println("\nChar dan Boolean:");
        System.out.println("  char    grade  = '" + grade + "'");
        System.out.println("  char    emoji  = '" + emoji + "' (Unicode: \\u2764)");
        System.out.println("  boolean lulus  = " + lulus);
        
        // === RANGE SETIAP TIPE ===
        System.out.println("\n📊 Range Tipe Primitif:");
        System.out.println("  byte   : " + Byte.MIN_VALUE + " to " + Byte.MAX_VALUE);
        System.out.println("  short  : " + Short.MIN_VALUE + " to " + Short.MAX_VALUE);
        System.out.println("  int    : " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);
        System.out.println("  long   : " + Long.MIN_VALUE + " to " + Long.MAX_VALUE);
        System.out.println("  float  : " + Float.MIN_VALUE + " to " + Float.MAX_VALUE);
        System.out.println("  double : " + Double.MIN_VALUE + " to " + Double.MAX_VALUE);
    }

    // =========================================================================
    // WRAPPER CLASSES
    // =========================================================================
    
    /**
     * Wrapper Classes adalah versi objek dari tipe primitif.
     * 
     * Kegunaan:
     * 1. Bisa digunakan di Collections (ArrayList, HashMap, dll)
     * 2. Bisa bernilai null (primitif tidak bisa)
     * 3. Menyediakan utility methods
     * 
     * Autoboxing  : primitif -> wrapper (otomatis)
     * Unboxing    : wrapper -> primitif (otomatis)
     */
    public static void demonstrateWrapperClasses() {
        System.out.println("\n\n📦 WRAPPER CLASSES");
        System.out.println("-".repeat(60));
        
        // === AUTOBOXING ===
        // Konversi otomatis dari primitif ke wrapper
        Integer jumlahItem = 100;         // int -> Integer (autoboxing)
        Double harga = 99.99;             // double -> Double (autoboxing)
        Boolean tersedia = true;          // boolean -> Boolean (autoboxing)
        
        System.out.println("Autoboxing (primitif -> wrapper):");
        System.out.println("  Integer jumlahItem = " + jumlahItem);
        System.out.println("  Double  harga      = " + harga);
        System.out.println("  Boolean tersedia   = " + tersedia);
        
        // === UNBOXING ===
        // Konversi otomatis dari wrapper ke primitif
        int qty = jumlahItem;             // Integer -> int (unboxing)
        double price = harga;             // Double -> double (unboxing)
        
        System.out.println("\nUnboxing (wrapper -> primitif):");
        System.out.println("  int qty    = " + qty);
        System.out.println("  double price = " + price);
        
        // === NULL VALUE ===
        // Wrapper bisa null, primitif tidak
        Integer nilaiOptional = null;     // Valid!
        // int nilaiPrimitif = null;      // ERROR! Primitif tidak bisa null
        
        System.out.println("\nNull Value:");
        System.out.println("  Integer nilaiOptional = " + nilaiOptional + " (bisa null)");
        
        // === UTILITY METHODS ===
        System.out.println("\nUtility Methods:");
        
        // Parsing string ke number
        int angka = Integer.parseInt("42");
        double desimal = Double.parseDouble("3.14");
        System.out.println("  Integer.parseInt(\"42\") = " + angka);
        System.out.println("  Double.parseDouble(\"3.14\") = " + desimal);
        
        // Konversi ke string
        String strAngka = Integer.toString(100);
        System.out.println("  Integer.toString(100) = \"" + strAngka + "\"");
        
        // Operasi binary
        System.out.println("  Integer.toBinaryString(10) = " + Integer.toBinaryString(10));
        System.out.println("  Integer.toHexString(255) = " + Integer.toHexString(255));
        
        // Perbandingan
        int hasil = Integer.compare(10, 5);
        System.out.println("  Integer.compare(10, 5) = " + hasil + " (positif = lebih besar)");
    }

    // =========================================================================
    // TYPE CASTING
    // =========================================================================
    
    /**
     * Type Casting adalah konversi dari satu tipe data ke tipe lainnya.
     * 
     * 1. Widening (Implicit) - otomatis, dari kecil ke besar
     *    byte -> short -> int -> long -> float -> double
     * 
     * 2. Narrowing (Explicit) - manual, dari besar ke kecil
     *    Bisa kehilangan data!
     */
    public static void demonstrateTypeCasting() {
        System.out.println("\n\n🔄 TYPE CASTING");
        System.out.println("-".repeat(60));
        
        // === WIDENING CASTING (Otomatis) ===
        System.out.println("Widening Casting (otomatis, aman):");
        
        int angkaInt = 100;
        long angkaLong = angkaInt;        // int -> long (otomatis)
        float angkaFloat = angkaLong;     // long -> float (otomatis)
        double angkaDouble = angkaFloat;  // float -> double (otomatis)
        
        System.out.println("  int    -> long   : " + angkaInt + " -> " + angkaLong);
        System.out.println("  long   -> float  : " + angkaLong + " -> " + angkaFloat);
        System.out.println("  float  -> double : " + angkaFloat + " -> " + angkaDouble);
        
        // === NARROWING CASTING (Manual) ===
        System.out.println("\nNarrowing Casting (manual, hati-hati!):");
        
        double nilaiDouble = 9.78;
        int nilaiInt = (int) nilaiDouble;  // Kehilangan desimal!
        
        System.out.println("  double -> int : " + nilaiDouble + " -> " + nilaiInt + " (desimal hilang!)");
        
        int nilaiBesar = 130;
        byte nilaiByte = (byte) nilaiBesar;  // Overflow!
        
        System.out.println("  int -> byte   : " + nilaiBesar + " -> " + nilaiByte + " (overflow! byte max=127)");
        
        // === CHAR DAN INT ===
        System.out.println("\nChar dan Int:");
        
        char huruf = 'A';
        int kodeAscii = huruf;            // char -> int (otomatis)
        System.out.println("  'A' -> int : " + kodeAscii + " (ASCII code)");
        
        int kode = 66;
        char hurufDariKode = (char) kode; // int -> char (manual)
        System.out.println("  66 -> char : '" + hurufDariKode + "'");
    }

    // =========================================================================
    // STRING OPERATIONS
    // =========================================================================
    
    /**
     * String di Java adalah objek immutable (tidak bisa diubah).
     * Setiap operasi menghasilkan String baru.
     */
    public static void demonstrateStringOperations() {
        System.out.println("\n\n📝 STRING OPERATIONS");
        System.out.println("-".repeat(60));
        
        // === PEMBUATAN STRING ===
        String nama = "Java Mastery";          // String literal (pooled)
        String greeting = new String("Hello"); // Object baru (tidak pooled)
        
        System.out.println("Pembuatan String:");
        System.out.println("  String literal : \"" + nama + "\"");
        System.out.println("  String object  : \"" + greeting + "\"");
        
        // === IMMUTABILITY ===
        System.out.println("\nImmutability:");
        String original = "Hello";
        String modified = original.toUpperCase();  // Membuat String baru
        
        System.out.println("  original : \"" + original + "\" (tidak berubah)");
        System.out.println("  modified : \"" + modified + "\" (String baru)");
        
        // === COMMON METHODS ===
        System.out.println("\nCommon Methods:");
        String text = "  Java Programming  ";
        
        System.out.println("  length()       : " + nama.length());
        System.out.println("  charAt(0)      : '" + nama.charAt(0) + "'");
        System.out.println("  substring(0,4) : \"" + nama.substring(0, 4) + "\"");
        System.out.println("  toUpperCase()  : \"" + nama.toUpperCase() + "\"");
        System.out.println("  toLowerCase()  : \"" + nama.toLowerCase() + "\"");
        System.out.println("  trim()         : \"" + text.trim() + "\"");
        System.out.println("  contains(\"a\")  : " + nama.contains("a"));
        System.out.println("  startsWith(\"J\"): " + nama.startsWith("J"));
        System.out.println("  indexOf(\"a\")   : " + nama.indexOf("a"));
        System.out.println("  replace(\"a\",\"@\"): \"" + nama.replace("a", "@") + "\"");
        
        // === STRING COMPARISON ===
        System.out.println("\nString Comparison:");
        String s1 = "hello";
        String s2 = "hello";
        String s3 = new String("hello");
        String s4 = "HELLO";
        
        System.out.println("  s1 == s2              : " + (s1 == s2) + " (same object dari pool)");
        System.out.println("  s1 == s3              : " + (s1 == s3) + " (different objects)");
        System.out.println("  s1.equals(s3)         : " + s1.equals(s3) + " (same content)");
        System.out.println("  s1.equalsIgnoreCase(s4): " + s1.equalsIgnoreCase(s4));
        
        // === STRING CONCATENATION ===
        System.out.println("\nString Concatenation:");
        
        // Menggunakan + operator
        String full = "Hello" + " " + "World";
        System.out.println("  + operator  : \"" + full + "\"");
        
        // Menggunakan concat()
        String concat = "Hello".concat(" World");
        System.out.println("  concat()    : \"" + concat + "\"");
        
        // Menggunakan String.format()
        String formatted = String.format("Nama: %s, Umur: %d", "Budi", 25);
        System.out.println("  format()    : \"" + formatted + "\"");
        
        // Menggunakan StringBuilder (untuk performa)
        StringBuilder sb = new StringBuilder();
        sb.append("Hello").append(" ").append("World");
        System.out.println("  StringBuilder: \"" + sb.toString() + "\"");
        
        // === STRING SPLIT DAN JOIN ===
        System.out.println("\nSplit dan Join:");
        String csv = "apel,jeruk,mangga,durian";
        String[] buah = csv.split(",");
        System.out.println("  split(\",\")  : " + java.util.Arrays.toString(buah));
        
        String joined = String.join(" | ", buah);
        System.out.println("  join(\" | \") : \"" + joined + "\"");
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("        SELESAI - DATA TYPES");
        System.out.println("=".repeat(60));
    }
}
