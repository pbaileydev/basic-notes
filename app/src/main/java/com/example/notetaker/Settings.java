package com.example.notetaker;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;

public class Settings extends AppCompatActivity {
    public static final String PREFS = "PREFERENCES";
    public static final String CHOICE = "CHOSENTHEME";
    public static final String BUTTON = "RADIOBUTTON";
    public static final String BACKGROUND = "BACKGROUND";
    public static final String LISTCOLOR ="LISTCOLOR";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        final SharedPreferences sharedPreferences = getSharedPreferences(PREFS,MODE_PRIVATE);
        setTheme(sharedPreferences.getInt(CHOICE, R.style.AppTheme));
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        final LinearLayout linearLayout = (LinearLayout) findViewById(R.id.settings_screen);
        linearLayout.setBackgroundColor(getColor(sharedPreferences.getInt(BACKGROUND,R.color.Default)));
        final SharedPreferences.Editor editor = sharedPreferences.edit();
        RadioGroup group = findViewById(R.id.radioGroup);
        RadioButton defaultTheme = findViewById(R.id.default_theme);
        RadioButton orange = findViewById(R.id.orange_cream);
        RadioButton neon = findViewById(R.id.neon);
        RadioButton minimalist = findViewById(R.id.minimalist);
        group.check(sharedPreferences.getInt(BUTTON,R.id.default_theme));
        group.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                switch(checkedId){
                    case(R.id.default_theme):
                        //
                        editor.putInt(BUTTON,R.id.default_theme);
                        editor.putInt(CHOICE,R.style.AppTheme);
                        editor.putInt(BACKGROUND,R.color.Default);
                        editor.putInt(LISTCOLOR,R.color.List_Default);
                        editor.apply();
                        break;
                    case(R.id.orange_cream):
                        //
                        editor.putInt(BUTTON,R.id.orange_cream);
                        editor.putInt(CHOICE,R.style.ClearSky);
                        editor.putInt(BACKGROUND,R.color.MintBackground);
                        editor.putInt(LISTCOLOR,R.color.MintCard);
                        sharedPreferences.getInt(BACKGROUND,R.color.Default);
                        editor.apply();
                        break;
                    case(R.id.neon):
                        //
                        editor.putInt(BUTTON,R.id.neon);
                        editor.putInt(CHOICE,R.style.NeonLights);
                        editor.putInt(BACKGROUND,R.color.Light_pink);
                        editor.putInt(LISTCOLOR,R.color.BlueBackground);
                        editor.apply();
                        break;
                    case(R.id.minimalist):
                        //
                        editor.putInt(BUTTON,R.id.minimalist);
                        editor.putInt(CHOICE,R.style.Minimalist);
                        editor.putInt(BACKGROUND,R.color.WhiteBackground);
                        editor.putInt(LISTCOLOR,R.color.BlackBackground);
                        editor.apply();
                        break;
                    default:
                        editor.putInt(BUTTON,R.id.default_theme);
                        editor.putInt(CHOICE,R.style.AppTheme);
                        editor.apply();
                        break;
                }
            }
        });

    }

}
