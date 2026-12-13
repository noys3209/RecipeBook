package com.noy.recipebook;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.noy.recipebook.models.User;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TextView tvWelcomeUser;
    private Button btnOpenFilter, btnAllRecipes, btnAbout;
    private Button btnCatBreakfast, btnCatLunch, btnCatDinner, btnCatBaking, btnCatDesserts;
    private Button btnTagVegetarian, btnTagVegan, btnTagGlutenFree;
    private User currentUser;

    // משתנים ששומרים את הסינונים שהמשתמש בחר
    private boolean isEasySelected = false;
    private boolean isQuickSelected = false;
    private int selectedStars = 0; // 0 = כל הדירוגים, 1-5 = דירוג ספציפי

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        displayUserGreeting();
        setupClickListeners();
    }

    private void initViews() {
        tvWelcomeUser = findViewById(R.id.tvWelcomeUser);
        btnOpenFilter = findViewById(R.id.btnOpenFilter);
        btnAllRecipes = findViewById(R.id.btnAllRecipes);
        btnAbout = findViewById(R.id.btnAbout);

        btnCatBreakfast = findViewById(R.id.btnCatBreakfast);
        btnCatLunch = findViewById(R.id.btnCatLunch);
        btnCatDinner = findViewById(R.id.btnCatDinner);
        btnCatBaking = findViewById(R.id.btnCatBaking);
        btnCatDesserts = findViewById(R.id.btnCatDesserts);

        btnTagVegetarian = findViewById(R.id.btnTagVegetarian);
        btnTagVegan = findViewById(R.id.btnTagVegan);
        btnTagGlutenFree = findViewById(R.id.btnTagGlutenFree);
    }

    private void displayUserGreeting() {
        currentUser = (User) getIntent().getSerializableExtra("CURRENT_USER");
        if (currentUser != null && currentUser.getFirstName() != null && !currentUser.getFirstName().isEmpty()) {
            String firstName = currentUser.getFirstName();
            String formattedName = firstName.substring(0, 1).toUpperCase() + firstName.substring(1);
            tvWelcomeUser.setText("שלום, " + formattedName + "!");
        }
    }

    private void setupClickListeners() {
        // כפתור סינון בצד
        btnOpenFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showMultiFilterDialog();
            }
        });

        // כפתור מעבר לדף אודות
        btnAbout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AboutActivity.class);
                startActivity(intent);
            }
        });

        // תוספת משלב 4: חיבור כפתורי הקטגוריות והתגיות לפתיחת RecipeListActivity
        btnAllRecipes.setOnClickListener(v -> openRecipeList("הכל"));
        btnCatBreakfast.setOnClickListener(v -> openRecipeList("ארוחת בוקר"));
        btnCatLunch.setOnClickListener(v -> openRecipeList("ארוחת צהריים"));
        btnCatDinner.setOnClickListener(v -> openRecipeList("ארוחת ערב"));
        btnCatBaking.setOnClickListener(v -> openRecipeList("אפייה"));
        btnCatDesserts.setOnClickListener(v -> openRecipeList("קינוחים"));
        btnTagVegetarian.setOnClickListener(v -> openRecipeList("צמחוני"));
        btnTagVegan.setOnClickListener(v -> openRecipeList("טבעוני"));
        btnTagGlutenFree.setOnClickListener(v -> openRecipeList("ללא גלוטן"));
    }

    // חלון סינון מתקדם: מאפשר בחירה מרובה (קל + מהיר) + בחירת דירוג אחד (5 עד 1) ללא התנגשות
    private void showMultiFilterDialog() {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(60, 40, 60, 20);
        layout.setBackgroundColor(Color.parseColor("#FFF9F3"));

        // כותרת חלק 1: אפשרויות בחירה מרובה
        TextView tvPrepTitle = new TextView(this);
        tvPrepTitle.setText("אופן הכנה (ניתן לבחור יחד):");
        tvPrepTitle.setTextSize(16);
        tvPrepTitle.setTextColor(Color.parseColor("#4E342E"));
        layout.addView(tvPrepTitle);

        CheckBox cbEasy = new CheckBox(this);
        cbEasy.setText("קל להכנה");
        cbEasy.setChecked(isEasySelected);
        layout.addView(cbEasy);

        CheckBox cbQuick = new CheckBox(this);
        cbQuick.setText("מהיר להכנה (עד 20 דקות)");
        cbQuick.setChecked(isQuickSelected);
        layout.addView(cbQuick);

        // כותרת חלק 2: דירוג כוכבים (בחירה יחידה למניעת התנגשות)
        TextView tvStarsTitle = new TextView(this);
        tvStarsTitle.setText("\nדירוג כוכבים (בחירה אחת):");
        tvStarsTitle.setTextSize(16);
        tvStarsTitle.setTextColor(Color.parseColor("#4E342E"));
        layout.addView(tvStarsTitle);

        RadioGroup radioGroupStars = new RadioGroup(this);
        String[] starLabels = {
                "כל הדירוגים",
                "דורג 5 כוכבים ⭐⭐⭐⭐⭐",
                "דורג 4 כוכבים ⭐⭐⭐⭐",
                "דורג 3 כוכבים ⭐⭐⭐",
                "דורג 2 כוכבים ⭐⭐",
                "דורג כוכב 1 ⭐"
        };
        int[] starValues = {0, 5, 4, 3, 2, 1};

        for (int i = 0; i < starLabels.length; i++) {
            RadioButton rb = new RadioButton(this);
            rb.setText(starLabels[i]);
            rb.setId(starValues[i]);
            if (selectedStars == starValues[i]) {
                rb.setChecked(true);
            }
            radioGroupStars.addView(rb);
        }
        layout.addView(radioGroupStars);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("סינון מתכונים");
        builder.setView(layout);

        builder.setPositiveButton("החל סינון", (dialog, which) -> {
            isEasySelected = cbEasy.isChecked();
            isQuickSelected = cbQuick.isChecked();
            int checkedRadioId = radioGroupStars.getCheckedRadioButtonId();
            selectedStars = (checkedRadioId != -1) ? checkedRadioId : 0;

            showActiveFiltersToast();
        });

        builder.setNeutralButton("נקה הכל", (dialog, which) -> {
            isEasySelected = false;
            isQuickSelected = false;
            selectedStars = 0;
            btnOpenFilter.setText("סינון ☰");
            Toast.makeText(this, "כל הסינונים נוקו", Toast.LENGTH_SHORT).show();
        });

        builder.setNegativeButton("ביטול", null);
        builder.show();
    }

    private void showActiveFiltersToast() {
        List<String> activeFilters = new ArrayList<>();
        if (isEasySelected) activeFilters.add("קל להכנה");
        if (isQuickSelected) activeFilters.add("מהיר להכנה");
        if (selectedStars > 0) activeFilters.add("דורג " + selectedStars + " כוכבים");

        if (activeFilters.isEmpty()) {
            btnOpenFilter.setText("סינון ☰");
            Toast.makeText(this, "מציג את כל המתכונים", Toast.LENGTH_SHORT).show();
        } else {
            btnOpenFilter.setText("סינון (" + activeFilters.size() + ") ☰");
            Toast.makeText(this, "סינון פעיל: " + String.join(" + ", activeFilters), Toast.LENGTH_LONG).show();
        }
    }

    // תוספת משלב 4: פתיחת מסך רשימת המתכונים עם הפרמטרים והסינונים שנבחרו
    private void openRecipeList(String categoryName) {
        Intent intent = new Intent(MainActivity.this, RecipeListActivity.class);
        intent.putExtra("CURRENT_USER", currentUser);
        intent.putExtra("CATEGORY", categoryName);
        intent.putExtra("ONLY_EASY", isEasySelected);
        intent.putExtra("ONLY_QUICK", isQuickSelected);
        intent.putExtra("EXACT_STARS", selectedStars);
        startActivity(intent);
    }
}