**ProlanWithSurya — Technical Reference Repository for Advanced Programming Practicum (Java Focused)**

This repository contains working implementations of laboratory assignments from the *Advanced Programming (PROLAN)* course, primarily in **Java**. It is designed as a public technical reference — preserved for archival, educational, and comparative purposes.

All code is provided under **MIT License**. You are encouraged to clone, study, adapt, and improve — especially if you’re sharpening your Java engineering skills.

---

## 🧰 1. Repository Clone & Setup

### Prerequisites:
- Git ≥ 2.30
- JDK 11 or later (OpenJDK recommended)
- Terminal / CLI access
- (Optional) IDE: IntelliJ IDEA, VS Code with Java Extension Pack, or Eclipse

---

### Step 1: Clone the Repository

```bash
git clone https://github.com/LearnWithSuryaa/ProlanWithSurya.git
cd ProlanWithSurya
```
---

### Step 2: Verify Java Installation

Ensure Java is properly installed:

```bash
java -version
javac -version
```

Expected output (example):
```
openjdk version "17.0.9" 2023-10-17
OpenJDK Runtime Environment (build 17.0.9+8)
OpenJDK 64-Bit Server VM (build 17.0.9+8, mixed mode)
```

If not installed → [Download OpenJDK](https://adoptium.net/)

---

### Step 3: Compile & Run Java Code

Navigate to any Java assignment directory (e.g., `Tugas_3/`):

```bash
cd Tugas_3
javac Main.java          # Compile
java Main                # Run
```

> 💡 Tip: If multiple `.java` files exist, compile all:
> ```bash
> javac *.java
> java Main
> ```

---

## 🛠️ 2. Recommended Java Toolchain for Development & Analysis

Berikut tools yang **sangat direkomendasikan** untuk bekerja dengan kode Java di repo ini — baik untuk belajar, debugging, maupun optimasi.

---

### 🔹 A. Build Tools (Opsional, tapi berguna jika proyek kompleks)

#### ➤ Apache Maven (jika struktur `pom.xml` tersedia)
```bash
mvn compile
mvn exec:java -Dexec.mainClass="Main"
```

#### ➤ Gradle (jika `build.gradle` tersedia)
```bash
gradle build
gradle run
```

> Jika repo ini masih “spill” tanpa build tool, Anda bisa tetap pakai `javac` + `java` biasa — itu normal untuk tugas praktikum.

---

### 🔹 B. Static Analysis & Code Quality

#### ➤ Checkstyle (untuk gaya kode)
```bash
java -jar checkstyle-*.jar -c /path/to/checkstyle.xml YourFile.java
```
→ Bantu pelajari standar penulisan kode Java yang baik.

#### ➤ PMD / SpotBugs (cari code smell & bug potensial)
```bash
pmd check -d . -R rulesets/java/quickstart.xml
```
→ Berguna untuk mengevaluasi kualitas kode — termasuk kode Anda vs kode di repo ini.

---

### 🔹 C. Debugging & Profiling

#### ➤ jdb (Java Debugger — built-in)
```bash
jdb Main
> stop in Main.main
> run
> step
> print variableName
```

#### ➤ VisualVM (GUI Profiler & Monitor)
Download: https://visualvm.github.io/  
→ Pantau memory usage, CPU, thread — sangat berguna saat belajar struktur data atau rekursi.

#### ➤ jconsole / jvisualvm (bundled with JDK)
```bash
jconsole
```
→ Untuk monitoring JVM real-time.

---

### 🔹 D. Dependency & Classpath Management

Jika tugas menggunakan library eksternal (misal: JUnit, JSON, dsb):

```bash
javac -cp ".:lib/*" Main.java
java -cp ".:lib/*" Main
```

> 💡 Di Windows, ganti `:` dengan `;` → `-cp ".;lib/*"`

---

### 🔹 E. Testing (JUnit 5 — jika tersedia)

Jika ada file test:

```bash
javac -cp ".:junit-jupiter-5.x.x.jar" YourTest.java Main.java
java -jar junit-platform-console-standalone-1.9.x.jar --class-path . --scan-class-path
```

Atau gunakan IDE — jauh lebih mudah.

---

## 📜 3. License & Permissions

```
MIT License

Copyright (c) [year] Surya

Permission is hereby granted [...] (full text as in previous version)
```

> ✅ Bebas gunakan, modifikasi, distribusikan — termasuk untuk tugas kuliah.  
> ✅ Tidak wajib atribusi — tapi akan sangat dihargai jika Anda mention repo ini.  
> ✅ Tidak ada jaminan — kode bisa mengandung bug atau solusi suboptimal (sengaja dibiarkan sebagai bahan belajar).

---

## ⚠️ 4. Academic & Engineering Notes

- **Kode di sini bukan solusi “final”** — banyak yang merupakan first-draft, brute-force, atau naive implementation. Itu bagian dari proses belajar.
- **Jangan submit mentah-mentah** — pahami, refactor, lalu klaim sebagai pemahaman Anda.
- **Gunakan tools di atas untuk bandingkan performa & kualitas kode** — itu nilai tambah utama repo ini.
- **Tambahkan dokumentasi atau test case Anda sendiri** — itu cara terbaik untuk benar-benar menguasai materi.

---

## 🔄 5. Contribution & Feedback

Meski ini arsip pribadi, kontribusi diterima:

- Koreksi bug → buka **Issue**
- Solusi lebih baik → **Pull Request**
- Tambah dokumentasi/tooling → sangat dipersilakan

---

## 🧑‍💻 Final Note — From Surya

> “Repo ini adalah laboratorium kecil saya — tempat kode praktikum ‘ditumpahkan’ setelah deadline, lalu dibuka untuk siapa saja yang ingin belajar dari proses nyata.  
> Jika Anda menggunakan Java: compile, debug, profile, bandingkan.  
> Jadikan kode ini sebagai pijakan — bukan tujuan.  
> Dan jika Anda membuat versi yang lebih baik? Kirim balik. Mari belajar bersama.”
