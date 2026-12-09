# Savings Goal Tracker — Android Application

**Savings Goal Tracker** is a mobile Android application built with **Kotlin** and **Jetpack Compose** for tracking personal savings goals, categories, monthly savings performance, and financial transactions.

---

## About the Application

The application allows users to set and monitor savings goals, review monthly progress, organize goals by category, and view transaction history along with their user profile. The codebase is organized around a modern Android architecture (**MVVM + Repository pattern**) with a local database and dependency injection (`DatabaseModule`, `SavingsApplication`), enabling offline support and clear separation across UI, business logic, and data layers.

### Key Features

* **User Authentication:** Sign-in (`LoginScreen`) and sign-up (`SignupScreen`) screens with input validation (`AuthValidators`)
* **Dashboard:** Overview of active savings goals (`GoalCard`), categories (`CategoryItem`), monthly saving performance (`MonthlyPerformance`), and an empty state view (`EmptyGoalsState`)
* **Add Savings Goal:** Dedicated screen and card components for creating new savings goals (`AddGoalScreen`, `AddGoalCard`)
* **Goal Details:** Detailed view of an individual savings goal and its progress (`DetailsScreen`, `GoalDetailsViewModel`)
* **Profile & Transactions:** Access to user account details and transaction records (`ProfileScreen`, `Transaction`)[cite: 2]

---

## Tech Stack & Architecture

* **Language:** Kotlin
* **UI Framework:** Jetpack Compose with custom theme files (`Color.kt`, `Theme.kt`, `Type.kt`) and navigation (`NavGraph.kt`, `Screen.kt`)
* **Architecture:** MVVM (`ViewModel` and `UIState` classes per screen) with a Repository layer (`CategoryRepository`, `GoalRepository`, `MonthlySavingsRepository`, `TransactionRepository`, `UserRepository`)
* **Local Database:** Room/SQLite persistence layer featuring entities (`UserEntity`, `GoalEntity`, `CategoryEntity`, `MonthlySavingEntity`, `TransactionEntity`), DAOs, and `AppDatabase`
* **Dependency Injection:** Configured via `DatabaseModule` and `SavingsApplication`
* **Build System:** Gradle Kotlin DSL (`build.gradle.kts`, `settings.gradle.kts`, `gradle/libs.versions.toml`)[cite: 2]

---

## Project Structure

```text
app/src/main/java/com/example/savings/
├── MainActivity.kt                  # Main application activity
├── SavingsApplication.kt            # Application class for initialization
├── model/
│   ├── data/local/
│   │   ├── dao/                     # DAO interfaces (User, Goal, Category, MonthlySaving, Transaction)
│   │   ├── db/AppDatabase.kt        # Local database definition
│   │   └── entity/                  # Database entity classes
│   ├── di/DatabaseModule.kt         # Dependency injection module for database and repositories
│   └── repository/                  # Repository interfaces and implementations
└── presentation/
    ├── navigation/                  # NavGraph and Screen route definitions
    ├── theme/                       # Colors, typography, and app theme
    ├── ui/
    │   ├── components/              # Shared UI components
    │   └── screens/                 # App screens (auth, dashboard, add_goal, details, profile)
    ├── utils/AuthValidators.kt      # Authentication form validation helpers
    └── view_model/                  # Screen ViewModels and UIState models
```[cite: 2]

---

## Installation & Setup

1. **Clone or extract the repository** (`SavingsGoalTracker-main`).
2. **Open the project in Android Studio** (use a recent version supporting Kotlin and Gradle Kotlin DSL).
3. **Wait for Gradle sync** to resolve dependencies declared in `gradle/libs.versions.toml` and `app/build.gradle.kts` (`[fill in minSdk / Android Studio or Gradle versions if needed]`).
4. **Run the app** on an Android emulator or physical device (`Run 'app'`).[cite: 2]

---

## Testing

The project includes starter test directories:
* `app/src/test/java/com/example/savings/ExampleUnitTest.kt` — local unit tests
* `app/src/androidTest/java/com/example/savings/ExampleInstrumentedTest.kt` — instrumented tests running on an emulator or device (`[fill in test commands and license details]`)[cite: 2]
