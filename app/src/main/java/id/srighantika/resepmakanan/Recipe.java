package id.srighantika.resepmakanan;

import java.util.List;

public class Recipe {

    private String id;
    private String name;
    private String category;
    private String duration;
    private float rating;

    // IMAGE
    private int imageResId;

    // COLOR
    private String bgColor;

    // DETAIL
    private String description;
    private String servings;
    private String difficulty;
    private String calories;

    private List<String> ingredients;
    private List<String> steps;

    private boolean isFavorite;

    // CONSTRUCTOR
    public Recipe(String id,
                  String name,
                  String category,
                  String duration,
                  float rating,
                  int imageResId,
                  String bgColor) {

        this.id = id;
        this.name = name;
        this.category = category;
        this.duration = duration;
        this.rating = rating;
        this.imageResId = imageResId;
        this.bgColor = bgColor;
    }

    // =====================================================
    // GETTER
    // =====================================================

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getDuration() {
        return duration;
    }

    public float getRating() {
        return rating;
    }

    // METHOD LAMA
    public int getImageResId() {
        return imageResId;
    }

    // METHOD BARU
    public int getImageRes() {
        return imageResId;
    }

    public String getBgColor() {
        return bgColor;
    }

    public String getDescription() {
        return description;
    }

    public String getServings() {
        return servings;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public String getCalories() {
        return calories;
    }

    public List<String> getIngredients() {
        return ingredients;
    }

    public List<String> getSteps() {
        return steps;
    }

    public boolean isFavorite() {
        return isFavorite;
    }

    // =====================================================
    // SETTER
    // =====================================================

    public void setDescription(String description) {
        this.description = description;
    }

    public void setServings(String servings) {
        this.servings = servings;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public void setCalories(String calories) {
        this.calories = calories;
    }

    public void setIngredients(List<String> ingredients) {
        this.ingredients = ingredients;
    }

    public void setSteps(List<String> steps) {
        this.steps = steps;
    }

    public void setFavorite(boolean favorite) {
        isFavorite = favorite;
    }
}