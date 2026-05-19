package id.srighantika.resepmakanan;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class RecipeHorizontalAdapter extends RecyclerView.Adapter<RecipeHorizontalAdapter.ViewHolder> {

    private final Context context;
    private final List<Recipe> recipes;

    public RecipeHorizontalAdapter(Context context, List<Recipe> recipes) {
        this.context = context;
        this.recipes = recipes;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_recipe_horizontal, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Recipe recipe = recipes.get(position);

        // IMAGE
        holder.imgRecipe.setImageResource(recipe.getImageResId());

        // TEXT
        holder.tvName.setText(recipe.getName());

        holder.tvDuration.setText(
                "⏱ " + recipe.getDuration()
        );

        holder.tvRating.setText(
                "★ " + recipe.getRating()
        );

        // CLICK
        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(context, DetailResepActivity.class);

            intent.putExtra("recipe_id", recipe.getId());

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return recipes.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgRecipe;

        TextView tvName, tvDuration, tvRating;

        public ViewHolder(@NonNull View v) {
            super(v);

            imgRecipe = v.findViewById(R.id.img_recipe);

            tvName = v.findViewById(R.id.tv_recipe_name);
            tvDuration = v.findViewById(R.id.tv_duration);
            tvRating = v.findViewById(R.id.tv_rating);
        }
    }
}