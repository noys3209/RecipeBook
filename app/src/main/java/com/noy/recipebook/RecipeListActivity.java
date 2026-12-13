package com.noy.recipebook;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.noy.recipebook.models.Recipe;
import com.noy.recipebook.models.RecipeRepository;
import com.noy.recipebook.models.User;

import java.util.ArrayList;
import java.util.List;

public class RecipeListActivity extends AppCompatActivity {

    private TextView tvListTitle, tvActiveFiltersSummary, tvEmptyRecipes;
    private ListView lvRecipes;
    private Button btnBackFromList;
    private User currentUser;
    private List<Recipe> filteredRecipes;
    private RecipeAdapter adapter;

    private String selectedCategory;
    private boolean onlyEasy;
    private boolean onlyQuick;
    private int exactStars;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_list);

        initViews();
        readIntentData();
        loadRecipes();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadRecipes();
    }

    private void initViews() {
        tvListTitle = findViewById(R.id.tvListTitle);
        tvActiveFiltersSummary = findViewById(R.id.tvActiveFiltersSummary);
        tvEmptyRecipes = findViewById(R.id.tvEmptyRecipes);
        lvRecipes = findViewById(R.id.lvRecipes);
        btnBackFromList = findViewById(R.id.btnBackFromList);

        btnBackFromList.setOnClickListener(v -> finish());
    }

    private void readIntentData() {
        currentUser = (User) getIntent().getSerializableExtra("CURRENT_USER");
        selectedCategory = getIntent().getStringExtra("CATEGORY");
        if (selectedCategory == null) selectedCategory = "הכל";

        onlyEasy = getIntent().getBooleanExtra("ONLY_EASY", false);
        onlyQuick = getIntent().getBooleanExtra("ONLY_QUICK", false);
        exactStars = getIntent().getIntExtra("EXACT_STARS", 0);

        tvListTitle.setText(selectedCategory.equals("הכל") ? "כל המתכונים בספר" : selectedCategory);

        List<String> filtersDesc = new ArrayList<>();
        if (onlyEasy) filtersDesc.add("קל להכנה");
        if (onlyQuick) filtersDesc.add("מהיר להכנה");
        if (exactStars > 0) filtersDesc.add("דורג " + exactStars + " כוכבים");

        if (filtersDesc.isEmpty()) {
            tvActiveFiltersSummary.setText("מציג את כל המתכונים בקטגוריה");
        } else {
            tvActiveFiltersSummary.setText("סינון פעיל: " + String.join(" • ", filtersDesc));
        }
    }

    private void loadRecipes() {
        filteredRecipes = RecipeRepository.getInstance().filterRecipes(
                selectedCategory, onlyEasy, onlyQuick, exactStars
        );

        if (filteredRecipes.isEmpty()) {
            tvEmptyRecipes.setVisibility(View.VISIBLE);
            lvRecipes.setVisibility(View.GONE);
        } else {
            tvEmptyRecipes.setVisibility(View.GONE);
            lvRecipes.setVisibility(View.VISIBLE);
            adapter = new RecipeAdapter(this, filteredRecipes);
            lvRecipes.setAdapter(adapter);
        }

        lvRecipes.setOnItemClickListener((parent, view, position, id) -> {
            Recipe clickedRecipe = filteredRecipes.get(position);
            Toast.makeText(this, "נבחר מתכון: " + clickedRecipe.getTitle(), Toast.LENGTH_SHORT).show();
        });
    }
}