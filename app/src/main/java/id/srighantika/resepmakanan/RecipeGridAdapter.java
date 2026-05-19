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

public class RecipeGridAdapter extends RecyclerView.Adapter<RecipeGridAdapter.ViewHolder> {

    private Context context;
    private List<Recipe> recipes;

    public RecipeGridAdapter(Context context, List<Recipe> recipes) {
        this.context = context;
        this.recipes = recipes;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_recipe_grid, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Recipe recipe = recipes.get(position);

        holder.imgRecipe.setImageResource(recipe.getImageResId());

        holder.tvName.setText(recipe.getName());

        holder.tvCategory.setText(recipe.getCategory());

        holder.tvDuration.setText("⏱ " + recipe.getDuration());

        holder.tvRating.setText("★ " + recipe.getRating());

        holder.tvFav.setText(
                recipe.isFavorite() ? "❤️" : "🤍"
        );

        holder.tvFav.setOnClickListener(v -> {

            recipe.setFavorite(!recipe.isFavorite());

            holder.tvFav.setText(
                    recipe.isFavorite() ? "❤️" : "🤍"
            );
        });

        holder.itemView.setOnClickListener(v -> {

            Intent intent =
                    new Intent(context, DetailResepActivity.class);

            intent.putExtra("recipe_id", recipe.getId());

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return recipes.size();
    }

    public void updateList(List<Recipe> newList) {

        recipes.clear();

        recipes.addAll(newList);

        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgRecipe;

        TextView tvName,
                tvCategory,
                tvDuration,
                tvRating,
                tvFav;

        ViewHolder(@NonNull View itemView) {
            super(itemView);

            imgRecipe = itemView.findViewById(R.id.img_recipe);

            tvName = itemView.findViewById(R.id.tv_recipe_name);

            tvCategory = itemView.findViewById(R.id.tv_category_tag);

            tvDuration = itemView.findViewById(R.id.tv_duration);

            tvRating = itemView.findViewById(R.id.tv_rating);

            tvFav = itemView.findViewById(R.id.tv_fav_icon);
        }
    }
}
