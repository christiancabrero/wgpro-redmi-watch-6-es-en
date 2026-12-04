# WGPro (腕管Pro) — Spanish & English Edition for Xiaomi Redmi Watch 6 & Android

> **Target Smartwatch:** **Xiaomi Redmi Watch 6** (`p65` · Xiaomi Vela / HyperOS · `432 × 514 px` AMOLED) + 16 additional Xiaomi Vela watch/band build profiles included in source.
> **Companion App:** **WGPro Android Client** (`v3.26.11` · Android 7.0–16 / API 24–36 · Material 3).
> **Languages:** **100% Spanish (`ES`) & English (`EN`)** — 416 watch i18n keys + 1,432 Android UI strings with live in-app language switching (`System / Español / English`).
> **License:** **GNU General Public License v3.0 (GPL-3.0)** — Open-source translation & build based on [`typheye/wgpro`](https://github.com/typheye/wgpro).

[![Latest Release](https://img.shields.io/github/v/release/christiancabrero/wgpro-redmi-watch-6-es-en?style=for-the-badge&logo=github&label=Download%20RPK%20%2B%20APK)](https://github.com/christiancabrero/wgpro-redmi-watch-6-es-en/releases/latest)
![Device](https://img.shields.io/badge/Device-Xiaomi%20Redmi%20Watch%206%20(p65)-FF6900?style=for-the-badge&logo=xiaomi&logoColor=white)
![Android](https://img.shields.io/badge/Android-Companion%20APK%20(API%2024--36)-3DDC84?style=for-the-badge&logo=android&logoColor=black)
![Languages](https://img.shields.io/badge/Languages-ES%20%7C%20EN-1F6FEB?style=for-the-badge)
![License](https://img.shields.io/badge/License-GPL%20v3.0-8957E5?style=for-the-badge)

![WGPro ES/EN — Redmi Watch 6 & Android Companion Hero Showcase](screenshots/hero_showcase.png)
*Figura 1 / Figure 1 — Vista general de WGPro v3.26.11 traducido al español e inglés: menú principal del Xiaomi Redmi Watch 6 (`p65`), app móvil Android Material 3 con selector de idioma integrado y pantalla de ajustes nativos en el reloj.*

### Navegación Rápida / Quick Navigation

- **Descargar Binarios Compilados (`.rpk` + `.apk`):** [Última Release (`v3.26.11-es-en`)](https://github.com/christiancabrero/wgpro-redmi-watch-6-es-en/releases/latest)
- **Galería de Capturas con Leyenda:** [Reloj: Pantallas Principales](#reloj-pantallas-principales--watch-core-screens) · [Reloj: Chat, Transferencia y Lector](#reloj-chat-transferencia-y-lector--watch-chat-transfer--reader) · [App Android Companion](#app-android-companion--android-companion-app)
- **Guías de Instalación:** [🇪🇸 Español](#instalación-es) · [🇬🇧 English](#installation-en)
- **Compilar desde el Código Fuente:** [Vela Watch RPK + Android APK](#compilación-desde-código-fuente--build-from-source)
- **Créditos y Licencia Open Source:** [Atribución a Typheye y GPL-3.0](#créditos-y-licencia--credits--license)

---

## Investigación Open Source / Open-Source Verification

La aplicación original china **腕管Pro (WGPro)** (`com.typheye.wgpro`, `v3.26.11`) desarrollada por **台风眼 Typheye** es **100% código abierto bajo licencia GNU General Public License v3.0 (GPL-3.0)**:

- **Portal Open Source oficial:** [https://www.typheye.cn/?p=open](https://www.typheye.cn/?p=open)
- **Repositorio oficial en GitHub:** [https://github.com/typheye/wgpro](https://github.com/typheye/wgpro)
  - Rama `vela-wear`: Aplicación unificada para relojes y pulseras Xiaomi Vela (incluye perfil `p65` para **REDMI Watch 6**).
  - Rama `aosp-app`: Cliente oficial Android companion (gestión de dispositivos Xiaomi XMS, descarga/instalación de `.rpk`, comunidad, inicio de sesión QR y emulador Vela integrado).

Este repositorio mantiene intacta la licencia **GPL-3.0** y ofrece ambas aplicaciones traducidas al **español e inglés** y ya compiladas y firmadas listas para instalar.

---

## Descargas Incluidas en la Release / Release Binaries

Todos los binarios están disponibles en [GitHub Releases (`v3.26.11-es-en`)](https://github.com/christiancabrero/wgpro-redmi-watch-6-es-en/releases/latest) (los `.rpk` también se incluyen en [`builds/`](builds/) junto con [`SHA256SUMS.txt`](builds/SHA256SUMS.txt)):

| Archivo / File | Plataforma / Platform | Idioma / Language | Uso Recomendado / Recommended Use |
|---|---|---|---|
| `wgpro_p65_redmi-watch-6_3.26.11_es-en.rpk` | Redmi Watch 6 (`p65`, Vela) | **Multi ES / EN** (auto) | **Recomendado (Global):** cambia automáticamente entre Español e Inglés según el idioma del reloj. |
| `wgpro_p65_redmi-watch-6_3.26.11_es.rpk` | Redmi Watch 6 (`p65`, Vela) | **Español forzado** | Ideal para relojes con firmware chino o idioma del sistema distinto a `es` que quieran WGPro siempre en español. |
| `wgpro_p65_redmi-watch-6_3.26.11_en.rpk` | Redmi Watch 6 (`p65`, Vela) | **English forced** | Ideal para forzar WGPro siempre en inglés independientemente del idioma del reloj. |
| `wgpro-android-3.26.11-es-en.apk` | Android 7.0 – 16 (API 24–36) | **ES / EN + selector** | App móvil companion firmada (APK v2/v3) con recursos `values/` (EN) y `values-es/` (ES) + selector de idioma en **Ajustes → Idioma**. |

---

## Galería de Capturas y Leyendas / Captioned Visual Gallery

### Reloj: Pantallas Principales / Watch Core Screens

![Redmi Watch 6 — Core Screens in Spanish and English](screenshots/watch_ui_es_en.png)
*Figura 2 / Figure 2 — Pantallas principales de WGPro en Xiaomi Redmi Watch 6 (`432 × 514 px`, `R = 101 px`): (1) **Herramientas del sistema** en español (info de hardware/OS, almacenamiento y test de pantalla AMOLED), (2) **Gestor de archivos** completo con navegación de directorios internos, (3) **System Tools** en inglés y (4) **Settings** en inglés.*

### Reloj: Chat, Transferencia y Lector / Watch Chat, Transfer & Reader

![Redmi Watch 6 — Chat, File Transfer, Text Viewer & Credits](screenshots/watch_features_es_en.png)
*Figura 3 / Figure 3 — Funcionalidades avanzadas de WGPro en el reloj: (1) **Chat Reloj (WGChat)** con salas de chat y teclado latino QWERTY activado por defecto, (2) **Transferencia de archivos** por código de 6 dígitos y QR, (3) **Lector de texto (Text Viewer)** con guardado de progreso, color/tamaño de fuente y conmutador T9/QWERTY, y (4) pantalla **Acerca de / Info de la app** con los créditos completos al autor original y la traducción.*

### App Android Companion / Android Companion App

![WGPro Android Companion APK — Spanish & English UI](screenshots/android_companion_es_en.png)
*Figura 4 / Figure 4 — Cliente oficial Android Material 3 completamente traducido (`1.432` cadenas en `38` layouts XML y `82` clases Java): (1) pestaña **Dispositivos** en español con conexión XMS a Redmi Watch 6, gestor de descargas y emulador Vela integrado, (2) **Community & Apps Hub** en inglés con exploración de apps, recursos y autenticación QR, y (3) **Ajustes** con el nuevo **selector de idioma en vivo** (`Predeterminado del sistema` / `Español` / `English`).*

---

## Qué se ha Traducido y Mejorado / Translation & Improvements

### 1. App del Reloj (`vela-wear/` → `.rpk`)
- **416 claves i18n nativas** traducidas al inglés (`src/i18n/en.json`, `defaults.json`) y español (`src/i18n/es.json`), junto con las variantes de pulsera (`variants/band/src/i18n/`).
- **Eliminación de textos chinos incrustados** en `app.ux`, `storage.js`, `file.js`, `wgchat`, `plugin`, `x1web`, `musicplayer` y pantallas de depuración (conservando intactas las comprobaciones de protocolo del servidor backend).
- **Teclado latino por defecto:** el componente `InputMethod.ux` inicia ahora en modo latino (`en`) en lugar de Pinyin chino (`cn`) y el botón de selección muestra `OK`.
- **Compilación multi-idioma flexible:** `scripts/build.js` añade la opción `--lang=multi|es|en` para generar tanto el `.rpk` bilingüe automático como compilaciones forzadas en español o inglés.
- **Compatibilidad Protobuf respetada:** `p65` (REDMI Watch 6) se compila con `--enable-jsc` y sin `--enable-protobuf`, siguiendo estrictamente el perfil oficial para evitar reinicios.

### 2. App Móvil Android (`android-app/` → `.apk`)
- **1.432 cadenas de interfaz** extraídas de 38 archivos XML y 82 clases Java y migradas a recursos estándar de Android:
  - [`app/src/main/res/values/strings.xml`](android-app/app/src/main/res/values/strings.xml) (Inglés por defecto)
  - [`app/src/main/res/values-es/strings.xml`](android-app/app/src/main/res/values-es/strings.xml) (Español)
- **Helper centralizado [`I18n.java`](android-app/app/src/main/java/com/typheye/wgpro/utils/I18n.java):** permite que actividades, fragmentos, servicios en segundo plano y utilidades estáticas respondan inmediatamente a los cambios de idioma.
- **Selector de idioma integrado en Ajustes:** permite alternar entre *Predeterminado del sistema*, *Español* y *English* al instante mediante `AppCompatDelegate.setApplicationLocales()`.
- **Pantallas web locales (`assets/index.html`, `assets/wait.html`)** también localizadas.

---

## Instalación (ES)

### 1. Instalar la app en el Xiaomi Redmi Watch 6 (`.rpk`)
1. Descarga desde la [última Release](https://github.com/christiancabrero/wgpro-redmi-watch-6-es-en/releases/latest) el archivo `.rpk` que prefieras:
   - **`wgpro_p65_redmi-watch-6_3.26.11_es-en.rpk`** si tu reloj está en español o inglés (detección automática).
   - **`wgpro_p65_redmi-watch-6_3.26.11_es.rpk`** si tu reloj tiene firmware chino o quieres forzar siempre español.
2. Instala el `.rpk` en el reloj usando tu herramienta habitual de instalación de QuickApps Vela (por ejemplo, **WGPro Android**, **AstroBox**, **Mi Fitness Mod / Notify for Xiaomi** o **Vela Tool**).
3. Abre **WGPro** en el reloj y acepta los términos iniciales.

### 2. Instalar la app acompañante en Android (`.apk`)
1. Descarga **`wgpro-android-3.26.11-es-en.apk`** desde la [última Release](https://github.com/christiancabrero/wgpro-redmi-watch-6-es-en/releases/latest).
2. Permite la instalación de apps de orígenes desconocidos en tu teléfono Android e instala el APK.
3. Si ya tenías instalada la versión oficial china de `com.typheye.wgpro`, **desinstálala primero** (este APK está firmado con una clave de comunidad distinta).
4. Para cambiar el idioma en cualquier momento ve a **Ajustes → Idioma** (`Predeterminado del sistema` / `Español` / `English`).

---

## Installation (EN)

### 1. Install the Watch App on Xiaomi Redmi Watch 6 (`.rpk`)
1. Download your preferred `.rpk` from the [Latest Release](https://github.com/christiancabrero/wgpro-redmi-watch-6-es-en/releases/latest):
   - **`wgpro_p65_redmi-watch-6_3.26.11_es-en.rpk`** for automatic Spanish/English selection based on watch OS language.
   - **`wgpro_p65_redmi-watch-6_3.26.11_en.rpk`** (or `..._es.rpk`) to force English (or Spanish) regardless of watch firmware locale.
2. Sideload the `.rpk` onto your Redmi Watch 6 using **WGPro Android**, **AstroBox**, **Notify for Xiaomi**, or your preferred Xiaomi Vela QuickApp installer.

### 2. Install the Android Companion App (`.apk`)
1. Download **`wgpro-android-3.26.11-es-en.apk`** from the [Latest Release](https://github.com/christiancabrero/wgpro-redmi-watch-6-es-en/releases/latest).
2. If you previously installed the original Chinese `com.typheye.wgpro` APK, uninstall it first (different community signing key).
3. Install the APK and switch language anytime under **Settings → Language** (`Follow System` / `Español` / `English`).

---

## Compilación desde Código Fuente / Build from Source

### Compilar la app del reloj (`vela-wear/`)
Requisitos: **Node.js >= 18**, **OpenSSL** (nota: asegúrate de que la ruta de tu carpeta no contenga el carácter `#`, ya que webpack/rspack interpreta `#` como fragmento URL).

```bash
cd vela-wear
npm ci

# Generar certificado de firma local (no incluido en el repo)
mkdir -p sign/release
openssl req -newkey rsa:2048 -nodes \
  -keyout sign/release/private.pem \
  -x509 -days 3650 \
  -out sign/release/certificate.pem \
  -subj "/CN=com.typheye.wgpro"

# Compilar para Redmi Watch 6 (p65) en modo multi-idioma ES/EN, o forzado ES / EN:
node scripts/build.js p65 --lang=multi
node scripts/build.js p65 --lang=es
node scripts/build.js p65 --lang=en

# También puedes compilar para otros 16 dispositivos Xiaomi Vela (p62, o65, o62, o66cn, etc.):
node scripts/build.js all --lang=multi
```

### Compilar la app Android (`android-app/`)
Requisitos: **JDK 21** y **Android SDK (API 36 + Build-Tools 35/36)**.

```bash
cd android-app
cp keystore.properties.example keystore.properties
# Genera tu keystore (keytool -genkeypair ...) y configura keystore.properties

chmod +x ./gradlew
./gradlew assembleRelease
# Salida: app/build/outputs/apk/release/app-release.apk
```

---

## Créditos y Licencia / Credits & License

- **Autor original / Original Author:** **台风眼 Typheye**
  - Repositorio oficial / Official Repo: [github.com/typheye/wgpro](https://github.com/typheye/wgpro) (`vela-wear` & `aosp-app`)
  - Web oficial / Official Website: [wgpro.typheye.cn](https://wgpro.typheye.cn) · [typheye.cn/?p=open](https://www.typheye.cn/?p=open)
  - Contacto original / Original Contact: `typheye@typheye.com`
- **Traducción ES/EN, internacionalización (i18n), selector de idioma y compilación:** **Christian Cabrero** ([`@christiancabrero`](https://github.com/christiancabrero))
- **Licencia / License:** Este proyecto se distribuye bajo la misma licencia **GNU General Public License v3.0 (GPL-3.0)** que el proyecto original. Consulta el archivo [`LICENSE`](LICENSE) para más detalles.
