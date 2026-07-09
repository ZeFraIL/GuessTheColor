# 📱 Android Application Documentation: GuessTheColor

________________________________________
## 🧾 General Information
**Project Name:**  
GuessTheColor  
**Author(s):**  
Zeev Fraiman  
**Date:**  
May 2024  
**Language:**  
Java  
**Development Environment:**  
Android Studio  
**Android Version (minSdk / targetSdk):**  
28 / 36  

________________________________________
## 🎯 Project Goal
•	**Problem solved by the app:** An educational game that teaches the RGB color model through interactive guessing.  
•	**Importance:** Helps designers and developers better understand color components (Red, Green, Blue).  
•	**Target Audience:** Children, design students, logic game enthusiasts.  

________________________________________
## 📌 Requirements
### Functional Requirements
•	Random generation of a target color.  
•	User color control via three sliders (Red, Green, Blue).  
•	Real-time display of the currently selected color.  
•	Calculation of matching accuracy (score) upon submission.  
•	Hint system ("More red", "Less blue", etc.).  

### Non-Functional Requirements
•	**Performance:** Instant UI response to slider movements.  
•	**Usability:** Minimalist interface, intuitive without instructions.  
•	**Reliability:** Stable operation without crashes during user interactions.  

________________________________________
## 🧠 General Architecture
•	**Approach:**  
–	MVC (Model-View-Controller)  
•	**Rationale:**  
For a small single-screen application, MVC is the optimal choice, minimizing boilerplate code. `MainActivity` acts as the Controller, managing logic and View updates.  
•	**Key Components:**  
–	`MainActivity`: Lifecycle and logic management.  
–	`activity_main.xml`: User interface definition.  
–	`Random`: Random number generator for target colors.  

________________________________________
## 🧩 UML Diagram
**Description:**  
[MainActivity] –> [UI Elements (SeekBar, View)]  
[MainActivity] –> [Random (Model)]  

________________________________________
## 📂 Package Structure
–	`zeev.fraiman.myapplication`: Contains the main application class.  
–	**Purpose:** Ensures namespace uniqueness in the Android ecosystem.  
–	**Scalability:** For future expansion, packages like `ui`, `logic`, or `models` can be introduced.  

________________________________________
## 🧩 Class Descriptions
### 📌 Class: MainActivity
**Role:**  
Central hub of the application.  
**Responsibilities:**  
UI initialization, input event handling, result calculation, and providing hints.  
**Key Methods:**  
- `onCreate()` — Initializes components and sets listeners.  
- `updateUserColor()` — Updates the visual representation of the user's color as sliders move.  
- `generateNewColor()` — Creates a new task for the player.  
- `checkGuess()` — Compares user RGB values with the target and displays the score.  
- `giveHint()` — Comparison logic to assist the player.  
**Interactions:**  
Interacts directly with the Android SDK (Color, View, SeekBar, Toast).  

________________________________________
## 🔄 Application Workflow
**Scenario:**  
1. App Launch -> Target color is generated.  
2. User moves R, G, B sliders -> Preview color updates.  
3. (Optional) Click "Hint" -> A toast appears indicating which channel needs adjustment.  
4. Click "Submit" -> Similarity percentage is calculated, result is shown, and a new color is generated.  

________________________________________
## 🎨 UI/UX Analysis
•	**Design Rationale:** Vertical orientation used for easy one-handed operation.  
•	**Principles used:**  
–	**Simplicity:** No unnecessary menus.  
–	**Logic:** Sliders are arranged in R-G-B sequence.  
–	**Accessibility:** Clear numerical display of channel values.  
•	**Improvements:** Add dark theme support and animations for successful guesses.  

________________________________________
## ⚙️ Threading
**Description:**  
The application runs entirely on the Main Thread.  
•	**Rationale:** Calculations (color difference) are extremely simple and do not block the UI.  
•	**Prevention:**  
–	**ANR:** No heavy operations are performed.  
–	**Memory Leaks:** Adherence to standard Activity lifecycle methods.  

________________________________________
## 💾 Data Management
•	**Storage:** In-memory variables (class fields).  
•	**Rationale:** Data is session-based and does not require persistence between launches.  
•	**Safety:** Data encapsulation within `MainActivity`.  

________________________________________
## 🌐 Networking
•	The app has no network dependencies and operates fully offline.  

________________________________________
## 🔐 Security
•	No sensitive data is handled. No special permissions are required.  

________________________________________
## 🧪 Testing
•	**Test Types:** Manual functional testing.  
•	**Focus:** Verifying score calculation accuracy and hint logic.  

________________________________________
## 🐞 Error Handling
•	Input validation is handled by the `SeekBar` hardware/software limits (0-255).  

________________________________________
## ⚡ Performance
•	**Optimizations:** Direct View updates without complex computation.  
•	**Bottlenecks:** None identified for the current scope.  

________________________________________
## 🚀 Future Expansion
•	Leaderboard integration (SQLite/Room).  
•	Time-attack mode.  
•	Multiplayer mode via Firebase.