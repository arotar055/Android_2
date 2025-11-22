package web.lera.helloworld;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.shashank.sony.fancytoastlib.FancyToast;

public class MainActivity extends AppCompatActivity {

    String[] lyrics = {
            "Твои глаза такие чистые, как небо!",
            "Назад нельзя. Такая сила притяжения",
            "Твои глаза... Останови это движение!",
            "Я для тебя остановлю эту Планету"
    };

    int index = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button songButton = findViewById(R.id.songButton);

        songButton.setOnClickListener(v -> {

            FancyToast.makeText(this,lyrics[index],FancyToast.LENGTH_LONG,FancyToast.DEFAULT,true).show();

            index++;

            if (index >= lyrics.length) {
                index = 0;
            }
        });
    }
}


