# ☕ Coffee Management App — Android (Kotlin)

A clean, beginner-friendly Android app built with Kotlin and XML layouts.
Fully offline. No API. Material Design 3 UI.

---

## 📱 Features

| Screen | Description |
|---|---|
| **Coffee Menu** | RecyclerView of 8 coffee items with name, price, description, emoji, and Add to Cart |
| **Cart** | Increase/decrease qty, remove items, running total |
| **Customer Details** | Name + phone input with validation |
| **Order Summary** | Read-only order review with Place Order button |
| **Order Confirmation** | Success screen with order ID, customer name, total |
| **Dark Mode Toggle** | Switch in the toolbar to toggle dark/light theme |

---

## 🗂️ Complete Project Structure

```
CoffeeApp/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/coffee/app/
│   │       │   ├── models/
│   │       │   │   ├── CoffeeItem.kt          ← Data class for menu item
│   │       │   │   └── CartItem.kt            ← Data class for cart entry
│   │       │   ├── utils/
│   │       │   │   └── CartManager.kt         ← Singleton in-memory cart
│   │       │   ├── adapters/
│   │       │   │   ├── CoffeeMenuAdapter.kt   ← RecyclerView for menu
│   │       │   │   ├── CartAdapter.kt         ← RecyclerView for cart
│   │       │   │   └── OrderSummaryAdapter.kt ← RecyclerView for summary
│   │       │   ├── MainActivity.kt            ← Screen 1: Coffee Menu
│   │       │   ├── CartActivity.kt            ← Screen 2: Cart
│   │       │   ├── CustomerDetailsActivity.kt ← Screen 3: Customer Info
│   │       │   ├── OrderSummaryActivity.kt    ← Screen 4: Order Review
│   │       │   └── OrderConfirmationActivity.kt ← Screen 5: Success
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   ├── activity_main.xml
│   │       │   │   ├── activity_cart.xml
│   │       │   │   ├── activity_customer_details.xml
│   │       │   │   ├── activity_order_summary.xml
│   │       │   │   ├── activity_order_confirmation.xml
│   │       │   │   ├── item_coffee_menu.xml   ← Menu row layout
│   │       │   │   ├── item_cart.xml          ← Cart row layout
│   │       │   │   └── item_order_summary.xml ← Summary row layout
│   │       │   ├── values/
│   │       │   │   ├── colors.xml
│   │       │   │   ├── strings.xml
│   │       │   │   └── themes.xml             ← Light theme
│   │       │   ├── values-night/
│   │       │   │   └── themes.xml             ← Dark theme
│   │       │   └── xml/
│   │       │       ├── backup_rules.xml
│   │       │       └── data_extraction_rules.xml
│   │       └── AndroidManifest.xml
│   └── build.gradle                           ← Dependencies
├── build.gradle                               ← Project-level plugins
├── settings.gradle
└── gradle.properties
```

---

## 🚀 Step-by-Step Setup Instructions

### Prerequisites

Before you begin, make sure you have:

1. **Android Studio** (Hedgehog 2023.1.1 or newer)
   - Download: https://developer.android.com/studio
2. **JDK 17** (bundled with Android Studio — no separate install needed)
3. **Android SDK** with API Level 34 installed
   - In Android Studio: SDK Manager → SDK Platforms → check Android 14 (API 34)

---

### Method A — Create Project from Scratch (Recommended)

Follow these steps exactly:

#### Step 1 — Create a New Project

1. Open **Android Studio**
2. Click **"New Project"**
3. Select **"Empty Views Activity"** → Click **Next**
4. Fill in:
   - **Name:** `CoffeeApp`
   - **Package name:** `com.coffee.app`
   - **Save location:** Choose any folder
   - **Language:** `Kotlin`
   - **Minimum SDK:** `API 21 (Android 5.0)`
5. Click **Finish** and wait for Gradle sync to complete

#### Step 2 — Replace build.gradle (app-level)

