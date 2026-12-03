import java.util.HashMap;
import java.util.Map;

public class AuthOAuthProveedor implements MecanismoAutenticacion {
    private final String proveedor;
    private final Map<String, String> tokensActivos = new HashMap<>();

    public AuthOAuthProveedor(String proveedor) {
        this.proveedor = (proveedor == null || proveedor.isBlank()) ? "Proveedor OAuth" : proveedor;
        tokensActivos.put("ana.gomez@empresa.com", "oauth2_token_valid_ana");
        tokensActivos.put("carlos.ruiz@empresa.com", "oauth2_token_valid_carlos");
    }

    public void autorizarCuenta(String cuentaExterna, String tokenAcceso) {
        if (cuentaExterna != null && !cuentaExterna.isBlank() && tokenAcceso != null) {
            tokensActivos.put(cuentaExterna, tokenAcceso);
        }
    }

    @Override
    public boolean validarIdentidad(String identificador, String credencial) {
        if (identificador == null || credencial == null || !credencial.startsWith("oauth2_token_")) {
            return false;
        }
        String tokenValido = tokensActivos.get(identificador);
        return tokenValido != null && tokenValido.equals(credencial);
    }

    @Override
    public String getNombreMecanismo() {
        return "OAuth 2.0 (" + proveedor + ")";
    }
}