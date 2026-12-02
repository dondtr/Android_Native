package vn.edu.course.helloworld;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";
    private static final String KEY_NAME = "greeted_name";

    private TextView greetingText;
    private EditText nameInput;
    @Nullable private String greetedName;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        greetingText = findViewById(R.id.greetingText);
        nameInput = findViewById(R.id.nameInput);
        Button sayHelloButton = findViewById(R.id.sayHelloButton);

        if (savedInstanceState != null) {
            greetedName = savedInstanceState.getString(KEY_NAME);
        }

        Log.d(TAG, "onCreate, restored=" + (savedInstanceState != null));
        showGreeting();

        sayHelloButton.setOnClickListener(v -> sayHello());
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy");
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(KEY_NAME, greetedName);
    }

    private void sayHello() {
        String name = nameInput.getText().toString().trim();
        if (name.isEmpty()) {
            Toast.makeText(this, R.string.toast_enter_name, Toast.LENGTH_SHORT).show();
        } else {
            greetedName = name;
            showGreeting();
        }
    }

    private void showGreeting() {
        if (greetedName == null) {
            greetingText.setText(getString(
                    R.string.greeting_intro,
                    getString(R.string.student_name),
                    getString(R.string.student_id)));
        } else {
            greetingText.setText(getString(R.string.greeting_pattern, greetedName));
        }
    }
}
