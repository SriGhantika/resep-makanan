package id.srighantika.resepmakanan;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class BerandaFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_beranda,
                container,
                false
        );

        List<Recipe> all = DataSource.getInstance().getAllRecipes();

        // FEATURED
        view.findViewById(R.id.card_featured)
                .setOnClickListener(v -> openDetail("13"));

        view.findViewById(R.id.btn_lihat_featured)
                .setOnClickListener(v -> openDetail("13"));

        // RECYCLER POPULER
        RecyclerView rv = view.findViewById(R.id.rv_populer);

        rv.setLayoutManager(
                new LinearLayoutManager(
                        getContext(),
                        LinearLayoutManager.HORIZONTAL,
                        false
                )
        );

        rv.setAdapter(
                new RecipeHorizontalAdapter(
                        getContext(),
                        all
                )
        );

        // CATEGORY CLICK
        setupCategory(view, R.id.category_kari, "Kari");
        setupCategory(view, R.id.category_nasi, "Nasi");
        setupCategory(view, R.id.category_mie, "Mie");
        setupCategory(view, R.id.category_sayur, "Sayur");
        setupCategory(view, R.id.category_ayam, "Ayam");
        setupCategory(view, R.id.category_ikan, "Ikan");
        setupCategory(view, R.id.category_daging, "Daging");
        setupCategory(view, R.id.category_kue, "Kue");

        return view;
    }

    private void openDetail(String id) {
        Intent intent = new Intent(getContext(), DetailResepActivity.class);
        intent.putExtra("recipe_id", id);
        startActivity(intent);
    }

    private void setupCategory(View view, int id, String category) {
        view.findViewById(id).setOnClickListener(v -> openCategory(category));
    }

    private void openCategory(String category) {
        Bundle bundle = new Bundle();
        bundle.putString("category", category);

        JelajahiFragment jelajahiFragment = new JelajahiFragment();
        jelajahiFragment.setArguments(bundle);

        requireActivity()
                .getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, jelajahiFragment)
                .commit();
    }
}