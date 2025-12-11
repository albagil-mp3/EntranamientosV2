package com.example.entreamientosv2.adapters;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import com.example.entreamientosv2.models.Entrenamiento;
import com.example.entreamientosv2.R;

public class EntrenamientoAdapter extends ArrayAdapter<Entrenamiento> {

    public EntrenamientoAdapter(@NonNull Context context, @NonNull List<Entrenamiento> objects) {
        super(context, 0, objects);
    }

    static class ViewHolder {
        ImageView icono;
        TextView nombre;
        TextView descripcion;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_entrenamiento, parent, false);
            holder = new ViewHolder();
            holder.icono = convertView.findViewById(R.id.icono_entrenamiento);
            holder.nombre = convertView.findViewById(R.id.text_nombre_entrenamiento);
            holder.descripcion = convertView.findViewById(R.id.text_descripcion_entrenamiento);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Entrenamiento entrenamiento = getItem(position);
        if (entrenamiento != null) {
            holder.nombre.setText(entrenamiento.getNombre() != null ? entrenamiento.getNombre() : "");
            holder.descripcion.setText(entrenamiento.getDescripcion() != null ? entrenamiento.getDescripcion() : "");
            if (entrenamiento.getIconoAsset() != null) {
                // Log detallado para depuración
                android.util.Log.d("EntrenamientoAdapter", "Intentando cargar icono: " + entrenamiento.getIconoAsset());
                Bitmap bitmap = getBitmapFromAsset(entrenamiento.getIconoAsset());
                if (bitmap != null) {
                    holder.icono.setImageBitmap(bitmap);
                    android.util.Log.d("EntrenamientoAdapter", "Icono cargado correctamente: " + entrenamiento.getIconoAsset());
                } else {
                    holder.icono.setImageResource(R.drawable.ic_default); // icono por defecto
                    android.util.Log.e("EntrenamientoAdapter", "No se pudo cargar el icono, se muestra ic_default: " + entrenamiento.getIconoAsset());
                }
            } else {
                holder.icono.setImageResource(R.drawable.ic_default);
                android.util.Log.e("EntrenamientoAdapter", "Campo iconoAsset nulo, se muestra ic_default");
            }
        }
        return convertView;
    }

    private Bitmap getBitmapFromAsset(String assetPath) {
        AssetManager assetManager = getContext().getAssets();
        try (InputStream is = assetManager.open(assetPath)) {
            return BitmapFactory.decodeStream(is);
        } catch (IOException e) {
            android.util.Log.e("EntrenamientoAdapter", "No se encontró el icono en assets: " + assetPath, e);
            return null;
        }
    }
}
