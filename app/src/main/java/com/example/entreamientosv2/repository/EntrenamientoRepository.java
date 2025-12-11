package com.example.entreamientosv2.repository;

import android.content.Context;
import com.example.entreamientosv2.models.Entrenamiento;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

public class EntrenamientoRepository {
    private final Context context;
    private final String fileName = "entrenamientos.txt";

    public EntrenamientoRepository(Context context) {
        this.context = context;
    }

    public List<Entrenamiento> obtenerEntrenamientos() {
        List<Entrenamiento> entrenamientos = new ArrayList<>();
        File file = context.getFileStreamPath(fileName);
        if (!file.exists()) return entrenamientos;

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(context.openFileInput(fileName)))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] partes = line.split(";");
                if (partes.length == 3) {
                    String nombre = partes[0];
                    String descripcion = partes[1];
                    String icono = partes[2];
                    entrenamientos.add(new Entrenamiento(nombre, descripcion, icono));
                }
            }
        } catch (IOException e) {
            android.util.Log.e("EntrenamientoRepository", "Error de IO", e);
        }
        return entrenamientos;
    }

    public void agregarEntrenamiento(Entrenamiento entrenamiento) {
        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(
                context.openFileOutput(fileName, Context.MODE_APPEND)))) {
            writer.write(entrenamiento.getNombre() + ";" + entrenamiento.getDescripcion() + ";" + entrenamiento.getIconoAsset() + "\n");
        } catch (IOException e) {
            android.util.Log.e("EntrenamientoRepository", "Error de IO", e);
        }
    }

    public void guardarEntrenamientos(List<Entrenamiento> lista) {
        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(
                context.openFileOutput(fileName, Context.MODE_PRIVATE)))) {
            for (Entrenamiento it : lista) {
                writer.write(it.getNombre() + ";" + it.getDescripcion() + ";" + it.getIconoAsset() + "\n");
            }
        } catch (IOException e) {
            android.util.Log.e("EntrenamientoRepository", "Error de IO", e);
        }
    }

    public void inicializarEntrenamientosDefault() {
        File file = context.getFileStreamPath(fileName);
        android.util.Log.d("EntrenamientoRepository", "Verificando existencia de archivo: " + file.getAbsolutePath());
        if (!file.exists()) {
            android.util.Log.d("EntrenamientoRepository", "Archivo no existe. Creando entrenamientos default...");
            List<Entrenamiento> defaults = new ArrayList<>();
            defaults.add(new Entrenamiento("Correr", "Entrenamiento de carrera continua", "entrenamiento_icons/correr.jpg"));
            defaults.add(new Entrenamiento("Estiramientos", "Rutina de estiramientos básicos", "entrenamiento_icons/estiramientos.jpg"));
            defaults.add(new Entrenamiento("Pesas", "Ejercicios con pesas para fuerza", "entrenamiento_icons/pesas.jpeg"));
            defaults.add(new Entrenamiento("Yoga", "Secuencia de posturas de yoga", "entrenamiento_icons/yoga.jpg"));
            for (Entrenamiento e : defaults) {
                android.util.Log.d("EntrenamientoRepository", "Entrenamiento default: " + e.getNombre() + ", icono: " + e.getIconoAsset());
            }
            guardarEntrenamientos(defaults);
            android.util.Log.d("EntrenamientoRepository", "Entrenamientos default guardados en: " + file.getAbsolutePath());
        } else {
            android.util.Log.d("EntrenamientoRepository", "Archivo ya existe. No se crean entrenamientos default.");
        }
    }

}
