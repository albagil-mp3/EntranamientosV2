package com.example.entreamientosv2.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import java.util.List;
import com.example.entreamientosv2.models.Entrenamiento;
import com.example.entreamientosv2.adapters.EntrenamientoAdapter;
import com.example.entreamientosv2.repository.EntrenamientoRepository;
import com.example.entreamientosv2.R;

public class EntrenamientosListFragment extends Fragment {
    private List<Entrenamiento> entrenamientos;
    private EntrenamientoAdapter adapter;

    public interface OnEntrenamientoSelectedListener {
        void onEntrenamientoSelected(Entrenamiento entrenamiento);
    }

    private OnEntrenamientoSelectedListener listener;

    @Override
    public void onAttach(@NonNull android.content.Context context) {
        super.onAttach(context);
        if (context instanceof OnEntrenamientoSelectedListener) {
            listener = (OnEntrenamientoSelectedListener) context;
        }
    }

    public EntrenamientosListFragment() {
        // Constructor vacío requerido
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_entrenamientos_list, container, false);
        EntrenamientoRepository repo = new EntrenamientoRepository(requireContext());
        entrenamientos = repo.obtenerEntrenamientos();
        ListView listView = view.findViewById(R.id.listview_entrenamientos);
        adapter = new EntrenamientoAdapter(requireContext(), entrenamientos);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, v, position, id) -> {
            Entrenamiento entrenamiento = adapter.getItem(position);
            if (listener != null) {
                listener.onEntrenamientoSelected(entrenamiento);
            }
            // El fragmento de lista ya no gestiona el fragmento de detalle
        });

        return view;
    }

    public void agregarEntrenamiento(Entrenamiento entrenamiento) {
        if (entrenamientos != null && adapter != null) {
            entrenamientos.add(entrenamiento);
            adapter.notifyDataSetChanged();
        }
    }
}
