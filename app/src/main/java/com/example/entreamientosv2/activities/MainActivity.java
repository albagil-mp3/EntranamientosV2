package com.example.entreamientosv2.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.annotation.NonNull;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.app.AlertDialog;
import android.widget.EditText;
import java.util.ArrayList;
import com.example.entreamientosv2.fragments.EntrenamientosListFragment;
import com.example.entreamientosv2.fragments.EntrenamientoDetailFragment;
import com.example.entreamientosv2.fragments.BlankDetailFragment;
import com.example.entreamientosv2.models.Entrenamiento;
import com.example.entreamientosv2.repository.EntrenamientoRepository;
import com.example.entreamientosv2.R;

public class MainActivity extends AppCompatActivity implements EntrenamientosListFragment.OnEntrenamientoSelectedListener {
    private Entrenamiento entrenamientoSeleccionado = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EntrenamientoRepository repo = new EntrenamientoRepository(this);
        repo.inicializarEntrenamientosDefault();
        ArrayList<Entrenamiento> entrenamientos = new ArrayList<>(repo.obtenerEntrenamientos());

        boolean isLandscape = getResources().getConfiguration().orientation == android.content.res.Configuration.ORIENTATION_LANDSCAPE;

        // Restaurar entrenamiento seleccionado si existe
        if (savedInstanceState != null) {
            String nombre = savedInstanceState.getString("entrenamiento_nombre");
            String descripcion = savedInstanceState.getString("entrenamiento_descripcion");
            String iconoAsset = savedInstanceState.getString("entrenamiento_iconoAsset");
            if (nombre != null && descripcion != null && iconoAsset != null) {
                entrenamientoSeleccionado = new Entrenamiento(nombre, descripcion, iconoAsset);
            }
        }

        if (isLandscape) {
            getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_list_container, new EntrenamientosListFragment())
                .commit();
            if (entrenamientoSeleccionado != null) {
                Bundle args = new Bundle();
                args.putString("nombre", entrenamientoSeleccionado.getNombre());
                args.putString("descripcion", entrenamientoSeleccionado.getDescripcion());
                args.putString("iconoAsset", entrenamientoSeleccionado.getIconoAsset());
                EntrenamientoDetailFragment detailFragment = new EntrenamientoDetailFragment();
                detailFragment.setArguments(args);
                getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_detail_container, detailFragment)
                    .commit();
            } else {
                getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_detail_container, new BlankDetailFragment())
                    .commit();
            }
        } else {
            // Portrait: SIEMPRE mostrar el fragmento de lista al iniciar
            getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, new EntrenamientosListFragment())
                .commit();
            // Si hay entrenamiento seleccionado, mostrar el fragmento de detalle encima de la lista
            if (entrenamientoSeleccionado != null) {
                Bundle args = new Bundle();
                args.putString("nombre", entrenamientoSeleccionado.getNombre());
                args.putString("descripcion", entrenamientoSeleccionado.getDescripcion());
                args.putString("iconoAsset", entrenamientoSeleccionado.getIconoAsset());
                EntrenamientoDetailFragment detailFragment = new EntrenamientoDetailFragment();
                detailFragment.setArguments(args);
                getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, detailFragment)
                    .addToBackStack(null)
                    .commit();
            }
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        if (entrenamientoSeleccionado != null) {
            outState.putString("entrenamiento_nombre", entrenamientoSeleccionado.getNombre());
            outState.putString("entrenamiento_descripcion", entrenamientoSeleccionado.getDescripcion());
            outState.putString("entrenamiento_iconoAsset", entrenamientoSeleccionado.getIconoAsset());
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_agregar) {
            // Mostrar un diálogo con dos EditText para nombre y descripción
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Nuevo entrenamiento");

            // Crear un layout vertical para los EditText
            android.widget.LinearLayout layout = new android.widget.LinearLayout(this);
            layout.setOrientation(android.widget.LinearLayout.VERTICAL);
            int padding = (int) (16 * getResources().getDisplayMetrics().density);
            layout.setPadding(padding, padding, padding, padding);

            // EditText para el nombre
            final EditText inputNombre = new EditText(this);
            inputNombre.setHint("Nombre del entrenamiento");
            layout.addView(inputNombre);

            // EditText para la descripción
            final EditText inputDescripcion = new EditText(this);
            inputDescripcion.setHint("Descripción");
            layout.addView(inputDescripcion);

            builder.setView(layout);

            builder.setPositiveButton("Aceptar", (dialog, which) -> {
                String nombre = inputNombre.getText().toString();
                String descripcion = inputDescripcion.getText().toString();
                Entrenamiento nuevo = new Entrenamiento(nombre, descripcion, "entrenamiento_icons/default.png");

                // Guardar el entrenamiento en el repositorio
                EntrenamientoRepository repo = new EntrenamientoRepository(this);
                repo.agregarEntrenamiento(nuevo);

                // Actualizar el fragmento con el nuevo entrenamiento
                EntrenamientosListFragment fragment = (EntrenamientosListFragment) getSupportFragmentManager().findFragmentById(R.id.fragment_container);
                if (fragment != null) {
                    fragment.agregarEntrenamiento(nuevo);
                }
            });
            builder.setNegativeButton("Cancelar", (dialog, which) -> dialog.cancel());
            builder.show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onEntrenamientoSelected(Entrenamiento entrenamiento) {
        entrenamientoSeleccionado = entrenamiento;
        Bundle args = new Bundle();
        args.putString("nombre", entrenamiento.getNombre());
        args.putString("descripcion", entrenamiento.getDescripcion());
        args.putString("iconoAsset", entrenamiento.getIconoAsset());
        EntrenamientoDetailFragment detailFragment = new EntrenamientoDetailFragment();
        detailFragment.setArguments(args);
        boolean isLandscape = getResources().getConfiguration().orientation == android.content.res.Configuration.ORIENTATION_LANDSCAPE;
        int containerId = isLandscape ? R.id.fragment_detail_container : R.id.fragment_container;
        getSupportFragmentManager()
            .beginTransaction()
            .replace(containerId, detailFragment)
            .commit();
    }
}
