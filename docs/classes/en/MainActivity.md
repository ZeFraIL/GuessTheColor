# Class Description: MainActivity

________________________________________
## 1. General Information
*   **Class Name:** `MainActivity`
*   **Type:** `Activity`
    *   *Definition:* An **Activity** is a single screen in an Android application. It provides the window where the app draws its user interface.
*   **Purpose:** This class is the heart of the "GuessTheColor" game. It manages the entire game logic: generating a target color, allowing the user to mix their own color using sliders, and calculating how close the user's guess is.
*   **Interaction:** It interacts with the Android System to display the screen and handles all user input (button clicks and slider movements).

________________________________________
## 2. Variables (Class Fields)

| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `colorToGuess` | `View` | A square box displaying the target color. | `onCreate`, `generateNewColor` |
| `userColorDisplay` | `View` | A square box showing the color mixed by the user. | `onCreate`, `updateUserColor` |
| `redSlider`, `greenSlider`, `blueSlider` | `SeekBar` | Sliders allowing the user to pick values from 0 to 255. | `onCreate`, `updateUserColor`, `generateNewColor`, `checkGuess`, `giveHint` |
| `submitButton` | `Button` | The button to confirm the guess. | `onCreate` |
| `hintButton` | `Button` | The button to get a hint. | `onCreate` |
| `redValue`, `greenValue`, `blueValue` | `TextView` | Labels that show the numeric value (0-255) of each slider. | `onCreate`, `updateUserColor` |
| `targetRed`, `targetGreen`, `targetBlue` | `int` | Stores the "secret" RGB values of the color the user must guess. | `generateNewColor`, `checkGuess`, `giveHint` |

*Terminology:* 
*   **View**: The basic building block for UI components.
*   **SeekBar**: A type of progress bar that allows the user to drag a "thumb" to select a value.
*   **RGB**: A color model where colors are made by mixing **R**ed, **G**reen, and **B**lue (each from 0 to 255).

________________________________________
## 3. Class Methods

### Method name: `onCreate`
*   **Type:** `protected`
*   **Return value:** `void` (returns nothing)
*   **Parameters:**
    | Name | Type | Description |
    | :--- | :--- | :--- |
    | `savedInstanceState` | `Bundle` | Contains data from the previous state (not used here). |
*   **What it does:** 
    1.  Sets up the UI layout using `setContentView`.
    2.  Links Java variables to XML components using `findViewById`.
    3.  Sets up **Listeners** (code that waits for user actions) for the sliders and buttons.
*   **When called:** Automatically by the Android system when the app starts.

### Method name: `updateUserColor`
*   **Type:** `private`
*   **Return value:** `void`
*   **Parameters:** None
*   **What it does:** 
    1.  Reads the current position (0-255) of the three sliders.
    2.  Creates a color using `Color.rgb()`.
    3.  Sets the background color of `userColorDisplay` to this mixed color.
    4.  Updates the text labels to show the numbers (e.g., "R: 150").
*   **When called:** Every time a user moves any of the sliders.

### Method name: `generateNewColor`
*   **Type:** `private`
*   **Return value:** `void`
*   **Parameters:** None
*   **What it does:** 
    1.  Uses a `Random` object to pick three numbers between 0 and 255.
    2.  Saves these numbers in `targetRed`, `targetGreen`, and `targetBlue`.
    3.  Sets the background of the `colorToGuess` box to this random color.
    4.  Resets the user's sliders to 0.
*   **When called:** When the app starts and after every guess.

### Method name: `checkGuess`
*   **Type:** `private`
*   **Return value:** `void`
*   **Parameters:** None
*   **What it does:** 
    1.  Calculates the difference between the user's sliders and the target numbers.
    2.  Sums up these differences to find the "total error".
    3.  Converts the error into a percentage score (100% is a perfect match).
    4.  Shows the score using a **Toast** (a small pop-up message).
    5.  Starts a new round by calling `generateNewColor()`.
*   **When called:** When the "Submit" button is clicked.

### Method name: `giveHint`
*   **Type:** `private`
*   **Return value:** `void`
*   **Parameters:** None
*   **What it does:** 
    1.  Compares the user's slider values with the target values.
    2.  If the user's Red is too low, it tells them "More red". If too high, "Less red".
    3.  It checks channels in order: Red, then Green, then Blue.
*   **When called:** When the "Hint" button is clicked.

________________________________________
## 4. Lifecycle (Activity)
*   **onCreate():** 
    *   *When:* Called when the Activity is first created.
    *   *What happens:* All the "wiring" happens here—connecting the logic to the screen. It also generates the first color to guess.

________________________________________
## 5. Interface Interaction (UI)
*   **Elements:** `SeekBar` (sliders), `View` (color boxes), `Button`, `TextView` (labels).
*   **Connection:** Uses `findViewById(R.id.name)` to find the elements defined in the `activity_main.xml` file.
*   **Events:** 
    *   `OnSeekBarChangeListener`: Reacts to slider movement.
    *   `OnClickListener`: Reacts to button taps.

________________________________________
## 6. Interaction with other components
*   This application currently consists of only one Activity. It does not use external databases or APIs. It uses the `Toast` class to communicate with the user.

________________________________________
## 7. General Logic
1.  The app starts and picks a random "secret" color.
2.  The user looks at the secret color and tries to match it by moving R, G, and B sliders.
3.  As sliders move, the user sees their color changing in real-time.
4.  User clicks "Submit" to see their score, or "Hint" if they are stuck.
5.  After submitting, the game resets with a new secret color.

________________________________________
## 8. Simplified Explanation
**Explanation in simple words:**
Think of this class like a **Digital Paint Mixer**. 
*   The **Target View** is a sample piece of wallpaper you are trying to match.
*   The **Sliders** are like taps for Red, Green, and Blue paint.
*   The **User Color Display** is your bucket where you are mixing the paint. 
*   `MainActivity` is the **Master Mixer** who watches what you do, gives you tips if you ask ("Put more red in the bucket!"), and tells you how well you did at the end of the day.

________________________________________
## 💡 Suggestions for Improvement
*   **Memory Management:** The `sliderChangeListener` is created as an anonymous inner class. While fine for this small app, in larger apps, it's often cleaner to implement the interface directly in the Activity or use a ViewModel.
*   **UI Feedback:** Instead of just a `Toast`, it would be more engaging to show a summary dialog with the "Secret" color vs the "User" color side-by-side after the guess.