1. Open `app/build.gradle`
2. Replace the entire contents with the provided `app/build.gradle` file
3. Key additions:
   - `viewBinding true` in `buildFeatures`
   - `recyclerview:1.3.2` dependency
   - `material:1.11.0` dependency

#### Step 3 — Sync Gradle

Click the **"Sync Now"** banner at the top of Android Studio (or go to **File → Sync Project with Gradle Files**)

Wait for the sync to complete. This downloads all Material Design and RecyclerView libraries.

#### Step 4 — Add All Kotlin Files

Create or replace these files by right-clicking the appropriate package folder → **New → Kotlin Class/File**:

**Create package folders first:**
- Right-click `com.coffee.app` → New → Package → type `models`
- Right-click `com.coffee.app` → New → Package → type `utils`
- Right-click `com.coffee.app` → New → Package → type `adapters`

**Then create each file:**

| File | Package | Type |
|---|---|---|
| `CoffeeItem.kt` | `models` | Data Class |
| `CartItem.kt` | `models` | Data Class |
| `CartManager.kt` | `utils` | Object (Singleton) |
| `CoffeeMenuAdapter.kt` | `adapters` | Class |
| `CartAdapter.kt` | `adapters` | Class |
| `OrderSummaryAdapter.kt` | `adapters` | Class |
| `MainActivity.kt` | root | Class |
| `CartActivity.kt` | root | Class |
| `CustomerDetailsActivity.kt` | root | Class |
| `OrderSummaryActivity.kt` | root | Class |
| `OrderConfirmationActivity.kt` | root | Class |

Copy-paste the code from each provided `.kt` file.

#### Step 5 — Add Layout XML Files

Navigate to `app/src/main/res/layout/` and create these files (**New → Layout Resource File**):

| Filename | Root Element |
|---|---|
| `activity_main.xml` | `CoordinatorLayout` |
| `activity_cart.xml` | `LinearLayout` |
| `activity_customer_details.xml` | `ScrollView` |
| `activity_order_summary.xml` | `LinearLayout` |
| `activity_order_confirmation.xml` | `ScrollView` |
| `item_coffee_menu.xml` | `MaterialCardView` |
| `item_cart.xml` | `MaterialCardView` |
| `item_order_summary.xml` | `LinearLayout` |

Replace each file's content with the provided XML.

#### Step 6 — Update Resource Files

1. **`res/values/colors.xml`** — Replace with provided colors.xml
2. **`res/values/strings.xml`** — Replace with provided strings.xml
3. **`res/values/themes.xml`** — Replace with provided themes.xml (light theme)
4. **Create** `res/values-night/` folder → Add `themes.xml` (dark theme)
5. **Create** `res/xml/` folder → Add `backup_rules.xml` and `data_extraction_rules.xml`

#### Step 7 — Update AndroidManifest.xml

Replace `app/src/main/AndroidManifest.xml` with the provided version.

This registers all 5 Activities and sets `MainActivity` as the launcher.

#### Step 8 — Run the App

1. Connect an Android device via USB (enable USB Debugging in Developer Options)
   **OR** create an AVD: **Tools → Device Manager → Create Device**
   - Recommended: Pixel 6, API 34
2. Click the **▶ Run** button (or press `Shift+F10`)
3. Select your device/emulator
4. The app will build and launch in ~30–60 seconds

---

### Method B — Import Existing Project

If you have the complete folder structure:

1. Open Android Studio
2. **File → Open**
3. Navigate to the `CoffeeApp/` root folder
4. Click **OK**
5. Wait for Gradle sync
6. Click **▶ Run**

---

## 🧭 App Navigation Flow

```
MainActivity (Menu)
      │
      │  [View Cart button]
      ▼
CartActivity
      │
      │  [Proceed to Checkout]
      ▼
CustomerDetailsActivity
      │
      │  [Review Order →]
      ▼
OrderSummaryActivity
      │
      │  [Place Order] ──── clears cart
      ▼
OrderConfirmationActivity
      │
      │  [Back to Menu] ──── clears back stack
      ▼
MainActivity (fresh start)
```

