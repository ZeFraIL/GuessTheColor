package zeev.fraiman.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private View colorToGuess;
    private View userColorDisplay;
    private SeekBar redSlider;
    private SeekBar greenSlider;
    private SeekBar blueSlider;
    private Button submitButton;
    private Button hintButton;
    private TextView redValue;
    private TextView greenValue;
    private TextView blueValue;

    private int targetRed;
    private int targetGreen;
    private int targetBlue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        colorToGuess = findViewById(R.id.color_to_guess);
        userColorDisplay = findViewById(R.id.user_color_display);
        redSlider = findViewById(R.id.red_slider);
        greenSlider = findViewById(R.id.green_slider);
        blueSlider = findViewById(R.id.blue_slider);
        submitButton = findViewById(R.id.submit_button);
        hintButton = findViewById(R.id.hint_button);
        redValue = findViewById(R.id.red_value);
        greenValue = findViewById(R.id.green_value);
        blueValue = findViewById(R.id.blue_value);

        SeekBar.OnSeekBarChangeListener sliderChangeListener = new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                updateUserColor();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) { }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) { }
        };

        redSlider.setOnSeekBarChangeListener(sliderChangeListener);
        greenSlider.setOnSeekBarChangeListener(sliderChangeListener);
        blueSlider.setOnSeekBarChangeListener(sliderChangeListener);

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkGuess();
            }
        });

        hintButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                giveHint();
            }
        });

        generateNewColor();
    }

    private void updateUserColor() {
        int red = redSlider.getProgress();
        int green = greenSlider.getProgress();
        int blue = blueSlider.getProgress();
        userColorDisplay.setBackgroundColor(Color.rgb(red, green, blue));

        redValue.setText("R: " + red);
        greenValue.setText("G: " + green);
        blueValue.setText("B: " + blue);
    }

    private void generateNewColor() {
        Random random = new Random();
        targetRed = random.nextInt(256);
        targetGreen = random.nextInt(256);
        targetBlue = random.nextInt(256);

        colorToGuess.setBackgroundColor(Color.rgb(targetRed, targetGreen, targetBlue));

        redSlider.setProgress(0);
        greenSlider.setProgress(0);
        blueSlider.setProgress(0);

        updateUserColor();
    }

    private void checkGuess() {
        int userRed = redSlider.getProgress();
        int userGreen = greenSlider.getProgress();
        int userBlue = blueSlider.getProgress();

        int redDiff = Math.abs(targetRed - userRed);
        int greenDiff = Math.abs(targetGreen - userGreen);
        int blueDiff = Math.abs(targetBlue - userBlue);

        int totalDiff = redDiff + greenDiff + blueDiff;
        int score = (int) (((double) (765 - totalDiff) / 765) * 100);

        Toast.makeText(this, "Your score: " + score, Toast.LENGTH_SHORT).show();

        generateNewColor();
    }

    private void giveHint() {
        int userRed = redSlider.getProgress();
        int userGreen = greenSlider.getProgress();
        int userBlue = blueSlider.getProgress();

        if (userRed < targetRed) {
            Toast.makeText(this, "More red", Toast.LENGTH_SHORT).show();
        } else if (userRed > targetRed) {
            Toast.makeText(this, "Less red", Toast.LENGTH_SHORT).show();
        } else if (userGreen < targetGreen) {
            Toast.makeText(this, "More green", Toast.LENGTH_SHORT).show();
        } else if (userGreen > targetGreen) {
            Toast.makeText(this, "Less green", Toast.LENGTH_SHORT).show();
        } else if (userBlue < targetBlue) {
            Toast.makeText(this, "More blue", Toast.LENGTH_SHORT).show();
        } else if (userBlue > targetBlue) {
            Toast.makeText(this, "Less blue", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "You got it!", Toast.LENGTH_SHORT).show();
        }
    }
}
