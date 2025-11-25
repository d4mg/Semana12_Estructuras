package org.example;

import java.util.LinkedList;
import java.util.Queue;

class Paciente {
    private String nombre;
    private int prioridad; // 1: rojo, 2: amarillo, 3: verde

    public Paciente(String nombre, int prioridad) {
        this.nombre = nombre;
        this.prioridad = prioridad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrioridad() {
        return prioridad;
    }
}

public class Main {
    private static Queue<Paciente> colaRojo = new LinkedList<>();
    private static Queue<Paciente> colaAmarillo = new LinkedList<>();
    private static Queue<Paciente> colaVerde = new LinkedList<>();

    public static void registrarPaciente(String nombre, int prioridad) {
        Paciente paciente = new Paciente(nombre, prioridad);
        switch (prioridad) {
            case 1 -> colaRojo.add(paciente);
            case 2 -> colaAmarillo.add(paciente);
            case 3 -> colaVerde.add(paciente);
            default -> System.out.println("Prioridad inválida.");
        }
    }

    public static Paciente verSiguiente() {
        if (!colaRojo.isEmpty()) {
            return colaRojo.peek();
        } else if (!colaAmarillo.isEmpty()) {
            return colaAmarillo.peek();
        } else if (!colaVerde.isEmpty()) {
            return colaVerde.peek();
        } else {
            return null;
        }
    }

    public static void atender() {
        if (!colaRojo.isEmpty()) {
            System.out.println("Atendiendo a: " + colaRojo.poll().getNombre());
        } else if (!colaAmarillo.isEmpty()) {
            System.out.println("Atendiendo a: " + colaAmarillo.poll().getNombre());
        } else if (!colaVerde.isEmpty()) {
            System.out.println("Atendiendo a: " + colaVerde.poll().getNombre());
        } else {
            System.out.println("No hay pacientes en la cola.");
        }
    }

    public static void mostrarContadores() {
        System.out.println("Pacientes por prioridad:");
        System.out.println("Rojo: " + colaRojo.size());
        System.out.println("Amarillo: " + colaAmarillo.size());
        System.out.println("Verde: " + colaVerde.size());
    }

    public static void main(String[] args) {
        registrarPaciente("Juan", 1);
        registrarPaciente("Maria", 2);
        registrarPaciente("Luis", 3);

        System.out.println("Siguiente paciente: " + (verSiguiente() != null ? verSiguiente().getNombre() : "Ninguno"));
        atender();
        mostrarContadores();
    }
}
