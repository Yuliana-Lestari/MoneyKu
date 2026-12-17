package com.yuliana.moneyku;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ProfilFragment extends Fragment {

    private ImageView imgFotoProfil;
    private TextView tvNamaProfil;
    private SharedPreferences preferences;

    private ActivityResultLauncher<String> pilihFoto;

    private String username = "Pengguna";

    public ProfilFragment() {
        // Konstruktor kosong
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        pilihFoto = registerForActivityResult(
                new ActivityResultContracts.GetContent(),
                uri -> {
                    if (uri != null && isAdded()) {
                        simpanFoto(uri);
                    }
                }
        );
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_profil,
                container,
                false
        );

        // Menghubungkan komponen XML
        imgFotoProfil = view.findViewById(R.id.imgFotoProfil);
        tvNamaProfil = view.findViewById(R.id.tvNamaProfil);

        TextView tvStatusProfil =
                view.findViewById(R.id.tvStatusProfil);

        TextView tvUsernameProfil =
                view.findViewById(R.id.tvUsernameProfil);

        TextView tvJenisAkun =
                view.findViewById(R.id.tvJenisAkun);

        TextView tvHakAkses =
                view.findViewById(R.id.tvHakAkses);

        Button btnUploadFoto =
                view.findViewById(R.id.btnUploadFoto);

        Button btnEditNama =
                view.findViewById(R.id.btnEditNama);

        // SharedPreferences
        preferences = requireActivity().getSharedPreferences(
                "ProfilMoneyKu",
                Context.MODE_PRIVATE
        );

        // Mengambil data akun dari Intent
        Intent intent = requireActivity().getIntent();

        String usernameIntent =
                intent.getStringExtra("USERNAME");

        String status =
                intent.getStringExtra("STATUS");

        if (usernameIntent != null && !usernameIntent.trim().isEmpty()) {
            username = usernameIntent;
        }

        if (status == null || status.trim().isEmpty()) {
            status = "User";
        }

        // Menampilkan nama profil
        String namaTersimpan = preferences.getString(
                "nama_" + username,
                username
        );

        tvNamaProfil.setText(namaTersimpan);

        // Menampilkan informasi akun
        tvStatusProfil.setText("Akun " + status);
        tvUsernameProfil.setText(username);
        tvJenisAkun.setText(status);

        // Menampilkan hak akses
        if (status.equalsIgnoreCase("Admin")) {

            tvHakAkses.setText(
                    "Mengelola transaksi dan melihat informasi keuangan."
            );

        } else {

            tvHakAkses.setText(
                    "Melihat ringkasan keuangan dan statistik."
            );
        }

        // Memuat foto profil
        muatFotoProfil();

        // Tombol upload foto
        btnUploadFoto.setOnClickListener(v -> {
            pilihFoto.launch("image/*");
        });

        // Tombol edit nama
        btnEditNama.setOnClickListener(v -> {
            tampilkanDialogEditNama();
        });

        return view;
    }

    // Memuat foto profil dari SharedPreferences
    private void muatFotoProfil() {

        String fotoTersimpan = preferences.getString(
                "foto_" + username,
                ""
        );

        if (!fotoTersimpan.isEmpty()) {

            try {
                imgFotoProfil.setImageURI(
                        Uri.parse(fotoTersimpan)
                );

            } catch (Exception e) {

                imgFotoProfil.setImageResource(
                        R.drawable.bg_foto_profil
                );
            }

        } else {

            imgFotoProfil.setImageResource(
                    R.drawable.bg_foto_profil
            );
        }
    }

    // Menyimpan foto profil
    private void simpanFoto(Uri uri) {

        if (!isAdded() || preferences == null) {
            return;
        }

        try {

            preferences.edit()
                    .putString(
                            "foto_" + username,
                            uri.toString()
                    )
                    .apply();

            imgFotoProfil.setImageURI(uri);

            Toast.makeText(
                    requireContext(),
                    "Foto profil berhasil diperbarui",
                    Toast.LENGTH_SHORT
            ).show();

        } catch (Exception e) {

            Toast.makeText(
                    requireContext(),
                    "Gagal menyimpan foto profil",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    // Dialog untuk mengedit nama profil
    private void tampilkanDialogEditNama() {

        EditText inputNama = new EditText(requireContext());

        inputNama.setHint("Masukkan nama baru");

        inputNama.setInputType(
                InputType.TYPE_CLASS_TEXT |
                        InputType.TYPE_TEXT_FLAG_CAP_WORDS
        );

        inputNama.setText(
                tvNamaProfil.getText().toString()
        );

        new AlertDialog.Builder(requireContext())

                .setTitle("Edit Nama Profil")

                .setView(inputNama)

                .setPositiveButton("Simpan", (dialog, which) -> {

                    String namaBaru = inputNama
                            .getText()
                            .toString()
                            .trim();

                    if (namaBaru.isEmpty()) {

                        Toast.makeText(
                                requireContext(),
                                "Nama tidak boleh kosong",
                                Toast.LENGTH_SHORT
                        ).show();

                        return;
                    }

                    // Menyimpan nama baru
                    preferences.edit()
                            .putString(
                                    "nama_" + username,
                                    namaBaru
                            )
                            .apply();

                    // Memperbarui tampilan nama
                    tvNamaProfil.setText(namaBaru);

                    Toast.makeText(
                            requireContext(),
                            "Nama profil berhasil diperbarui",
                            Toast.LENGTH_SHORT
                    ).show();
                })

                .setNegativeButton("Batal", null)

                .show();
    }
}
