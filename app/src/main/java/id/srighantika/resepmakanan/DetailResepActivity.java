package id.srighantika.resepmakanan;

import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import java.util.List;

public class DetailResepActivity extends AppCompatActivity {

    private TextView btnFavorite;
    private Recipe recipe;
    private LinearLayout llIngredients;
    private LinearLayout llSteps;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_resep);

        String recipeId = getIntent().getStringExtra("recipe_id");

        recipe = DataSource.getInstance().findById(recipeId);

        if (recipe == null) {
            Toast.makeText(this, "Resep tidak ditemukan", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        ImageView imgRecipe = findViewById(R.id.img_detail_recipe);

        TextView tvName = findViewById(R.id.tv_detail_name);
        TextView tvDesc = findViewById(R.id.tv_detail_desc);
        TextView tvCategory = findViewById(R.id.tv_category_badge);
        TextView tvDiff = findViewById(R.id.tv_difficulty_badge);
        TextView tvDuration = findViewById(R.id.tv_stat_duration);
        TextView tvServing = findViewById(R.id.tv_stat_serving);
        TextView tvCalories = findViewById(R.id.tv_stat_calories);
        TextView tvRating = findViewById(R.id.tv_stat_rating);

        btnFavorite = findViewById(R.id.btn_favorite);
        llIngredients = findViewById(R.id.ll_ingredients);
        llSteps = findViewById(R.id.ll_steps);

        imgRecipe.setImageResource(recipe.getImageRes());

        tvName.setText(recipe.getName());
        tvDesc.setText(recipe.getDescription());
        tvCategory.setText(recipe.getCategory());
        tvDiff.setText(recipe.getDifficulty());
        tvDuration.setText(recipe.getDuration());
        tvServing.setText(recipe.getServings());
        tvCalories.setText(recipe.getCalories());
        tvRating.setText(String.valueOf(recipe.getRating()));

        updateFavButton();

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

        btnFavorite.setOnClickListener(v -> {
            DataSource.getInstance().toggleFavorite(recipe.getId());
            updateFavButton();

            String message;

            if (recipe.isFavorite()) {
                message = "Ditambahkan ke favorit ❤️";
            } else {
                message = "Dihapus dari favorit";
            }

            Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
        });

        buildIngredients(recipe.getIngredients());
        buildSteps(recipe.getSteps());
    }

    private void updateFavButton() {
        if (recipe.isFavorite()) {
            btnFavorite.setText("❤️");
        } else {
            btnFavorite.setText("🤍");
        }
    }

    private void buildIngredients(List<String> ingredients) {
        llIngredients.removeAllViews();

        if (ingredients == null || ingredients.isEmpty()) {
            TextView empty = createNormalText("Bahan tidak tersedia");
            empty.setTextColor(getColor(R.color.text_secondary));
            llIngredients.addView(empty);
            return;
        }

        for (int i = 0; i < ingredients.size(); i++) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(0, dpToPx(10), 0, dpToPx(10));

            TextView bullet = new TextView(this);
            bullet.setText("●");
            bullet.setTextColor(getColor(R.color.purple_primary));
            bullet.setTextSize(10);
            bullet.setGravity(Gravity.CENTER);

            LinearLayout.LayoutParams bulletParams =
                    new LinearLayout.LayoutParams(
                            dpToPx(24),
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );

            bullet.setLayoutParams(bulletParams);

            TextView tvIngredient = createNormalText(ingredients.get(i));
            tvIngredient.setTextColor(getColor(R.color.text_primary));

            LinearLayout.LayoutParams textParams =
                    new LinearLayout.LayoutParams(
                            0,
                            LinearLayout.LayoutParams.WRAP_CONTENT,
                            1
                    );

            tvIngredient.setLayoutParams(textParams);

            row.addView(bullet);
            row.addView(tvIngredient);

            llIngredients.addView(row);

            if (i < ingredients.size() - 1) {
                View divider = new View(this);

                LinearLayout.LayoutParams dividerParams =
                        new LinearLayout.LayoutParams(
                                LinearLayout.LayoutParams.MATCH_PARENT,
                                1
                        );

                dividerParams.setMargins(dpToPx(24), 0, 0, 0);

                divider.setLayoutParams(dividerParams);
                divider.setBackgroundColor(getColor(R.color.divider));

                llIngredients.addView(divider);
            }
        }
    }

    private void buildSteps(List<String> steps) {
        llSteps.removeAllViews();

        if (steps == null || steps.isEmpty()) {
            TextView empty = createNormalText("Langkah tidak tersedia");
            empty.setTextColor(getColor(R.color.text_secondary));
            llSteps.addView(empty);
            return;
        }

        for (int i = 0; i < steps.size(); i++) {
            CardView card = new CardView(this);

            LinearLayout.LayoutParams cardParams =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );

            cardParams.setMargins(0, 0, 0, dpToPx(12));

            card.setLayoutParams(cardParams);
            card.setRadius(dpToPx(16));
            card.setCardElevation(dpToPx(2));
            card.setUseCompatPadding(true);
            card.setCardBackgroundColor(getColor(R.color.card_bg));

            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.TOP);
            row.setPadding(
                    dpToPx(14),
                    dpToPx(14),
                    dpToPx(14),
                    dpToPx(14)
            );
            row.setBackgroundColor(getColor(R.color.card_bg));

            TextView badge = new TextView(this);
            badge.setText(String.valueOf(i + 1));
            badge.setTextColor(getColor(R.color.white));
            badge.setTextSize(13);
            badge.setTypeface(null, Typeface.BOLD);
            badge.setGravity(Gravity.CENTER);
            badge.setBackground(createCircleBadge(R.color.purple_primary));

            LinearLayout.LayoutParams badgeParams =
                    new LinearLayout.LayoutParams(
                            dpToPx(32),
                            dpToPx(32)
                    );

            badge.setLayoutParams(badgeParams);

            TextView tvStep = createNormalText(steps.get(i));
            tvStep.setTextColor(getColor(R.color.text_primary));
            tvStep.setTextSize(13.5f);
            tvStep.setLineSpacing(dpToPx(3), 1f);

            LinearLayout.LayoutParams stepParams =
                    new LinearLayout.LayoutParams(
                            0,
                            LinearLayout.LayoutParams.WRAP_CONTENT,
                            1
                    );

            stepParams.setMargins(dpToPx(12), 0, 0, 0);
            tvStep.setLayoutParams(stepParams);

            row.addView(badge);
            row.addView(tvStep);

            card.addView(row);
            llSteps.addView(card);
        }
    }

    private TextView createNormalText(String text) {
        TextView textView = new TextView(this);
        textView.setText(text);
        textView.setTextSize(14);
        return textView;
    }

    private GradientDrawable createCircleBadge(int colorResId) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setShape(GradientDrawable.OVAL);
        drawable.setColor(getColor(colorResId));
        return drawable;
    }

    private int dpToPx(int dp) {
        return Math.round(
                dp * getResources().getDisplayMetrics().density
        );
    }
}