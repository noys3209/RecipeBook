package com.noy.recipebook.models;

import com.noy.recipebook.R;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RecipeRepository {
    private static RecipeRepository instance;
    private List<Recipe> allRecipes;

    private RecipeRepository() {
        allRecipes = new ArrayList<>();
        loadSampleRecipes();
    }

    public static synchronized RecipeRepository getInstance() {
        if (instance == null) {
            instance = new RecipeRepository();
        }
        return instance;
    }

    public List<Recipe> getAllRecipes() {
        return allRecipes;
    }

    public void addRecipe(Recipe recipe) {
        allRecipes.add(0, recipe);
    }

    // סינון מתכונים לפי קטגוריה/תזונה + קריטריונים נבחרים (קל, מהיר, דירוג כוכבים)
    public List<Recipe> filterRecipes(String categoryOrDiet, boolean onlyEasy, boolean onlyQuick, int exactStars) {
        List<Recipe> result = new ArrayList<>();

        for (Recipe r : allRecipes) {
            // 1. בדיקת קטגוריה או העדפה תזונתית
            if (categoryOrDiet != null && !categoryOrDiet.equals("הכל")) {
                boolean matches = false;
                if (categoryOrDiet.equals("צמחוני") && r.isVegetarian()) matches = true;
                else if (categoryOrDiet.equals("טבעוני") && r.isVegan()) matches = true;
                else if (categoryOrDiet.equals("ללא גלוטן") && r.isGlutenFree()) matches = true;
                else if (categoryOrDiet.equals("ללא לקטוז") && r.isLactoseFree()) matches = true;
                else if (r.getCategory().equals(categoryOrDiet)) matches = true;

                if (!matches) continue;
            }

            // 2. בדיקת קל להכנה
            if (onlyEasy && !r.getDifficulty().equals("קל")) {
                continue;
            }

            // 3. בדיקת מהיר להכנה (עד 20 דקות)
            if (onlyQuick && r.getPrepTimeMinutes() > 20) {
                continue;
            }

            // 4. בדיקת דירוג כוכבים
            if (exactStars > 0 && Math.round(r.getAverageRating()) != exactStars) {
                continue;
            }

            result.add(r);
        }
        return result;
    }

    private void loadSampleRecipes() {
        Recipe r1 = new Recipe(
                "1",
                "פנקייק שיבולת שועל ובננה",
                "ארוחת בוקר",
                R.drawable.img2,
                Arrays.asList("1 בננה בשלה", "2 ביצים", "חצי כוס שיבולת שועל ללא גלוטן", "חצי כפית קינמון", "כפית סירופ מייפל"),
                "1. מועכים את הבננה בקערה.\n2. מוסיפים ביצים, שיבולת שועל וקינמון ומערבבים לבלילה אחידה.\n3. מטגנים על מחבת חמה 2 דקות מכל צד ומגישים עם מייפל.",
                true,  // ללא גלוטן
                true,  // ללא לקטוז
                false, // טבעוני
                true,  // צמחוני
                true,  // פופולרי
                15,
                "קל",
                5.0,
                12
        );
        r1.addComment(new Comment("c1", "דנה כהן", "יצא מושלם וכל כך מהיר להכנה בבוקר!", "10/12/2026", 5));

        Recipe r2 = new Recipe(
                "2",
                "פסטה ברוטב עגבניות שרי ובזיליקום",
                "ארוחת צהריים",
                R.drawable.img2,
                Arrays.asList("חבילת פסטה", "סלסלת עגבניות שרי חצויות", "3 שיני שום פרוסות", "שמן זית, מלח, פלפל ועלי בזיליקום"),
                "1. מבשלים את הפסטה לפי הוראות היצרן.\n2. מקפיצים שום ועגבניות שרי בשמן זית 8 דקות.\n3. מערבבים יחד עם הפסטה והבזיליקום.",
                false, // ללא גלוטן
                true,  // ללא לקטוז
                true,  // טבעוני
                true,  // צמחוני
                true,  // פופולרי
                20,
                "קל",
                4.8,
                9
        );
        r2.addComment(new Comment("c2", "רועי לוי", "הילדים ממש אהבו, הוספתי גם מעט צ'ילי.", "11/12/2026", 5));

        Recipe r3 = new Recipe(
                "3",
                "חלת בריוש רכה לשבת",
                "אפייה",
                R.drawable.img2,
                Arrays.asList("1 ק\"ג קמח", "2 כפות שמרים יבשים", "חצי כוס סוכר", "2 ביצים", "חצי כוס שמן", "2 כוסות מים פושרים"),
                "1. לשים את כל המרכיבים לבצק רך וגמיש במשך 10 דקות.\n2. מתפיחים כשעה.\n3. קולעים צמות, מורחים ביצה ושומשום ואופים ב-180 מעלות כ-25 דקות.",
                false, // ללא גלוטן
                true,  // ללא לקטוז
                false, // טבעוני
                true,  // צמחוני
                true,  // פופולרי
                90,
                "בינוני",
                4.9,
                21
        );

        Recipe r4 = new Recipe(
                "4",
                "מוס שוקולד טבעוני עשיר",
                "קינוחים",
                R.drawable.img2,
                Arrays.asList("200 גרם שוקולד מריר איכותי", "פחית קרם קוקוס קר", "2 כפות סירופ מייפל"),
                "1. ממיסים את השוקולד המריר.\n2. מקציפים את החלק הסמיך של קרם הקוקוס.\n3. מקפלים בעדינות את השוקולד לקצפת ומקררים שעתיים.",
                true,  // ללא גלוטן
                true,  // ללא לקטוז
                true,  // טבעוני
                true,  // צמחוני
                false, // פופולרי
                15,
                "קל",
                4.2,
                7
        );

        Recipe r5 = new Recipe(
                "5",
                "סלט קינואה, בטטה וטחינה גולמית",
                "ארוחת ערב",
                R.drawable.img2,
                Arrays.asList("כוס קינואה מבושלת", "1 בטטה אפויה בקוביות", "חופן חמוציות ואגוזי מלך", "פטרוזיליה קצוצה", "מיץ לימון, שמן זית וטחינה"),
                "1. אופים את קוביות הבטטה 20 דקות.\n2. מערבבים בקערה גדולה את הקינואה, הבטטה והירוקים.\n3. מתבלים בלימון, שמן זית ומזלפים טחינה מעל.",
                true,  // ללא גלוטן
                true,  // ללא לקטוז
                true,  // טבעוני
                true,  // צמחוני
                false, // פופולרי
                30,
                "קל",
                3.9,
                5
        );

        allRecipes.add(r1);
        allRecipes.add(r2);
        allRecipes.add(r3);
        allRecipes.add(r4);
        allRecipes.add(r5);
    }
}