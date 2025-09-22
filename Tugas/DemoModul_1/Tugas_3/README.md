# 📘 Deskripsi Program – Kelulusan Mahasiswa

## **Deskripsi Umum**

Program ini menentukan status kelulusan mahasiswa berdasarkan nilai ujian akhir.

- Jika nilai **≥ 60.0**, maka mahasiswa dinyatakan **Lulus**.
- Jika nilai **< 60.0**, maka mahasiswa dinyatakan **Tidak Lulus**.
- Program menerima **nama mahasiswa** (string) dan **nilai ujian akhir** (bilangan desimal `double`) sebagai input.

---

## **a. Deskripsi Formal**

### Spesifikasi Program

```bash
{ |P| } C { |Q| }
```

```bash
{ nama ≠ "" ∧ nilai ≥ 0 } C { Status = "Lulus" jika nilai ≥ 60;
                              Status = "Tidak Lulus" jika nilai < 60 }
```

### Penjelasan:

1. **P (Precondition)**: Kondisi awal yang harus dipenuhi sebelum program dijalankan.

   - `nama` tidak boleh kosong (string valid).
   - `nilai` adalah bilangan real (float/double) dengan nilai ≥ 0.

2. **C (Command)**: Program atau perintah yang dieksekusi.

   - Program membaca input `nama` dan `nilai`.
   - Program membandingkan `nilai` dengan batas kelulusan (60).
   - Program menentukan status kelulusan.

3. **Q (Postcondition)**: Kondisi yang harus dipenuhi setelah program dijalankan.

   - Program akan menampilkan keluaran berupa:

     ```bash
     Nama: <nama> | Nilai: <nilai> | Status: <Lulus/Tidak Lulus>
     ```

---

## **b. Deskripsi Informal**

- **Parameter**:

  - `nama` → String (nama mahasiswa)
  - `nilai` → Double (nilai ujian akhir dalam rentang 0.0 – 100.0)

- **Proses**:

  - Program membaca nama dan nilai ujian akhir.
  - Program memvalidasi nilai agar berada pada rentang yang diperbolehkan (0.0 – 100.0).
  - Program menentukan status kelulusan berdasarkan nilai ujian akhir.

- **Returns**:

  - Status kelulusan mahasiswa:

    - **Lulus**, jika nilai ≥ 60.0
    - **Tidak Lulus**, jika nilai < 60.0
