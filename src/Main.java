public class Main {
    public static void main(String[] args) {
        MecanismoAutenticacion authPassword = new AuthPasswordTradicional();
        MecanismoAutenticacion authBiometrica = new AuthBiometrica();
        MecanismoAutenticacion authOAuth = new AuthOAuthProveedor("Google Identity");

        ControladorAcceso controlador = new ControladorAcceso(authPassword);

        System.out.println("=== Simulando intentos de inicio de sesión ===");
        controlador.procesarIngreso("ana.gomez", "ClaveSegura123!");
        controlador.procesarIngreso("ana.gomez", "claveIncorrecta");

        controlador.procesarIngresoConMecanismo(authBiometrica, "carlos.ruiz", "BIO-FACEID-7710");
        controlador.procesarIngresoConMecanismo(authBiometrica, "carlos.ruiz", "BIO-INVALIDO-0000");

        controlador.procesarIngresoConMecanismo(authOAuth, "ana.gomez@empresa.com", "oauth2_token_valid_ana");
        controlador.procesarIngresoConMecanismo(authOAuth, "ana.gomez@empresa.com", "token_expirado");
    }
}