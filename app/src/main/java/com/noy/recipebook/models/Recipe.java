package com.noy.recipebook.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Recipe implements Serializable {

    // 1. תכונות (Attributes)
    private String id;
    private String title;
    private String category;
    private int imageResourceId; // מזהה תמונה מתוך תיקיית drawable
    private List<String> ingredients; // רשימת מצרכים וכמויות
    private String instructions; // הוראות הכנה מפורטות

    // תכונות עבור רגישויות והעדפות תזונתיות
    private boolean isGlutenFree;
    private boolean isLactoseFree;
    private boolean isVegan;
    private boolean isVegetarian;

    // תכונות לניהול תצוגה, מועדפים וסינון
    private boolean isFavorite;
    private boolean isPopular;
    private int prepTimeMinutes; // זמן הכנה בדקות (לסינון "מהיר להכנה")
    private String difficulty;   // רמת קושי: "קל", "בינוני", "מורכב"

    // תכונות לדירוג בכוכבים ותגובות משתמשים
    private double averageRating;
    private int ratingCount;
    private List<Comment> comments;

    // 2. בנאי ריק
    public Recipe() {
        this.ingredients = new ArrayList<>();
        this.comments = new ArrayList<>();
    }

    // 3. בנאי מלא ליצירת מתכון חדש
    public Recipe(String id, String title, String category, int imageResourceId,
                  List<String> ingredients, String instructions,
                  boolean isGlutenFree, boolean isLactoseFree,
                  boolean isVegan, boolean isVegetarian, boolean isPopular,
                  int prepTimeMinutes, String difficulty,
                  double averageRating, int ratingCount) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.imageResourceId = imageResourceId;
        this.ingredients = (ingredients != null) ? ingredients : new ArrayList<>();
        this.instructions = instructions;
        this.isGlutenFree = isGlutenFree;
        this.isLactoseFree = isLactoseFree;
        this.isVegan = isVegan;
        this.isVegetarian = isVegetarian;
        this.isPopular = isPopular;
        this.isFavorite = false;
        this.prepTimeMinutes = prepTimeMinutes;
        this.difficulty = difficulty;
        this.averageRating = averageRating;
        this.ratingCount = ratingCount;
        this.comments = new ArrayList<>();
    }

    // פעולה להוספת דירוג כוכבים חדש ועדכון הממוצע
    public void addRating(int newStars) {
        double totalScore = (this.averageRating * this.ratingCount) + newStars;
        this.ratingCount++;
        this.averageRating = Math.round((totalScore / this.ratingCount) * 10.0) / 10.0;
    }

    // פעולה להוספת תגובה חדשה לראש הרשימה
    public void addComment(Comment comment) {
        if (this.comments == null) {
            this.comments = new ArrayList<>();
        }
        this.comments.add(0, comment);
    }

    // 4. פעולות אחזור ועדכון (Getters & Setters)
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public int getImageResourceId() { return imageResourceId; }
    public void setImageResourceId(int imageResourceId) { this.imageResourceId = imageResourceId; }

    public List<String> getIngredients() { return ingredients; }
    public void setIngredients(List<String> ingredients) { this.ingredients = ingredients; }

    public String getInstructions() { return instructions; }
    public void setInstructions(String instructions) { this.instructions = instructions; }

    public boolean isGlutenFree() { return isGlutenFree; }
    public void setGlutenFree(boolean glutenFree) { this.isGlutenFree = glutenFree; }

    public boolean isLactoseFree() { return isLactoseFree; }
    public void setLactoseFree(boolean lactoseFree) { this.isLactoseFree = lactoseFree; }

    public boolean isVegan() { return isVegan; }
    public void setVegan(boolean vegan) { this.isVegan = vegan; }

    public boolean isVegetarian() { return isVegetarian; }
    public void setVegetarian(boolean vegetarian) { this.isVegetarian = vegetarian; }

    public boolean isFavorite() { return isFavorite; }
    public void setFavorite(boolean favorite) { this.isFavorite = favorite; }

    public boolean isPopular() { return isPopular; }
    public void setPopular(boolean popular) { this.isPopular = popular; }

    public int getPrepTimeMinutes() { return prepTimeMinutes; }
    public void setPrepTimeMinutes(int prepTimeMinutes) { this.prepTimeMinutes = prepTimeMinutes; }

    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }

    public double getAverageRating() { return averageRating; }
    public void setAverageRating(double averageRating) { this.averageRating = averageRating; }

    public int getRatingCount() { return ratingCount; }
    public void setRatingCount(int ratingCount) { this.ratingCount = ratingCount; }

    public List<Comment> getComments() { return comments; }
    public void setComments(List<Comment> comments) { this.comments = comments; }

    @Override
    public String toString() {
        return "Recipe{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", category='" + category + '\'' +
                ", prepTimeMinutes=" + prepTimeMinutes +
                ", difficulty='" + difficulty + '\'' +
                ", averageRating=" + averageRating +
                '}';
    }
}

