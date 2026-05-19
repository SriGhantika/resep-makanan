package id.srighantika.resepmakanan;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DataSource {

    private static DataSource instance;
    private List<Recipe> recipes;

    private DataSource() {
        recipes = buildRecipes();
    }

    public static DataSource getInstance() {
        if (instance == null) {
            instance = new DataSource();
        }
        return instance;
    }

    public List<Recipe> getAllRecipes() {
        return recipes;
    }

    public List<Recipe> getFavorites() {
        List<Recipe> favs = new ArrayList<>();

        for (Recipe r : recipes) {
            if (r.isFavorite()) {
                favs.add(r);
            }
        }

        return favs;
    }

    public Recipe findById(String id) {
        for (Recipe r : recipes) {
            if (r.getId().equals(id)) {
                return r;
            }
        }

        return null;
    }

    public void toggleFavorite(String id) {
        Recipe r = findById(id);

        if (r != null) {
            r.setFavorite(!r.isFavorite());
        }
    }

    public List<Recipe> getRecipesByCategory(String category) {
        List<Recipe> filtered = new ArrayList<>();

        for (Recipe r : recipes) {
            if (r.getCategory().equalsIgnoreCase(category)) {
                filtered.add(r);
            }
        }

        return filtered;
    }

    private List<Recipe> buildRecipes() {

        List<Recipe> list = new ArrayList<>();

        // ================= KARI =================

        Recipe kariAyam = new Recipe(
                "1",
                "Kari Ayam",
                "Kari",
                "45 mnt",
                4.8f,
                R.drawable.kari_ayam,
                "#C68642"
        );

        kariAyam.setDescription("Kari ayam dengan kuah santan gurih dan bumbu rempah yang harum.");
        kariAyam.setServings("4 Porsi");
        kariAyam.setDifficulty("Sedang");
        kariAyam.setCalories("390 kkal");
        kariAyam.setIngredients(Arrays.asList(
                "500 gram ayam",
                "500 ml santan",
                "Bawang merah",
                "Bawang putih",
                "Kunyit",
                "Jahe",
                "Serai",
                "Daun jeruk"
        ));
        kariAyam.setSteps(Arrays.asList(
                "Haluskan bumbu.",
                "Tumis bumbu sampai harum.",
                "Masukkan ayam.",
                "Tambahkan santan.",
                "Masak sampai ayam matang."
        ));
        list.add(kariAyam);

        Recipe kariDaging = new Recipe(
                "2",
                "Kari Daging Sapi",
                "Kari",
                "60 mnt",
                4.7f,
                R.drawable.kari_daging,
                "#8B5E3C"
        );

        kariDaging.setDescription("Kari daging sapi dengan kuah kental dan rasa rempah yang kuat.");
        kariDaging.setServings("5 Porsi");
        kariDaging.setDifficulty("Sedang");
        kariDaging.setCalories("430 kkal");
        kariDaging.setIngredients(Arrays.asList(
                "500 gram daging sapi",
                "600 ml santan",
                "Bawang merah",
                "Bawang putih",
                "Cabai",
                "Kunyit",
                "Ketumbar",
                "Serai"
        ));
        kariDaging.setSteps(Arrays.asList(
                "Potong daging sesuai selera.",
                "Tumis bumbu halus.",
                "Masukkan daging.",
                "Tuang santan.",
                "Masak sampai empuk."
        ));
        list.add(kariDaging);

        // ================= NASI =================

        Recipe nasiGoreng = new Recipe(
                "3",
                "Nasi Goreng Spesial",
                "Nasi",
                "20 mnt",
                4.6f,
                R.drawable.nasgor,
                "#6D597A"
        );

        nasiGoreng.setDescription("Nasi goreng khas Indonesia dengan kecap manis dan bumbu sederhana.");
        nasiGoreng.setServings("2 Porsi");
        nasiGoreng.setDifficulty("Mudah");
        nasiGoreng.setCalories("380 kkal");
        nasiGoreng.setIngredients(Arrays.asList(
                "Nasi putih",
                "Telur",
                "Ayam suwir",
                "Bawang merah",
                "Bawang putih",
                "Kecap manis",
                "Garam"
        ));
        nasiGoreng.setSteps(Arrays.asList(
                "Tumis bawang sampai harum.",
                "Masukkan telur.",
                "Tambahkan nasi.",
                "Masukkan kecap dan bumbu.",
                "Aduk rata lalu sajikan."
        ));
        list.add(nasiGoreng);

        Recipe nasiUduk = new Recipe(
                "4",
                "Nasi Uduk Betawi",
                "Nasi",
                "35 mnt",
                4.7f,
                R.drawable.nasi_uduk,
                "#D4A373"
        );

        nasiUduk.setDescription("Nasi uduk gurih yang dimasak dengan santan dan daun salam.");
        nasiUduk.setServings("3 Porsi");
        nasiUduk.setDifficulty("Mudah");
        nasiUduk.setCalories("360 kkal");
        nasiUduk.setIngredients(Arrays.asList(
                "Beras",
                "Santan",
                "Daun salam",
                "Serai",
                "Garam",
                "Bawang goreng"
        ));
        nasiUduk.setSteps(Arrays.asList(
                "Cuci beras sampai bersih.",
                "Masak beras dengan santan.",
                "Tambahkan daun salam dan serai.",
                "Masak hingga matang.",
                "Sajikan dengan bawang goreng."
        ));
        list.add(nasiUduk);

        // ================= MIE =================

        Recipe mieGoreng = new Recipe(
                "5",
                "Mi Goreng Jawa",
                "Mie",
                "20 mnt",
                4.5f,
                R.drawable.mie,
                "#B56576"
        );

        mieGoreng.setDescription("Mi goreng khas Jawa dengan rasa manis gurih.");
        mieGoreng.setServings("2 Porsi");
        mieGoreng.setDifficulty("Mudah");
        mieGoreng.setCalories("350 kkal");
        mieGoreng.setIngredients(Arrays.asList(
                "Mi telur",
                "Telur",
                "Sawi",
                "Bawang merah",
                "Bawang putih",
                "Kecap manis",
                "Garam"
        ));
        mieGoreng.setSteps(Arrays.asList(
                "Rebus mi sebentar.",
                "Tumis bawang.",
                "Masukkan telur dan sawi.",
                "Tambahkan mi dan bumbu.",
                "Aduk hingga matang."
        ));
        list.add(mieGoreng);

        Recipe mieAyam = new Recipe(
                "6",
                "Mie Ayam Bakso",
                "Mie",
                "30 mnt",
                4.8f,
                R.drawable.mie_ayam,
                "#CB997E"
        );

        mieAyam.setDescription("Mie ayam dengan topping ayam kecap dan bakso yang lezat.");
        mieAyam.setServings("2 Porsi");
        mieAyam.setDifficulty("Sedang");
        mieAyam.setCalories("420 kkal");
        mieAyam.setIngredients(Arrays.asList(
                "Mi ayam",
                "Daging ayam",
                "Bakso",
                "Kecap manis",
                "Bawang putih",
                "Sawi",
                "Daun bawang"
        ));
        mieAyam.setSteps(Arrays.asList(
                "Rebus mi dan sawi.",
                "Masak ayam dengan bumbu kecap.",
                "Rebus bakso.",
                "Susun mi dalam mangkuk.",
                "Tambahkan topping ayam dan bakso."
        ));
        list.add(mieAyam);

        // ================= SAYUR =================

        Recipe gadoGado = new Recipe(
                "7",
                "Gado-Gado Jakarta",
                "Sayur",
                "30 mnt",
                4.7f,
                R.drawable.gado,
                "#A3B18A"
        );

        gadoGado.setDescription("Sayuran rebus dengan saus kacang gurih khas Indonesia.");
        gadoGado.setServings("3 Porsi");
        gadoGado.setDifficulty("Mudah");
        gadoGado.setCalories("320 kkal");
        gadoGado.setIngredients(Arrays.asList(
                "Kacang tanah",
                "Cabai",
                "Bawang putih",
                "Tahu",
                "Tempe",
                "Sayuran rebus",
                "Telur"
        ));
        gadoGado.setSteps(Arrays.asList(
                "Goreng kacang tanah.",
                "Haluskan bumbu kacang.",
                "Rebus sayuran.",
                "Susun bahan di piring.",
                "Siram dengan saus kacang."
        ));
        list.add(gadoGado);

        Recipe sayurAsem = new Recipe(
                "8",
                "Sayur Asem",
                "Sayur",
                "25 mnt",
                4.6f,
                R.drawable.sayur_asem,
                "#588157"
        );

        sayurAsem.setDescription("Sayur asem segar dengan rasa asam gurih yang cocok untuk makan siang.");
        sayurAsem.setServings("4 Porsi");
        sayurAsem.setDifficulty("Mudah");
        sayurAsem.setCalories("180 kkal");
        sayurAsem.setIngredients(Arrays.asList(
                "Kacang panjang",
                "Labu siam",
                "Jagung",
                "Melinjo",
                "Asam jawa",
                "Bawang merah",
                "Bawang putih"
        ));
        sayurAsem.setSteps(Arrays.asList(
                "Rebus air hingga mendidih.",
                "Masukkan bumbu halus.",
                "Tambahkan jagung dan sayuran.",
                "Masukkan asam jawa.",
                "Masak sampai sayuran matang."
        ));
        list.add(sayurAsem);

        // ================= AYAM =================

        Recipe sotoAyam = new Recipe(
                "9",
                "Soto Ayam Lamongan",
                "Ayam",
                "45 mnt",
                4.8f,
                R.drawable.soto,
                "#D4A373"
        );

        sotoAyam.setDescription("Soto ayam kuah kuning khas Lamongan dengan koya gurih.");
        sotoAyam.setServings("4 Porsi");
        sotoAyam.setDifficulty("Mudah");
        sotoAyam.setCalories("280 kkal");
        sotoAyam.setIngredients(Arrays.asList(
                "1 ekor ayam",
                "2 liter air",
                "Bawang merah",
                "Bawang putih",
                "Kunyit",
                "Jahe",
                "Serai",
                "Daun jeruk"
        ));
        sotoAyam.setSteps(Arrays.asList(
                "Rebus ayam hingga matang.",
                "Haluskan bumbu.",
                "Tumis bumbu.",
                "Masukkan ke kuah.",
                "Sajikan dengan koya."
        ));
        list.add(sotoAyam);

        Recipe oporAyam = new Recipe(
                "10",
                "Opor Ayam Lebaran",
                "Ayam",
                "60 mnt",
                4.9f,
                R.drawable.opor,
                "#CB997E"
        );

        oporAyam.setDescription("Opor ayam santan khas lebaran yang gurih dan creamy.");
        oporAyam.setServings("5 Porsi");
        oporAyam.setDifficulty("Sedang");
        oporAyam.setCalories("410 kkal");
        oporAyam.setIngredients(Arrays.asList(
                "Ayam",
                "Santan",
                "Bawang merah",
                "Bawang putih",
                "Kemiri",
                "Serai",
                "Daun jeruk"
        ));
        oporAyam.setSteps(Arrays.asList(
                "Haluskan bumbu.",
                "Tumis hingga harum.",
                "Masukkan ayam.",
                "Tambahkan santan.",
                "Masak hingga matang."
        ));
        list.add(oporAyam);

        // ================= IKAN =================

        Recipe ikanBakar = new Recipe(
                "11",
                "Ikan Bakar Kecap",
                "Ikan",
                "35 mnt",
                4.7f,
                R.drawable.ikan_bakar,
                "#9C6644"
        );

        ikanBakar.setDescription("Ikan bakar dengan bumbu kecap manis pedas yang meresap.");
        ikanBakar.setServings("2 Porsi");
        ikanBakar.setDifficulty("Mudah");
        ikanBakar.setCalories("300 kkal");
        ikanBakar.setIngredients(Arrays.asList(
                "2 ekor ikan",
                "Kecap manis",
                "Jeruk nipis",
                "Bawang merah",
                "Bawang putih",
                "Cabai",
                "Garam"
        ));
        ikanBakar.setSteps(Arrays.asList(
                "Bersihkan ikan.",
                "Lumuri dengan jeruk nipis dan garam.",
                "Oleskan bumbu kecap.",
                "Bakar ikan sampai matang.",
                "Sajikan selagi hangat."
        ));
        list.add(ikanBakar);

        Recipe gulaiIkan = new Recipe(
                "12",
                "Gulai Ikan",
                "Ikan",
                "45 mnt",
                4.6f,
                R.drawable.gulai_ikan,
                "#BC6C25"
        );

        gulaiIkan.setDescription("Gulai ikan dengan kuah santan kuning dan aroma rempah.");
        gulaiIkan.setServings("4 Porsi");
        gulaiIkan.setDifficulty("Sedang");
        gulaiIkan.setCalories("340 kkal");
        gulaiIkan.setIngredients(Arrays.asList(
                "Ikan",
                "Santan",
                "Bawang merah",
                "Bawang putih",
                "Kunyit",
                "Serai",
                "Daun jeruk"
        ));
        gulaiIkan.setSteps(Arrays.asList(
                "Bersihkan ikan.",
                "Haluskan bumbu.",
                "Tumis bumbu sampai harum.",
                "Masukkan santan.",
                "Masukkan ikan dan masak hingga matang."
        ));
        list.add(gulaiIkan);

        // ================= DAGING =================

        Recipe rendang = new Recipe(
                "13",
                "Rendang Daging Sapi",
                "Daging",
                "3 jam",
                4.9f,
                R.drawable.rendang,
                "#8B5E3C"
        );

        rendang.setDescription("Rendang adalah masakan khas Minangkabau dengan rempah kaya rasa dan santan gurih.");
        rendang.setServings("6 Porsi");
        rendang.setDifficulty("Sulit");
        rendang.setCalories("450 kkal");
        rendang.setIngredients(Arrays.asList(
                "1 kg daging sapi",
                "800 ml santan",
                "8 bawang merah",
                "5 bawang putih",
                "10 cabai merah",
                "Serai",
                "Daun jeruk",
                "Lengkuas"
        ));
        rendang.setSteps(Arrays.asList(
                "Haluskan semua bumbu.",
                "Tumis bumbu hingga harum.",
                "Masukkan daging.",
                "Tambahkan santan dan rempah.",
                "Masak hingga menghitam dan empuk."
        ));
        list.add(rendang);

        Recipe semurDaging = new Recipe(
                "14",
                "Semur Daging",
                "Daging",
                "75 mnt",
                4.7f,
                R.drawable.semur_daging,
                "#7F5539"
        );

        semurDaging.setDescription("Semur daging dengan kuah kecap manis dan bumbu rempah sederhana.");
        semurDaging.setServings("4 Porsi");
        semurDaging.setDifficulty("Sedang");
        semurDaging.setCalories("420 kkal");
        semurDaging.setIngredients(Arrays.asList(
                "500 gram daging sapi",
                "Kecap manis",
                "Bawang merah",
                "Bawang putih",
                "Pala",
                "Merica",
                "Garam"
        ));
        semurDaging.setSteps(Arrays.asList(
                "Rebus daging sampai agak empuk.",
                "Tumis bumbu halus.",
                "Masukkan daging.",
                "Tambahkan kecap dan air.",
                "Masak sampai kuah meresap."
        ));
        list.add(semurDaging);

        // ================= KUE =================

        Recipe kueLapis = new Recipe(
                "15",
                "Kue Lapis",
                "Kue",
                "60 mnt",
                4.6f,
                R.drawable.kue_lapis,
                "#E5989B"
        );

        kueLapis.setDescription("Kue lapis tradisional dengan tekstur kenyal dan warna berlapis.");
        kueLapis.setServings("10 Potong");
        kueLapis.setDifficulty("Sedang");
        kueLapis.setCalories("250 kkal");
        kueLapis.setIngredients(Arrays.asList(
                "Tepung beras",
                "Tepung tapioka",
                "Santan",
                "Gula pasir",
                "Garam",
                "Pewarna makanan"
        ));
        kueLapis.setSteps(Arrays.asList(
                "Campur semua bahan.",
                "Bagi adonan menjadi beberapa warna.",
                "Kukus lapisan pertama.",
                "Tambahkan lapisan berikutnya.",
                "Kukus sampai matang."
        ));
        list.add(kueLapis);

        Recipe klepon = new Recipe(
                "16",
                "Klepon",
                "Kue",
                "40 mnt",
                4.8f,
                R.drawable.klepon,
                "#6A994E"
        );

        klepon.setDescription("Klepon adalah kue tradisional berisi gula merah dengan taburan kelapa.");
        klepon.setServings("15 Butir");
        klepon.setDifficulty("Mudah");
        klepon.setCalories("210 kkal");
        klepon.setIngredients(Arrays.asList(
                "Tepung ketan",
                "Air pandan",
                "Gula merah",
                "Kelapa parut",
                "Garam"
        ));
        klepon.setSteps(Arrays.asList(
                "Campur tepung ketan dengan air pandan.",
                "Bentuk adonan bulat.",
                "Isi dengan gula merah.",
                "Rebus sampai mengapung.",
                "Baluri dengan kelapa parut."
        ));
        list.add(klepon);

        return list;
    }
}