---

## 🏗️ Architecture Overview

```
┌─────────────────────────────────────────────┐
│                  UI Layer                    │
│  MainActivity  CartActivity  OrderActivity   │
│      │               │            │         │
│      └───────────────┴────────────┘         │
│                      │                       │
│              Adapters (RecyclerView)          │
│  CoffeeMenuAdapter  CartAdapter  SummaryAdpt │
└──────────────────────┬──────────────────────┘
                       │
┌──────────────────────▼──────────────────────┐
│              Data / State Layer              │
│         CartManager (Singleton)             │
│     ┌────────────────────────────┐          │
│     │   mutableListOf<CartItem>  │          │
│     └────────────────────────────┘          │
└──────────────────────┬──────────────────────┘
                       │
┌──────────────────────▼──────────────────────┐
│                Models Layer                  │
│        CoffeeItem      CartItem              │
└─────────────────────────────────────────────┘
```

**Key Design Decisions:**
- **CartManager Singleton** — holds the cart state across all Activities without needing a database or ViewModel
- **Intent extras** — customer name/phone passed from CustomerDetailsActivity → OrderSummaryActivity → OrderConfirmationActivity
- **FLAG_ACTIVITY_CLEAR_TASK** — used when placing an order so the user can't press Back into the old order flow

---

## 🌙 Dark Mode

The app includes a **SwitchMaterial** toggle in the toolbar of the Menu screen.

- Toggling it calls `AppCompatDelegate.setDefaultNightMode()`
- Android automatically applies `res/values-night/themes.xml` for dark colors
- The switch state is read on `onCreate` to match the current mode

---

## 🛠️ Troubleshooting

| Problem | Solution |
|---|---|
| `Unresolved reference: SwitchMaterial` | Make sure `material:1.11.0` is in `app/build.gradle` and Gradle is synced |
| `Could not find class MaterialCardView` | Same as above — Gradle sync needed |
| `Activity not found` error at runtime | All 5 activities must be declared in `AndroidManifest.xml` |
| Dark mode switch not visible | Check `activity_main.xml` uses `CoordinatorLayout` with the correct toolbar |
| RecyclerView shows blank | Verify `layoutManager` is set in the Activity (e.g., `LinearLayoutManager`) |
| Build fails on `viewBinding` | Ensure `buildFeatures { viewBinding true }` is in `app/build.gradle` |
| Minimum SDK error | Set `minSdk 21` in `defaultConfig` inside `app/build.gradle` |

---

## 📦 Dependencies Used

| Library | Version | Purpose |
|---|---|---|
| `androidx.core:core-ktx` | 1.12.0 | Kotlin Android extensions |
| `androidx.appcompat:appcompat` | 1.6.1 | ActionBar, AppCompatActivity |
| `com.google.android.material:material` | 1.11.0 | MaterialCardView, MaterialButton, TextInputLayout, SwitchMaterial |
| `androidx.recyclerview:recyclerview` | 1.3.2 | RecyclerView for lists |
| `androidx.constraintlayout:constraintlayout` | 2.1.4 | Advanced XML layouts |

All dependencies are pulled from **Maven Central / Google** — no third-party repos needed.

---

## 💡 Extending the App (Next Steps)

- **Add Room Database** to persist cart data between sessions
- **Add ViewModel + LiveData** to follow MVVM architecture properly
- **Add a search bar** to filter the coffee menu
- **Add splash screen** using `SplashScreen` API (API 31+)
- **Add order history** screen using RecyclerView + Room
- **Add notifications** when order is "ready" using WorkManager

---

## 👨‍💻 Built With

- **Kotlin** 1.9.0
- **Android SDK** 34
- **Material Components for Android** 1.11.0
- **Android Studio** Hedgehog 2023.1.1

---

*Happy brewing! ☕*
