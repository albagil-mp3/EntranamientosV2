package com.example.entreamientosv2.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.entreamientosv2.R;

public class BlankDetailFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_blank_detail, container, false);
        TextView mensaje = view.findViewById(R.id.text_blank_detail);
        mensaje.setText("Selecciona un entrenamiento");
        return view;
    }
}
