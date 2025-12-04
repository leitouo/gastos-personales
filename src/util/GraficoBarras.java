package util;

import modelo.Categoria;
import javax.swing.*;
import java.awt.*;
import java.util.Map;

/**
 * Componente personalizado para dibujar gráficos de barras.
 * Extiende JPanel para integración con Swing.
 */
public class GraficoBarras extends JPanel {
    private Map<Categoria, Double> datos;
    private double valorMaximo;
    private String titulo;

    /**
     * Constructor del gráfico de barras
     */
    public GraficoBarras(String titulo) {
        this.titulo = titulo;
        setPreferredSize(new Dimension(600, 400));
        setBackground(Color.WHITE);
    }

    /**
     * Establece los datos del gráfico
     */
    public void setDatos(Map<Categoria, Double> datos) {
        this.datos = datos;
        this.valorMaximo = datos.values().stream()
                .max(Double::compare)
                .orElse(1.0);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (datos == null || datos.isEmpty()) {
            dibujarMensajeSinDatos(g);
            return;
        }

        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Dibujar título
        g2d.setFont(new Font("Arial", Font.BOLD, 16));
        g2d.setColor(Color.BLACK);
        FontMetrics fm = g2d.getFontMetrics();
        int tituloX = (getWidth() - fm.stringWidth(titulo)) / 2;
        g2d.drawString(titulo, tituloX, 30);

        // Configuración del área de dibujo
        int margenIzq = 80;
        int margenDer = 40;
        int margenSup = 60;
        int margenInf = 80;

        int anchoGrafico = getWidth() - margenIzq - margenDer;
        int altoGrafico = getHeight() - margenSup - margenInf;

        // Dibujar ejes
        g2d.setColor(Color.GRAY);
        g2d.drawLine(margenIzq, margenSup, margenIzq, margenSup + altoGrafico);
        g2d.drawLine(margenIzq, margenSup + altoGrafico,
                margenIzq + anchoGrafico, margenSup + altoGrafico);

        // Dibujar barras
        int numBarras = datos.size();
        int anchoBarra = (anchoGrafico - (numBarras + 1) * 10) / numBarras;
        int x = margenIzq + 10;

        g2d.setFont(new Font("Arial", Font.PLAIN, 11));

        for (Map.Entry<Categoria, Double> entry : datos.entrySet()) {
            Categoria categoria = entry.getKey();
            Double valor = entry.getValue();

            // Calcular altura de la barra
            int alturaBarra = (int) ((valor / valorMaximo) * altoGrafico);
            int y = margenSup + altoGrafico - alturaBarra;

            // Dibujar barra con color de categoría
            g2d.setColor(categoria.getColor());
            g2d.fillRect(x, y, anchoBarra, alturaBarra);

            // Dibujar borde de la barra
            g2d.setColor(categoria.getColor().darker());
            g2d.drawRect(x, y, anchoBarra, alturaBarra);

            // Dibujar valor encima de la barra
            g2d.setColor(Color.BLACK);
            String valorTexto = Utilidades.formatearMoneda(valor);
            FontMetrics fmValor = g2d.getFontMetrics();
            int valorX = x + (anchoBarra - fmValor.stringWidth(valorTexto)) / 2;
            g2d.drawString(valorTexto, valorX, y - 5);

            // Dibujar nombre de categoría (rotado)
            g2d.translate(x + anchoBarra / 2, margenSup + altoGrafico + 15);
            g2d.rotate(Math.toRadians(45));
            g2d.drawString(categoria.getNombre(), 0, 0);
            g2d.rotate(-Math.toRadians(45));
            g2d.translate(-(x + anchoBarra / 2), -(margenSup + altoGrafico + 15));

            x += anchoBarra + 10;
        }

        // Dibujar escala en el eje Y
        g2d.setColor(Color.GRAY);
        g2d.setFont(new Font("Arial", Font.PLAIN, 10));
        int numMarcas = 5;
        for (int i = 0; i <= numMarcas; i++) {
            int yMarca = margenSup + altoGrafico - (i * altoGrafico / numMarcas);
            double valorMarca = (i * valorMaximo / numMarcas);
            String textoMarca = Utilidades.formatearMoneda(valorMarca);

            g2d.drawLine(margenIzq - 5, yMarca, margenIzq, yMarca);
            FontMetrics fmMarca = g2d.getFontMetrics();
            g2d.drawString(textoMarca, margenIzq - fmMarca.stringWidth(textoMarca) - 8,
                    yMarca + 4);
        }
    }

    /**
     * Dibuja un mensaje cuando no hay datos
     */
    private void dibujarMensajeSinDatos(Graphics g) {
        g.setFont(new Font("Arial", Font.ITALIC, 14));
        g.setColor(Color.GRAY);
        String mensaje = "No hay datos para mostrar";
        FontMetrics fm = g.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(mensaje)) / 2;
        int y = getHeight() / 2;
        g.drawString(mensaje, x, y);
    }
}
