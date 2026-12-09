public class TestProfesor {
    public static void main(String[] args) {
        // 1. Crear un profesor válido y mostrar su información
        Profesor prof = new Profesor("Javier Morales", 2400.0, "Informática");
        prof.mostrarInformacion();

        // 2. Probar cambiar el salario a un valor negativo (debe lanzar error)
        try {
            prof.setSalario(-500.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado al poner salario negativo: " + e.getMessage());
        }

        // 3. Probar cambiar el salario a 0 (sí es válido)
        prof.setSalario(0.0);
        System.out.println("Después de cambiar el salario a 0 -> " + prof);

        // 4. Probar nombre o departamento vacío
        try {
            prof.setDepartamento("");
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado en departamento: " + e.getMessage());
        }
    }
}
