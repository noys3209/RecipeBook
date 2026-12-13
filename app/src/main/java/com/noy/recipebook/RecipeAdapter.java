package com.noy.recipebook;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.noy.recipebook.models.Recipe;

import java.util.ArrayList;
import java.util.List;

public class RecipeAdapter extends ArrayAdapter<Recipe> {

    public RecipeAdapter(@NonNull Context context, @NonNull List<Recipe> recipes) {
        super(context, 0, recipes);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_recipe, parent, false);
        }

        Recipe recipe = getItem(position);
        if (recipe != null) {
            ImageView ivImage = convertView.findViewById(R.id.ivRecipeItemImage);
            TextView tvTitle = convertView.findViewById(R.id.tvRecipeItemTitle);
            TextView tvTags = convertView.findViewById(R.id.tvRecipeItemTags);
            TextView tvTimeAndDiff = convertView.findViewById(R.id.tvRecipeItemTimeAndDiff);
            TextView tvRating = convertView.findViewById(R.id.tvRecipeItemRating);

            ivImage.setImageResource(recipe.getImageResourceId());
            tvTitle.setText(recipe.getTitle());

            List<String> tags = new ArrayList<>();
            tags.add(recipe.getCategory());
            if (recipe.isVegetarian()) tags.add("צמחוני");
            if (recipe.isVegan()) tags.add("טבעוני");
            if (recipe.isGlutenFree()) tags.add("ללא גלוטן");
            tvTags.setText(String.join(" • ", tags));

            tvTimeAndDiff.setText("⏱ " + recipe.getPrepTimeMinutes() + " דק' • " + recipe.getDifficulty());
            tvRating.setText("⭐ " + recipe.getAverageRating() + " (" + recipe.getRatingCount() + ")");
        }

        return convertView;
    }
}