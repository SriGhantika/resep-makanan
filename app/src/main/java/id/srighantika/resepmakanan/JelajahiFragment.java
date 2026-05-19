package id.srighantika.resepmakanan;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

public class JelajahiFragment extends Fragment {

    private RecipeGridAdapter adapter;
    private List<Recipe> allRecipes;

    private EditText etSearch;
    private TextView btnClear;
    private TabLayout tabLayout;

    private String selectedCategory = "Semua";
    private String currentQuery = "";

    private final String[] categoryNames = {
            "Semua",
            "Kari",
            "Nasi",
            "Mie",
            "Sayur",
            "Ayam",
            "Ikan",
            "Daging",
            "Kue"
    };

    private final String[] tabTitles = {
            "🍽 Semua",
            "🍛 Kari",
            "🍚 Nasi",
            "🍜 Mie",
            "🥗 Sayur",
            "🍗 Ayam",
            "🐟 Ikan",
            "🍖 Daging",
            "🍰 Kue"
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_jelajahi, container, false);

        allRecipes = DataSource.getInstance().getAllRecipes();

        RecyclerView rv = view.findViewById(R.id.rv_jelajahi);
        rv.setLayoutManager(new GridLayoutManager(getContext(), 2));
        rv.setHasFixedSize(true);

        adapter = new RecipeGridAdapter(getContext(), new ArrayList<>(allRecipes));
        rv.setAdapter(adapter);

        etSearch = view.findViewById(R.id.et_search);
        btnClear = view.findViewById(R.id.btn_clear_search);
        tabLayout = view.findViewById(R.id.tab_layout);

        setupTabs();
        setupSearch();
        readCategoryFromHome();

        applyFilter();

        return view;
    }

    private void setupTabs() {
        tabLayout.removeAllTabs();

        for (String title : tabTitles) {
            tabLayout.addTab(tabLayout.newTab().setText(title));
        }

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                int position = tab.getPosition();

                if (position >= 0 && position < categoryNames.length) {
                    selectedCategory = categoryNames[position];
                } else {
                    selectedCategory = "Semua";
                }

                applyFilter();
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
            }
        });
    }

    private void setupSearch() {
        btnClear.setVisibility(View.GONE);

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                currentQuery = s.toString().trim();
                btnClear.setVisibility(currentQuery.isEmpty() ? View.GONE : View.VISIBLE);
                applyFilter();
            }
        });

        etSearch.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                hideKeyboard();
                return true;
            }
            return false;
        });

        btnClear.setOnClickListener(v -> {
            etSearch.setText("");
            etSearch.clearFocus();
            hideKeyboard();
        });
    }

    private void readCategoryFromHome() {
        if (getArguments() == null) {
            return;
        }

        String category = getArguments().getString("category");

        if (category == null || category.trim().isEmpty()) {
            return;
        }

        selectedCategory = category;

        int index = getCategoryIndex(category);

        if (index >= 0) {
            TabLayout.Tab tab = tabLayout.getTabAt(index);

            if (tab != null) {
                tab.select();
            }
        }
    }

    private int getCategoryIndex(String category) {
        for (int i = 0; i < categoryNames.length; i++) {
            if (categoryNames[i].equalsIgnoreCase(category)) {
                return i;
            }
        }

        return 0;
    }

    private void applyFilter() {
        List<Recipe> result = new ArrayList<>();

        for (Recipe recipe : allRecipes) {
            boolean matchCategory =
                    selectedCategory.equalsIgnoreCase("Semua")
                            || recipe.getCategory().equalsIgnoreCase(selectedCategory);

            boolean matchSearch =
                    currentQuery.isEmpty()
                            || recipe.getName().toLowerCase().contains(currentQuery.toLowerCase())
                            || recipe.getCategory().toLowerCase().contains(currentQuery.toLowerCase())
                            || recipe.getDuration().toLowerCase().contains(currentQuery.toLowerCase());

            if (matchCategory && matchSearch) {
                result.add(recipe);
            }
        }

        adapter.updateList(result);
    }

    private void hideKeyboard() {
        InputMethodManager imm = (InputMethodManager)
                requireContext().getSystemService(Context.INPUT_METHOD_SERVICE);

        View focused = requireActivity().getCurrentFocus();

        if (focused != null) {
            imm.hideSoftInputFromWindow(focused.getWindowToken(), 0);
        }
    }
}