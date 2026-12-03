public interface MecanismoAutenticacion {
    boolean validarIdentidad(String identificador, String credencial);

    String getNombreMecanismo();
}