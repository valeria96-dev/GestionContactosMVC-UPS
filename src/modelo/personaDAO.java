package modelo;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class personaDAO {

    private File archivo;
    private persona persona;

    public personaDAO(persona persona) {
        this.persona = persona;
        File carpeta = new File(System.getProperty("user.home"), "gestionContactos");
        if (!carpeta.exists()) {
            carpeta.mkdir();
        }
        this.archivo = new File(carpeta, "datosContactos.txt");
        prepararArchivo();
    }

    public personaDAO() {
        File carpeta = new File(System.getProperty("user.home"), "gestionContactos");
        this.archivo = new File(carpeta, "datosContactos.txt");
    }

    private void prepararArchivo() {
        if (!archivo.exists()) {
            try {
                archivo.createNewFile();
                escribirLinea("NOMBRE;TELEFONO;EMAIL;CATEGORIA;FAVORITO");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void escribirLinea(String texto) {
        try (FileWriter fw = new FileWriter(archivo.getAbsolutePath(), true);
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write(texto);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean escribirArchivo() {
        if (persona != null) {
            escribirLinea(persona.datosContacto());
            return true;
        }
        return false;
    }

    public void exportarCSV(List<persona> lista, String nombreArchivo) throws IOException {
        File rutaExportar = new File(System.getProperty("user.home") + "/Documents", nombreArchivo);
        try (PrintWriter pw = new PrintWriter(new FileWriter(rutaExportar))) {
            pw.println("Nombre,Telefono,Email,Categoria,Favorito");
            for (persona p : lista) {
                pw.println(p.toCSV());
            }
        }
    }

    public List<persona> leerArchivo() throws IOException {
        List<persona> personas = new ArrayList<>();
        if (!archivo.exists()) return personas;

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            br.readLine();
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] datos = linea.split(";");
                if (datos.length >= 5) {
                    persona p = new persona(
                        datos[0],
                        datos[1],
                        datos[2],
                        datos[3],
                        Boolean.parseBoolean(datos[4])
                    );
                    personas.add(p);
                }
            }
        }
        return personas;
    }
}
