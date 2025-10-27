import javax.swing.*;
import java.awt.*;

public class VentanaArbol extends JFrame {
    private ArbolBinario arbol = new ArbolBinario();
    private JTextField txtDato;
    private JTextArea salida;
    private PanelArbol panelDibujo;

    public VentanaArbol() {
        setTitle("Árbol Binario de Búsqueda - Estructura de Datos");
        setSize(1000, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        // --- Panel superior (botones y entrada) ---
        JPanel panelControl = new JPanel(new FlowLayout());

        txtDato = new JTextField(6);
        panelControl.add(new JLabel("Dato:"));
        panelControl.add(txtDato);

        JButton btnAgregar = new JButton("Agregar");
        JButton btnBuscar = new JButton("Buscar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnVaciar = new JButton("Borrar Árbol");

        JButton btnAltura = new JButton("Altura");
        JButton btnPeso = new JButton("Peso");
        JButton btnHojas = new JButton("Contar Hojas");
        JButton btnMayor = new JButton("Mayor");
        JButton btnMenor = new JButton("Menor");

        JButton btnInOrden = new JButton("InOrden");
        JButton btnPreOrden = new JButton("PreOrden");
        JButton btnPostOrden = new JButton("PostOrden");
        JButton btnAmplitud = new JButton("Amplitud");

        panelControl.add(btnAgregar);
        panelControl.add(btnBuscar);
        panelControl.add(btnEliminar);
        panelControl.add(btnVaciar);
        panelControl.add(btnAltura);
        panelControl.add(btnPeso);
        panelControl.add(btnHojas);
        panelControl.add(btnMayor);
        panelControl.add(btnMenor);
        panelControl.add(btnInOrden);
        panelControl.add(btnPreOrden);
        panelControl.add(btnPostOrden);
        panelControl.add(btnAmplitud);

        // --- Panel inferior (salida de texto) ---
        salida = new JTextArea(6, 90);
        salida.setEditable(false);
        JScrollPane scroll = new JScrollPane(salida);

        // --- Panel central (dibujo del árbol) ---
        panelDibujo = new PanelArbol(arbol);

        add(panelControl, BorderLayout.NORTH);
        add(scroll, BorderLayout.SOUTH);
        add(panelDibujo, BorderLayout.CENTER);

        // --- Acciones de botones ---
        btnAgregar.addActionListener(e -> {
            try {
                int dato = Integer.parseInt(txtDato.getText());
                arbol.agregar(dato);
                salida.append("Agregado: " + dato + "\n");
                txtDato.setText("");
                panelDibujo.repaint();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Ingrese un número válido");
            }
        });

        btnBuscar.addActionListener(e -> {
            try {
                int dato = Integer.parseInt(txtDato.getText());
                salida.append("Buscar " + dato + ": " +
                        (arbol.existe(dato) ? "Existe\n" : "No existe\n"));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Ingrese un número válido");
            }
        });

        btnEliminar.addActionListener(e -> {
            try {
                int dato = Integer.parseInt(txtDato.getText());
                arbol.eliminar(dato);
                salida.append("Eliminado: " + dato + "\n");
                panelDibujo.repaint();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Ingrese un número válido");
            }
        });

        btnVaciar.addActionListener(e -> {
            arbol.borrarArbol();
            salida.append("Árbol borrado.\n");
            panelDibujo.repaint();
        });

        btnAltura.addActionListener(e -> salida.append("Altura: " + arbol.obtenerAltura() + "\n"));
        btnPeso.addActionListener(e -> salida.append("Peso (nodos): " + arbol.obtenerPeso() + "\n"));
        btnHojas.addActionListener(e -> salida.append("Hojas: " + arbol.contarHojas() + "\n"));
        btnMayor.addActionListener(e -> {
            try {
                salida.append("Mayor: " + arbol.obtenerMayor() + "\n");
            } catch (Exception ex) {
                salida.append("Árbol vacío.\n");
            }
        });
        btnMenor.addActionListener(e -> {
            try {
                salida.append("Menor: " + arbol.obtenerMenor() + "\n");
            } catch (Exception ex) {
                salida.append("Árbol vacío.\n");
            }
        });

        btnInOrden.addActionListener(e -> salida.append("InOrden: " + arbol.inOrden() + "\n"));
        btnPreOrden.addActionListener(e -> salida.append("PreOrden: " + arbol.preOrden() + "\n"));
        btnPostOrden.addActionListener(e -> salida.append("PostOrden: " + arbol.postOrden() + "\n"));
        btnAmplitud.addActionListener(e -> salida.append("Amplitud: " + arbol.recorridoAmplitud() + "\n"));
    }

    // Panel para dibujar el árbol
    class PanelArbol extends JPanel {
        ArbolBinario arbol;
        int radio = 20;
        int nivel = 60;

        public PanelArbol(ArbolBinario arbol) {
            this.arbol = arbol;
            setBackground(Color.WHITE);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (arbol.raiz != null) {
                dibujar(g, arbol.raiz, getWidth() / 2, 50, getWidth() / 4);
            }
        }

        private void dibujar(Graphics g, Nodo nodo, int x, int y, int separacion) {
            if (nodo == null) return;

            g.setColor(new Color(50, 100, 180));
            g.fillOval(x - radio, y - radio, 2 * radio, 2 * radio);
            g.setColor(Color.WHITE);
            g.drawString(String.valueOf(nodo.dato), x - 5, y + 5);

            g.setColor(Color.BLACK);
            if (nodo.izquierda != null) {
                g.drawLine(x, y, x - separacion, y + nivel);
                dibujar(g, nodo.izquierda, x - separacion, y + nivel, separacion / 2);
            }
            if (nodo.derecha != null) {
                g.drawLine(x, y, x + separacion, y + nivel);
                dibujar(g, nodo.derecha, x + separacion, y + nivel, separacion / 2);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaArbol().setVisible(true));
    }
}


