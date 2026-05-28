import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class PasteleriaUI extends JFrame {

    public PasteleriaUI() {
        // Configuración de la ventana (UI)
        setTitle("Panel de Control - Torta de Chocolate (MySQL)");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centrar ventana

        // Columnas de la tabla
        String[] columnas = {"ID", "Nombre", "Tamaño", "Precio (S/.)", "Stock"};
        
        // Modelo de tabla donde se meterán los datos
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        JTable tabla = new JTable(modelo);
        JScrollPane scrollPane = new JScrollPane(tabla);
        
        // Añadir la tabla a la ventana
        add(scrollPane, BorderLayout.CENTER);

        // Cargar los datos desde MySQL
        cargarDatos(modelo);
    }

    private void cargarDatos(DefaultTableModel modelo) {
        // --- CAMBIO AQUÍ: Cadena de conexión adaptada para MySQL ---
        String connectionUrl = "jdbc:mysql://localhost:3306/pasteleria?"
                + "useSSL=false&"
                + "allowPublicKeyRetrieval=true&"
                + "serverTimezone=UTC";
        
        String usuario = "root";
        String password = "NuevaClave123"; // <-- ¡IMPORTANTE! Coloca aquí la contraseña de root que usaste en la consola

        // Nota que cambiamos 'TortaChocolate' por 'tortachocolate' en minúsculas, tal cual está en tu MySQL
        String sql = "SELECT ID, Nombre, Tamano, Precio, Stock FROM tortachocolate";

        // Intentar conectar usando DriverManager
        try (Connection con = DriverManager.getConnection(connectionUrl, usuario, password);
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            // Leer filas de la BD y agregarlas al modelo de la UI
            while (rs.next()) {
                Object[] fila = {
                    rs.getInt("ID"),
                    rs.getString("Nombre"),
                    rs.getString("Tamano"),
                    String.format("%.2f", rs.getDouble("Precio")),
                    rs.getInt("Stock")
                };
                modelo.addRow(fila);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error al conectar a MySQL:\n" + e.getMessage(), 
                "Error de Conexión", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // Ejecutar la interfaz gráfica en el hilo correcto de Swing
        SwingUtilities.invokeLater(() -> {
            new PasteleriaUI().setVisible(true);
        });
    }
}