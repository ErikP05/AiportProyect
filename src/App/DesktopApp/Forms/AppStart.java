package App.DesktopApp.Forms;

import java.awt.BorderLayout;
import java.awt.Container;

import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

import App.DesktopApp.CustomControl.PatButton;
import Infrastructure.AppMSG;

public class AppStart extends JFrame {
    AppMenu pnlMenu = new AppMenu();
    APPCliente pnlClient = new APPCliente();
    APPAdmin pnlAdmin = new APPAdmin();
    JPanel pnlMain = new PHome();
    JPanel currentMenu = pnlMenu;

    public AppStart(String tilteApp) {
        initComponents(tilteApp);

        PatButton btnHome = new PatButton(" Home");
        PatButton btnClient = new PatButton(" Cliente");
        PatButton btnAdmin = new PatButton(" Administrador");
        PatButton btnTest = new PatButton(" validar");
        //
        PatButton btnUsuarioVuelos = new PatButton(" Mis Vuelos");
        PatButton btnUsuarioChekin = new PatButton(" Realizar Chekin");
        PatButton btnVolverCliente = new PatButton("Volver");
        //
        PatButton btnRegistroVuelos = new PatButton("Registrar Vuelos");
        PatButton btnTabalaVuelos = new PatButton("Mostrar Vuelos");
        PatButton btnTablaPasajeros = new PatButton("Pasajeros Registrados");
        PatButton btnTablaReservas = new PatButton("Reservas Registradas");
        PatButton btnTablaAviones = new PatButton("Aviones Registrados");
        PatButton btnTablaPaises = new PatButton("Paises Registrados");
        PatButton btnVolverAdmin = new PatButton("Volver");

        btnHome.addActionListener(e -> {
            setWestPanel(pnlMenu);
            setPanel(new PHome());
        });
        btnClient.addActionListener(e -> {
            setWestPanel(pnlClient);
            setPanel(new PHome());
        });
        btnAdmin.addActionListener(e -> {
            JTextField txtUsuario = new JTextField();
            JPasswordField txtContrasenia = new JPasswordField();

            Object[] message = {
                    "Usuario:", txtUsuario,
                    "Contraseña:", txtContrasenia
            };

            int option = JOptionPane.showConfirmDialog(
                    this,
                    message,
                    "Login de Administrador",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);

            if (option == JOptionPane.OK_OPTION) {
                String usuario = txtUsuario.getText();
                String contrasenia = new String(txtContrasenia.getPassword());

                if (usuario.equals("admin") && contrasenia.equals("1234")) {
                    setWestPanel(pnlAdmin);
                    setPanel(new PHome());
                } else {
                    AppMSG.showError("Credenciales incorrectas. Acceso denegado.");
                }
            }
        });
        btnTest.addActionListener(e -> AppMSG.showError("mensaje de error"));

        btnUsuarioVuelos.addActionListener(e -> AppMSG.showError("Ejecutado"));
        btnUsuarioChekin.addActionListener(e -> AppMSG.showError("Ejecutado"));
        btnVolverCliente.addActionListener(e -> setWestPanel(pnlMenu));

        btnRegistroVuelos.addActionListener(e -> AppMSG.showError("Ejecutado"));
        btnTabalaVuelos.addActionListener(e -> AppMSG.showError("Ejecutado"));
        btnTablaPasajeros.addActionListener(e -> AppMSG.showError("Ejecutado"));
        btnTablaReservas.addActionListener(e -> AppMSG.showError("Ejecutado"));
        btnTablaAviones.addActionListener(e -> AppMSG.showError("Ejecutado"));
        btnTablaPaises.addActionListener(e -> AppMSG.showError("Ejecutado"));
        btnVolverAdmin.addActionListener(e -> setWestPanel(pnlMenu));

        pnlMenu.addMenuItem(btnHome);
        pnlMenu.addMenuItem(btnClient);
        pnlMenu.addMenuItem(btnAdmin);
        pnlMenu.addMenuItem(btnTest);

        pnlClient.addMenuItem(btnUsuarioVuelos);
        pnlClient.addMenuItem(btnUsuarioChekin);
        pnlClient.addMenuItem(btnVolverCliente);

        pnlAdmin.addMenuItem(btnRegistroVuelos);
        pnlAdmin.addMenuItem(btnTabalaVuelos);
        pnlAdmin.addMenuItem(btnTablaPasajeros);
        pnlAdmin.addMenuItem(btnTablaReservas);
        pnlAdmin.addMenuItem(btnTablaAviones);
        pnlAdmin.addMenuItem(btnTablaPaises);
        pnlAdmin.addMenuItem(btnVolverAdmin);

    }

    private void setPanel(JPanel formularioPanel) {
        Container container = getContentPane();
        container.remove(pnlMain);
        pnlMain = formularioPanel;
        container.add(pnlMain, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    private void setWestPanel(JPanel newMenu) {
        Container container = getContentPane();
        container.remove(currentMenu);
        currentMenu = newMenu;
        container.add(currentMenu, BorderLayout.WEST);
        revalidate();
        repaint();
    }

    private void initComponents(String tilteApp) {
        setTitle(tilteApp);
        setSize(1100, 760);
        setResizable(false);
        setLocationRelativeTo(null); // Centrar en la pantalla
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        // Crear un contenedor para los dos paneles usando BorderLayout
        Container container = getContentPane();
        container.setLayout(new BorderLayout());

        // Agregar los paneles al contenedor
        container.add(pnlMenu, BorderLayout.WEST);
        container.add(pnlMain, BorderLayout.CENTER);
        setVisible(true);
    }
}