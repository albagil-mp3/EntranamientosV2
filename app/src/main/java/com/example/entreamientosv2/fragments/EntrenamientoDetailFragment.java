package com.example.entreamientosv2.fragments;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.entreamientosv2.R;

public class EntrenamientoDetailFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_entrenamiento_detail, container, false);
        ImageView icono = view.findViewById(R.id.icono_entrenamiento_detail);
        TextView nombre = view.findViewById(R.id.text_nombre_entrenamiento_detail);
        TextView descripcion = view.findViewById(R.id.text_descripcion_entrenamiento_detail);
        Bundle args = getArguments();
        if (args != null) {
            nombre.setText(args.getString("nombre", ""));
            descripcion.setText(args.getString("descripcion", ""));
            String iconoAsset = args.getString("iconoAsset", null);
            Bitmap bitmap = null;
            if (iconoAsset != null) {
                bitmap = getBitmapFromAsset(requireContext(), iconoAsset);
            }
            if (bitmap != null) {
                icono.setImageBitmap(bitmap);
            } else {
                icono.setImageResource(R.drawable.ic_default);
            }
        }
        return view;
    }

    private static Bitmap getBitmapFromAsset(android.content.Context context, String assetPath) {
        try (java.io.InputStream is = context.getAssets().open(assetPath)) {
            return android.graphics.BitmapFactory.decodeStream(is);
        } catch (Exception e) {
            android.util.Log.e("EntrenamientoDetailFragment", "No se pudo cargar el icono desde assets: " + assetPath, e);
            return null;
        }
    }
}
