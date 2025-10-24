# Aplikasi Manajemen Kegiatan Budi

Aplikasi modern untuk membantu Budi mengingat dan mengelola kegiatan-kegiatannya dengan menggunakan Jetpack Compose dan Firebase Firestore.

## Fitur

- ✅ **Daftar Kegiatan**: Tampilkan semua kegiatan dengan format yang jelas
- ✅ **Nama Kegiatan**: Setiap kegiatan memiliki nama yang dapat disesuaikan
- ✅ **Tanggal & Waktu**: Format tanggal dd:MM:yyyy - HH:mm
- ✅ **Checkbox**: Tanda centang untuk menandai kegiatan yang sudah selesai
- ✅ **Sinkronisasi Firestore**: Semua data tersimpan dan tersinkronisasi dengan Firebase
- ✅ **Modern UI**: Interface yang indah dan mudah digunakan
- ✅ **Real-time Updates**: Perubahan langsung terlihat di semua perangkat

## Teknologi yang Digunakan

- **Jetpack Compose**: UI modern dan deklaratif
- **Firebase Firestore**: Database real-time untuk sinkronisasi data
- **Hilt**: Dependency injection
- **Material Design 3**: Desain yang konsisten dan modern
- **MVVM Architecture**: Arsitektur yang bersih dan maintainable

## Setup Firebase

1. Buka [Firebase Console](https://console.firebase.google.com/)
2. Buat project baru atau gunakan project yang sudah ada
3. Tambahkan aplikasi Android dengan package name: `com.example.quizz`
4. Download file `google-services.json` dan letakkan di folder `app/`
5. Aktifkan Firestore Database di Firebase Console

## Struktur Aplikasi

```
app/src/main/java/com/example/quizz/
├── data/
│   └── Task.kt                    # Model data untuk kegiatan
├── repository/
│   └── TaskRepository.kt         # Repository untuk akses Firestore
├── viewmodel/
│   └── TaskViewModel.kt          # ViewModel untuk business logic
├── ui/
│   ├── components/
│   │   ├── TaskCard.kt           # Komponen card untuk setiap kegiatan
│   │   └── AddTaskDialog.kt      # Dialog untuk menambah kegiatan
│   └── screens/
│       └── TaskListScreen.kt     # Screen utama daftar kegiatan
├── di/
│   └── AppModule.kt              # Dependency injection setup
└── MainActivity.kt               # Activity utama
```

## Cara Menggunakan

1. **Menambah Kegiatan**: 
   - Tap tombol "+" di pojok kanan atas
   - Masukkan nama kegiatan
   - Pilih tanggal dan waktu
   - Tap "Tambah"

2. **Menandai Selesai**:
   - Tap checkbox di sebelah kiri nama kegiatan
   - Kegiatan akan ditandai sebagai selesai dengan strikethrough

3. **Menghapus Kegiatan**:
   - Tap ikon trash di sebelah kanan setiap kegiatan

## Format Data

Setiap kegiatan memiliki:
- **Nama**: String nama kegiatan
- **Tanggal**: Format dd:MM:yyyy - HH:mm
- **Status**: Boolean (selesai/belum selesai)
- **Tanggal Dibuat**: Timestamp kapan kegiatan dibuat

## Sinkronisasi Real-time

Aplikasi menggunakan Firebase Firestore untuk sinkronisasi real-time:
- Semua perubahan langsung tersimpan ke cloud
- Data tersinkronisasi di semua perangkat
- Tidak perlu refresh manual

## Build dan Run

1. Pastikan Android Studio terinstall
2. Clone atau download project ini
3. Buka project di Android Studio
4. Sync project dengan Gradle
5. Connect device atau start emulator
6. Run aplikasi

## Dependencies

- Jetpack Compose BOM
- Firebase Firestore
- Hilt for DI
- Material Design 3
- Navigation Compose
- ViewModel Compose

## Catatan Penting

- Pastikan internet connection untuk sinkronisasi Firestore
- File `google-services.json` harus ada di folder `app/`
- Firestore rules harus dikonfigurasi untuk allow read/write
