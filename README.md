# 📚 Daily Student Planner

Aplikasi Android untuk membantu mahasiswa mengelola tugas kuliah, jadwal kegiatan, dan catatan penting harian.

## ✨ Fitur

### Fitur Utama (CRUD)
- ✅ **Login** - Dummy login dengan username/password hardcoded
- ✅ **Lihat Daftar Tugas** - Menampilkan semua tugas dengan RecyclerView/LazyColumn
- ✅ **Tambah Tugas** - Menambahkan tugas baru melalui POST API
- ✅ **Edit Tugas** - Mengubah data tugas melalui PUT API
- ✅ **Hapus Tugas** - Menghapus tugas melalui DELETE API
- ✅ **Detail Tugas** - Menampilkan detail lengkap tugas
- ✅ **Navigasi** - Navigasi antar halaman menggunakan Navigation Compose

### Fitur Tambahan
- ✅ **Status Tugas** - Tandai tugas sebagai "Belum Selesai" atau "Selesai"
- ✅ **Filter Tugas** - Filter berdasarkan Hari Ini, Belum Selesai, atau Selesai
- ✅ **Prioritas Tugas** - Set prioritas (Rendah, Sedang, Tinggi) dengan warna visual
- ✅ **Reminder Visual** - Icon dan warna untuk status dan prioritas

## 🏗️ Arsitektur

- **MVVM (Model-View-ViewModel)** - Arsitektur yang clean dan mudah di-maintain
- **Jetpack Compose** - UI modern dengan Compose
- **Retrofit** - Networking untuk REST API
- **Coroutines** - Async operations
- **Navigation Compose** - Navigasi antar screen
- **ViewModel** - State management

## 📱 Halaman Aplikasi

1. **Splash Screen** - Screen pertama saat aplikasi dibuka
2. **Login Page** - Halaman login dengan dummy credentials
3. **Home / Dashboard** - Daftar tugas dengan filter dan search
4. **List Tugas** - RecyclerView/LazyColumn menampilkan semua tugas
5. **Tambah Tugas** - Form untuk menambah tugas baru
6. **Edit / Detail Tugas** - Form untuk mengedit atau melihat detail tugas
7. **Profile / About App** - Informasi aplikasi dan logout

## 🛠️ Tech Stack

- **Kotlin** - Bahasa pemrograman
- **Jetpack Compose** - UI framework
- **Retrofit** - HTTP client
- **Gson** - JSON parsing
- **ViewModel** - State management
- **Navigation Compose** - Navigation
- **Coroutines** - Concurrency
- **Material Design 3** - Design system

## 📦 Dependencies

Lihat file `app/build.gradle.kts` untuk daftar lengkap dependencies.

## 🚀 Setup & Installation

### Prerequisites
- Android Studio (Hedgehog atau lebih baru)
- JDK 11 atau lebih baru
- Android SDK 22+ (minSdk)

### Langkah-langkah

1. **Clone repository**
   ```bash
   git clone <repository-url>
   cd LetsDoItTugasBesar
   ```

2. **Setup API**
   - Baca file `API_SETUP.md` untuk panduan lengkap
   - Pilih salah satu opsi: MockAPI (direkomendasikan), JSON Server, atau backend sendiri
   - Update `BASE_URL` di `app/src/main/java/com/example/letsdoit_tugasbesar/util/Constants.kt`

3. **Build & Run**
   - Buka project di Android Studio
   - Sync Gradle
   - Run aplikasi di emulator atau device

## 🔐 Login Credentials

**Username**: `student`  
**Password**: `student123`

## 📡 API Endpoints

Aplikasi menggunakan REST API dengan endpoint berikut:

- `GET /tasks` - Ambil semua tugas
- `GET /tasks/{id}` - Ambil tugas by ID
- `POST /tasks` - Buat tugas baru
- `PUT /tasks/{id}` - Update tugas
- `DELETE /tasks/{id}` - Hapus tugas

Lihat `API_SETUP.md` untuk detail setup API.

## 📁 Struktur Project

```
app/src/main/java/com/example/letsdoit_tugasbesar/
├── data/
│   ├── api/              # Retrofit API service
│   ├── model/            # Data models (Task, User)
│   └── repository/       # Repository pattern
├── navigation/           # Navigation setup
├── ui/
│   ├── screen/          # UI screens
│   ├── theme/           # Theme & colors
│   └── viewmodel/       # ViewModels
├── util/                # Utilities (Constants, PreferencesHelper)
└── MainActivity.kt      # Main activity
```

## 🎨 UI/UX

- **Warna Soft** - Menggunakan warna biru dan hijau yang soft
- **Material Design 3** - Mengikuti Material Design guidelines
- **UX Sederhana** - Alur yang jelas dan mudah dipahami

## 📝 Catatan

- Aplikasi ini menggunakan dummy login (hardcoded credentials)
- Data disimpan di API, tidak ada database lokal
- Format tanggal: `YYYY-MM-DD` (contoh: `2024-12-31`)

## 🐛 Troubleshooting

Lihat bagian Troubleshooting di `API_SETUP.md` untuk solusi masalah umum.

## 📄 License

Project ini dibuat untuk keperluan tugas besar.

---

**Dibuat dengan ❤️ menggunakan Kotlin & Jetpack Compose**

