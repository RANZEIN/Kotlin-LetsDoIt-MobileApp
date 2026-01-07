# 📡 Setup API untuk Daily Student Planner

Aplikasi ini memerlukan REST API untuk operasi CRUD tugas. Berikut beberapa opsi yang bisa digunakan:

## 🎯 Opsi 1: MockAPI (Paling Mudah - Direkomendasikan)

### Langkah-langkah:

1. **Daftar di MockAPI**
   - Kunjungi: https://mockapi.io/
   - Buat akun gratis
   - Buat project baru

2. **Buat Resource "tasks"**
   - Klik "New Resource"
   - Nama resource: `tasks`
   - Tambahkan fields berikut:
     ```
     - id: String (auto-generated)
     - title: String
     - description: String
     - dueDate: String
     - status: String (values: "pending", "completed")
     - priority: String (values: "low", "medium", "high")
     ```

3. **Dapatkan Base URL**
   - Setelah resource dibuat, MockAPI akan memberikan URL seperti:
     `https://xxxxxxxxxxxxx.mockapi.io/api/v1/`
   - Copy URL ini

4. **Update di Aplikasi**
   - Buka file: `app/src/main/java/com/example/letsdoit_tugasbesar/util/Constants.kt`
   - Ganti `BASE_URL` dengan URL MockAPI Anda:
     ```kotlin
     const val BASE_URL = "https://xxxxxxxxxxxxx.mockapi.io/api/v1/"
     ```

5. **Test API**
   - MockAPI menyediakan endpoint otomatis:
     - GET `/tasks` - Ambil semua tugas
     - POST `/tasks` - Buat tugas baru
     - GET `/tasks/:id` - Ambil tugas by ID
     - PUT `/tasks/:id` - Update tugas
     - DELETE `/tasks/:id` - Hapus tugas

---

## 🎯 Opsi 2: JSON Server (Lokal)

### Langkah-langkah:

1. **Install JSON Server**
   ```bash
   npm install -g json-server
   ```

2. **Buat file `db.json`**
   ```json
   {
     "tasks": []
   }
   ```

3. **Jalankan JSON Server**
   ```bash
   json-server --watch db.json --port 3000
   ```

4. **Update BASE_URL di aplikasi**
   - Untuk emulator Android: `http://10.0.2.2:3000/`
   - Untuk device fisik: `http://[IP-KOMPUTER-ANDA]:3000/`
   - Update di `Constants.kt`:
     ```kotlin
     const val BASE_URL = "http://10.0.2.2:3000/"
     ```

---

## 🎯 Opsi 3: Backend Sendiri (Laravel/Express/Spring Boot)

### Contoh Endpoint yang Diperlukan:

```
GET    /tasks          - Ambil semua tugas
GET    /tasks/:id      - Ambil tugas by ID
POST   /tasks          - Buat tugas baru
PUT    /tasks/:id      - Update tugas
DELETE /tasks/:id      - Hapus tugas
```

### Format Request/Response:

**POST /tasks** (Create)
```json
Request Body:
{
  "title": "Tugas Matematika",
  "description": "Kerjakan soal halaman 10",
  "dueDate": "2024-12-31",
  "status": "pending",
  "priority": "high"
}

Response:
{
  "id": "1",
  "title": "Tugas Matematika",
  "description": "Kerjakan soal halaman 10",
  "dueDate": "2024-12-31",
  "status": "pending",
  "priority": "high"
}
```

**PUT /tasks/:id** (Update)
```json
Request Body:
{
  "title": "Tugas Matematika (Updated)",
  "description": "Kerjakan soal halaman 10-15",
  "dueDate": "2024-12-31",
  "status": "completed",
  "priority": "high"
}
```

---

## 🔧 Troubleshooting

### Error: "Failed to fetch tasks"
- Pastikan internet permission sudah ditambahkan di `AndroidManifest.xml` ✅
- Cek apakah BASE_URL sudah benar
- Pastikan API server berjalan (untuk JSON Server)
- Cek log di Logcat untuk detail error

### Error: "Connection refused"
- Untuk JSON Server lokal, pastikan menggunakan IP yang benar:
  - Emulator: `10.0.2.2`
  - Device fisik: IP komputer Anda di jaringan yang sama
- Pastikan firewall tidak memblokir port

### Error: "CORS" (jika pakai web browser)
- Tidak relevan untuk Android app
- Jika testing di browser, gunakan extension CORS

---

## 📝 Catatan Penting

1. **Format Tanggal**: Gunakan format `YYYY-MM-DD` (contoh: `2024-12-31`)
2. **Status**: Hanya `"pending"` atau `"completed"`
3. **Priority**: Hanya `"low"`, `"medium"`, atau `"high"`
4. **ID**: Biasanya auto-generated oleh API, tidak perlu dikirim saat create

---

## ✅ Checklist Setup

- [ ] API sudah dibuat (MockAPI/JSON Server/Backend sendiri)
- [ ] BASE_URL sudah diupdate di `Constants.kt`
- [ ] Test API dengan Postman/curl untuk memastikan berfungsi
- [ ] Build dan run aplikasi
- [ ] Test semua fitur CRUD di aplikasi

---

**Rekomendasi untuk Tugas Besar**: Gunakan **MockAPI** karena paling mudah dan tidak perlu setup backend sendiri. Cukup daftar, buat resource, dan copy URL!

