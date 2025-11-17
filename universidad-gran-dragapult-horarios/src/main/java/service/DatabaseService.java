package service;

import model.*;
import java.util.*;

public class DatabaseService {
    private static DatabaseService instance;
    private List<Usuario> usuarios;
    private List<Salon> salones;
    private List<Grupo> grupos;
    private List<Horario> horarios;
    private int horarioIdCounter = 1;
    private int salonIdCounter = 1;

    private DatabaseService() {
        inicializarDatos();
    }

    public static DatabaseService getInstance() {
        if (instance == null) {
            instance = new DatabaseService();
        }
        return instance;
    }

    private void inicializarDatos() {
        // Usuario admin por defecto
        usuarios = new ArrayList<>();
        usuarios.add(new Usuario("admin", "admin123", "ADMIN"));

        // Inicializar salones (10 salones)
        salones = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            String tipo = (i <= 7) ? "Teoría" : (i <= 9) ? "Laboratorio" : "Computación";
            salones.add(new Salon(salonIdCounter++, "SALÓN " + i, 30, tipo));
        }

        // Inicializar grupos y materias
        grupos = new ArrayList<>();

        // Grupo Ingeniería de Software
        List<Materia> materiasIngSoftware = Arrays.asList(
                new Materia("Introducción a la Ingeniería", 4, "Teoría"),
                new Materia("Razonamiento Cuantitativo", 4, "Teoría"),
                new Materia("Física Mecánica", 5, "Teoría"),
                new Materia("Lectoescritura", 3, "Teoría"),
                new Materia("Fundamentos de Electrónica", 4, "Laboratorio")
        );
        grupos.add(new Grupo("Ingeniería de Software", materiasIngSoftware));

        // Grupo Medicina
        List<Materia> materiasMedicina = Arrays.asList(
                new Materia("Anatomía", 6, "Teoría"),
                new Materia("Química", 5, "Laboratorio"),
                new Materia("Primeros Auxilios", 4, "Práctica"),
                new Materia("Histología", 4, "Teoría"),
                new Materia("Psicología Médica", 3, "Teoría")
        );
        grupos.add(new Grupo("Medicina", materiasMedicina));

        // Grupo Derecho
        List<Materia> materiasDerecho = Arrays.asList(
                new Materia("Introducción al Derecho", 4, "Teoría"),
                new Materia("Derecho Civil", 5, "Teoría"),
                new Materia("Economía", 4, "Teoría"),
                new Materia("Sociología", 3, "Teoría"),
                new Materia("Teoría del derecho", 4, "Teoría")
        );
        grupos.add(new Grupo("Derecho", materiasDerecho));

        // Grupo Psicología
        List<Materia> materiasPsicologia = Arrays.asList(
                new Materia("Historia de la Psicología", 4, "Teoría"),
                new Materia("Desarrollo del Comportamiento", 4, "Teoría"),
                new Materia("Fundamentos Biológicos del Comportamiento", 5, "Teoría"),
                new Materia("Psicología de la Percepción y las Emociones", 4, "Teoría"),
                new Materia("Estadística", 4, "Teoría")
        );
        grupos.add(new Grupo("Psicología", materiasPsicologia));

        horarios = new ArrayList<>();
    }

    // Métodos CRUD para Usuarios
    public Usuario autenticarUsuario(String username, String password) {
        for (Usuario usuario : usuarios) {
            if (usuario.getUsername().equals(username) && usuario.getPassword().equals(password)) {
                return usuario;
            }
        }
        return null;
    }

    // ... (el resto de los métodos se mantienen igual)
    // Métodos CRUD para Salones
    public List<Salon> getSalones() {
        return new ArrayList<>(salones);
    }

    public void agregarSalon(Salon salon) {
        salon.setId(salonIdCounter++);
        salones.add(salon);
    }

    public void actualizarSalon(Salon salonActualizado) {
        for (int i = 0; i < salones.size(); i++) {
            if (salones.get(i).getId() == salonActualizado.getId()) {
                salones.set(i, salonActualizado);
                break;
            }
        }
    }

    public void eliminarSalon(int id) {
        salones.removeIf(s -> s.getId() == id);
    }

    // Métodos CRUD para Horarios
    public List<Horario> getHorarios() {
        return new ArrayList<>(horarios);
    }

    public boolean agregarHorario(Horario horario) {
        // Verificar conflicto de horarios
        boolean conflicto = horarios.stream().anyMatch(h ->
                h.getSalon().getId() == horario.getSalon().getId() &&
                        h.getDia().equals(horario.getDia()) &&
                        haySuperposicionHoraria(h.getHoraInicio(), h.getHoraFin(),
                                horario.getHoraInicio(), horario.getHoraFin())
        );

        if (!conflicto) {
            horario.setId(horarioIdCounter++);
            horarios.add(horario);
            return true;
        }
        return false;
    }

    public boolean haySuperposicionHoraria(String inicio1, String fin1, String inicio2, String fin2) {
        // Implementar lógica de superposición de horarios
        return !(fin1.compareTo(inicio2) <= 0 || inicio1.compareTo(fin2) >= 0);
    }

    public void actualizarHorario(Horario horarioActualizado) {
        for (int i = 0; i < horarios.size(); i++) {
            if (horarios.get(i).getId() == horarioActualizado.getId()) {
                horarios.set(i, horarioActualizado);
                break;
            }
        }
    }

    public void eliminarHorario(int id) {
        horarios.removeIf(h -> h.getId() == id);
    }

    // Getters para grupos
    public List<Grupo> getGrupos() {
        return new ArrayList<>(grupos);
    }

    public List<String> getDiasSemana() {
        return Arrays.asList("Lunes", "Martes", "Miércoles", "Jueves", "Viernes");
    }

    public List<String> getHorasDisponibles() {
        List<String> horas = new ArrayList<>();
        for (int i = 7; i <= 19; i++) {
            horas.add(String.format("%02d:00", i));
        }
        return horas;
    }
}