# SauceDemo Automation - Katalon Studio

## 📌 Deskripsi
Project ini dibuat untuk Assignment Day Extra Class 2: Handling Dynamic Elements & Wait Strategy.  
Automation menggunakan Katalon Studio pada website [Sauce Demo](https://www.saucedemo.com/).

## 🧪 Test Cases
1. **Login Test Case**
   - Login dengan user `standard_user`
   - Assertion: teks "Products" muncul

2. **Sorting Test Case**
   - Login → pilih dropdown sorting
   - Assertion: produk tersusun sesuai metode sorting

3. **Add to Cart Test Case**
   - Login → pilih produk → klik Add to Cart → buka Cart
   - Assertion: produk muncul di halaman Cart

4. **Checkout Process Test Case**
   - Login → add to cart → checkout → isi form → continue → finish
   - Assertion: teks "Thank you for your order!" muncul

## 🛠 Reflection
Kendala terbesar adalah munculnya pop‑up peringatan password lemah dari browser (Chrome).  
Pop‑up ini kadang menghentikan automation. Solusi yang saya temukan:
- Menjalankan automation di mode incognito
- Menonaktifkan password manager Chrome
- Alternatif: memperpendek timeout menjadi 5 detik agar automation selesai sebelum pop‑up muncul  

Dari pengalaman ini saya memahami pentingnya **wait strategy** dan **handling dynamic elements** untuk membuat automation yang robust.

## 🚀 Cara Menjalankan
1. Clone repository ini
2. Buka project di Katalon Studio
3. Jalankan test case sesuai kebutuhan
