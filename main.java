static void mostrarEstadisticas(String[] integrantes) {
    System.out.println("=== Estadísticas del equipo ===");
    System.out.println("Número de integrantes: " + integrantes.length);

    String masLargo = "";
    for (String nombre : integrantes) {
        if (nombre.length() > masLargo.length()) {
            masLargo = nombre;
        }
    }
    System.out.println("Nombre más largo: " + masLargo);
}
