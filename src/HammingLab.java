import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.Random;

public class HammingLab extends JFrame {

    private final JTextField datosEntrada;
    private final JTextField posicionError;
    private final JTextArea resultado;
    private int[] palabraCodificada;
    private int[] palabraRecibida;

    public HammingLab() {
        setTitle("Laboratorio Hamming (7,4)");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titulo = new JLabel(
                "Laboratorio: Implementación del Código Hamming (7,4)",
                SwingConstants.CENTER
        );
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        JPanel controles = new JPanel();
        controles.setLayout(new GridLayout(5, 2, 8, 8));

        controles.add(new JLabel("Palabra de datos (4 bits):"));
        datosEntrada = new JTextField();
        controles.add(datosEntrada);

        controles.add(new JLabel("Posición del error (1-7, 0 = aleatorio):"));
        posicionError = new JTextField("0");
        controles.add(posicionError);

        JButton botonCodificar = new JButton("1. Codificar");
        JButton botonSimular = new JButton("2. Simular canal ruidoso");
        JButton botonDecodificar = new JButton("3. Decodificar y corregir");
        JButton botonLimpiar = new JButton("Limpiar");

        controles.add(botonCodificar);
        controles.add(botonSimular);
        controles.add(botonDecodificar);
        controles.add(botonLimpiar);

        panelPrincipal.add(controles, BorderLayout.CENTER);

        resultado = new JTextArea();
        resultado.setEditable(false);
        resultado.setFont(new Font("Monospaced", Font.PLAIN, 14));
        resultado.setBorder(BorderFactory.createTitledBorder("Resultados"));
        panelPrincipal.add(new JScrollPane(resultado), BorderLayout.SOUTH);

        botonCodificar.addActionListener(e -> codificar());
        botonSimular.addActionListener(e -> simularCanal());
        botonDecodificar.addActionListener(e -> decodificar());
        botonLimpiar.addActionListener(e -> limpiar());

        add(panelPrincipal);
        setVisible(true);
    }

    private void codificar() {
        String datos = datosEntrada.getText().trim();

        if (!datos.matches("[01]{4}")) {
            mostrarError("Debes ingresar exactamente 4 bits, por ejemplo: 1011");
            return;
        }

        int d1 = datos.charAt(0) - '0';
        int d2 = datos.charAt(1) - '0';
        int d3 = datos.charAt(2) - '0';
        int d4 = datos.charAt(3) - '0';

        int p1 = d1 ^ d2 ^ d4;
        int p2 = d1 ^ d3 ^ d4;
        int p4 = d2 ^ d3 ^ d4;

        palabraCodificada = new int[]{
                p1, p2, d1, p4, d2, d3, d4
        };

        palabraRecibida = palabraCodificada.clone();

        resultado.setText("");
        resultado.append("PASO 1: CODIFICADOR HAMMING (7,4)\n");
        resultado.append("----------------------------------\n");
        resultado.append("Datos originales:  " + datos + "\n");
        resultado.append("Paridad p1:        " + p1 + "\n");
        resultado.append("Paridad p2:        " + p2 + "\n");
        resultado.append("Paridad p4:        " + p4 + "\n");
        resultado.append("Código generado:   " + mostrarBits(palabraCodificada) + "\n");
        resultado.append("\nLa palabra está lista para transmitirse.\n");
    }

    private void simularCanal() {
        if (palabraCodificada == null) {
            mostrarError("Primero debes codificar una palabra.");
            return;
        }

        palabraRecibida = palabraCodificada.clone();

        int posicion;
        try {
            posicion = Integer.parseInt(posicionError.getText().trim());
        } catch (NumberFormatException e) {
            mostrarError("La posición debe ser un número entre 0 y 7.");
            return;
        }

        if (posicion == 0) {
            posicion = new Random().nextInt(8);
        }

        resultado.append("\nPASO 2: CANAL RUIDOSO\n");
        resultado.append("---------------------\n");

        if (posicion >= 1 && posicion <= 7) {
            palabraRecibida[posicion - 1] ^= 1;
            resultado.append("Se alteró el bit en la posición: " + posicion + "\n");
            resultado.append("Código transmitido: " + mostrarBits(palabraCodificada) + "\n");
            resultado.append("Código recibido:    " + mostrarBits(palabraRecibida) + "\n");
        } else {
            resultado.append("No se introdujo ningún error.\n");
            resultado.append("Código recibido: " + mostrarBits(palabraRecibida) + "\n");
        }
    }

    private void decodificar() {
        if (palabraRecibida == null) {
            mostrarError("Primero debes codificar y simular el canal.");
            return;
        }

        int s1 = palabraRecibida[0]
                ^ palabraRecibida[2]
                ^ palabraRecibida[4]
                ^ palabraRecibida[6];

        int s2 = palabraRecibida[1]
                ^ palabraRecibida[2]
                ^ palabraRecibida[5]
                ^ palabraRecibida[6];

        int s4 = palabraRecibida[3]
                ^ palabraRecibida[4]
                ^ palabraRecibida[5]
                ^ palabraRecibida[6];

        int posicionErrorDetectada = s1 + (s2 * 2) + (s4 * 4);

        resultado.append("\nPASO 3: DECODIFICADOR\n");
        resultado.append("---------------------\n");
        resultado.append("Síndrome: (" + s1 + ", " + s2 + ", " + s4 + ")\n");

        if (posicionErrorDetectada == 0) {
            resultado.append("No se detectaron errores.\n");
        } else if (posicionErrorDetectada <= 7) {
            resultado.append("Error detectado en la posición: "
                    + posicionErrorDetectada + "\n");

            palabraRecibida[posicionErrorDetectada - 1] ^= 1;

            resultado.append("Error corregido correctamente.\n");
        } else {
            resultado.append("No fue posible corregir el error.\n");
        }

        String datosRecuperados = ""
                + palabraRecibida[2]
                + palabraRecibida[4]
                + palabraRecibida[5]
                + palabraRecibida[6];

        resultado.append("Palabra corregida:  "
                + mostrarBits(palabraRecibida) + "\n");
        resultado.append("Datos recuperados:  "
                + datosRecuperados + "\n");

        resultado.append("\nPASO 4: ENTREGA\n");
        resultado.append("----------------\n");
        resultado.append("Proceso Hamming (7,4) completado.\n");
    }

    private void limpiar() {
        datosEntrada.setText("");
        posicionError.setText("0");
        resultado.setText("");
        palabraCodificada = null;
        palabraRecibida = null;
    }

    private String mostrarBits(int[] bits) {
        return Arrays.toString(bits)
                .replace("[", "")
                .replace("]", "")
                .replace(",", "");
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
