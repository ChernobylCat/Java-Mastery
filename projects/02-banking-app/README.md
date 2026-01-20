# Project 2: Banking Application

**Kompleksitas: ⭐⭐⭐ (Intermediate)**

## Deskripsi
Aplikasi perbankan dengan sistem transfer, history transaksi, dan kalkulasi bunga.

## Fitur
- ✅ Multiple account types (Savings, Checking)
- ✅ Transfer antar akun dengan validasi
- ✅ Transaction history dengan pagination
- ✅ Interest calculation
- ✅ Statement generation

## DSA yang Digunakan
- **Queue** - Transaction processing queue
- **Stack** - Undo last transaction
- **Binary Search** - Transaction lookup by date

## Cara Menjalankan
```bash
cd projects/02-banking-app
javac -d out src/*.java
java -cp out BankingApp
```
