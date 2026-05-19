package id.srighantika.resepmakanan;

import android.os.Bundle;
import android.view.*;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import id.srighantika.resepmakanan.R;
import id.srighantika.resepmakanan.RecipeGridAdapter;
import id.srighantika.resepmakanan.DataSource;
import id.srighantika.resepmakanan.Recipe;
import java.util.List;

public class SimpanFragment extends Fragment {

    private RecipeGridAdapter adapter;
    private TextView tvCount;
    private View emptyState;
    private RecyclerView rv;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_simpan, container, false);

        tvCount    = view.findViewById(R.id.tv_fav_count);
        emptyState = view.findViewById(R.id.empty_state);
        rv         = view.findViewById(R.id.rv_favorit);

        rv.setLayoutManager(new GridLayoutManager(getContext(), 2));

        loadFavorites(); // muat pertama kali

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadFavorites(); // ✅ refresh setiap kali tab ini dibuka
    }

    private void loadFavorites() {
        // ✅ Ambil dari singleton — status favorit terkini
        List<Recipe> favs = DataSource.getInstance().getFavorites();

        tvCount.setText(favs.size() + " resep tersimpan");

        if (favs.isEmpty()) {
            emptyState.setVisibility(View.VISIBLE);
            rv.setVisibility(View.GONE);
        } else {
            emptyState.setVisibility(View.GONE);
            rv.setVisibility(View.VISIBLE);

            if (adapter == null) {
                adapter = new RecipeGridAdapter(getContext(), favs);
                rv.setAdapter(adapter);
            } else {
                adapter.updateList(favs); // ✅ update data tanpa buat adapter baru
            }
        }
    }
}