# UAssetGUI Mobile + Admin Panel Scaffold

Bu klasör, Android Studio ile açılabilecek bir **UAssetGUI** mobil iskeleti ve key tabanlı giriş için **admin panel** içerir.

## Android uygulama
- Paket adı: `com.urzuasset.gui`
- Uygulama adı: `UAssetGUI`
- Min SDK: 24 (Android 7+)
- Target/Compile SDK: 34 (Android 14)
- Ekranlar: `LoginActivity`, `MainActivity`, `EditorActivity` (ayrı XML layout)
- Login: sadece key ile `/api/validate` endpoint doğrulaması
- Tema: Day/Night + mor/mavi/kırmızı/beyaz palet
- Editör: UAsset/UEXP çift seçim zorlaması (bağımlı açılış)

> Not: Bu sürüm bir üretim başlangıç iskeletidir. Masaüstü UAssetGUI ile birebir binary edit, satır numarası, syntax highlight, tam geçmiş/sürümleme gibi ileri işlevler için UAssetAPI tabanlı native parser + gelişmiş editör bileşeni eklenmelidir.

## Admin panel
`admin-panel` dizininde Express tabanlı key yönetimi bulunur.

### Çalıştırma
```bash
cd admin-panel
npm install
npm start
```

Panel: `http://localhost:8080`

## Android Studio
1. `mobile/UAssetGUI` klasörünü Android Studio ile açın.
2. `KeyAuthService` içindeki `baseUrl` değerini panel adresinize göre değiştirin.
3. APK üretmek için Build > Build APK(s).
