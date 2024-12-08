/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package ortegabravo.calendariopropio;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Color;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Calendar;
import java.util.GregorianCalendar;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.Border;
import net.miginfocom.swing.MigLayout;
import ortegabravo.calendariopropio.ArrastreListener;

/**
 *
 * @author john
 */
public final class CalendarioPropio extends JFrame {

    JPanel panelCuadricula;

    JLabel diasAnio;
    Border border = BorderFactory.createLineBorder(java.awt.Color.BLACK, 2);
    Point clickPresionado;
    private boolean isPresionado = false;
    private int dia;
    private int mes;
    private int año;
    String[] diasSemana = {"L", "M", "X", "J", "V", "S", "D"};
    String[] nombresMeses = {
        "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
        "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
    };
    private ArrastreListener arrastreListener;
    

    public CalendarioPropio() {

        Calendar calendar = Calendar.getInstance();

        // Obtener el día, mes y año
        dia = calendar.get(Calendar.DAY_OF_MONTH);
        mes = calendar.get(Calendar.MONTH) + 1; // Los meses en Calendar empiezan desde 0
        año = calendar.get(Calendar.YEAR);
        int ultimoDiaMes;

        init();

        this.addArrastreListener(new ArrastreListener() {

            @Override
            public void arrastreArriba() {

                System.out.println("se detecta un arrastreArriba y mes" + mes);
                
                
                
                refrescar(mes, año);
                
            }

            @Override
            public void arrastreAbajo() {
                System.out.println("se detecta un arrastreAbajo" + mes);
                 
                refrescar(mes, año);
                
            }

        }
        );

        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseReleased(MouseEvent e) {
                Point clickSoltado = e.getPoint();
                System.out.println(clickSoltado);
                if (isPresionado) {

                    if (clickPresionado.y > clickSoltado.y && Math.abs(clickPresionado.y - clickSoltado.y) > 30) {
                        arrastreListener.arrastreArriba();
                    } else if (clickPresionado.y < clickSoltado.y && Math.abs(clickPresionado.y - clickSoltado.y) > 30) {
                        arrastreListener.arrastreAbajo();
                    }

                }
                isPresionado = false;
            }

            @Override
            public void mousePressed(MouseEvent e) {
                isPresionado = true;
                clickPresionado = e.getPoint();
                System.out.println(clickPresionado);

            }

        }
        );

    }

    public void addArrastreListener(ArrastreListener arrastreListener) {
        this.arrastreListener = arrastreListener;
    }

    public void removeArrastreListener(ArrastreListener arrastreListener) {
        this.arrastreListener = null;
    }

    private void init() {

        // this.setLayout(new MigLayout("wrap 7, fill", "[grow,fill]", "[grow,fill]"));
        setSize(500, 400);
        this.setResizable(false);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setBackground(Color.DARK_GRAY);

        panelCuadricula = new JPanel(new MigLayout("wrap 7, fill", "[grow,fill]", "[grow,fill]"));
        panelCuadricula.setSize(200, 150);
        panelCuadricula.setLocation(50, 50);
        panelCuadricula.setBorder(border);
        panelCuadricula.setVisible(true);
        this.setLocationRelativeTo(null);
        getContentPane().add(panelCuadricula);
        //pa.add(panelCuadricula,BorderLayout.CENTER);

        refrescar(mes, año);

    }

    private void refrescar(int mes, int año) {
        panelCuadricula.removeAll();
        //removeAll();
        // Actualizar el diseño
        System.out.println("esta en refrescar");
        añadirLabel();

        añadirBotonesSemana();

        añadirBotonesVacios();

        añadirBotonesDias();
        System.out.println("termina refres");
        //revalidate();
        //repaint(); // Redibujar el JPanel

    }

    private void añadirLabel() {
        JLabel diasAnio = new JLabel();
        diasAnio.setText("     " + mes + "   " + año);
        diasAnio.setSize(100, 70);

        panelCuadricula.add(diasAnio, BorderLayout.NORTH);

        diasAnio.setBorder(border);

    }

    private void añadirBotonesSemana() {
        for (int i = 0; i < 7; ++i) {
            String diaDeLaSemana = "";
            System.out.println("estoy en for de botones semana");
            diaDeLaSemana = diasSemana[i];
            Button boton = new Button(diaDeLaSemana);
            boton.setBackground(Color.GRAY);
            panelCuadricula.add(boton);
        }
    }

    private void añadirBotonesVacios() {
        for (int i = 0; i < diaInicioMes(mes, año); ++i) {
            panelCuadricula.add(new Button(""));
        }
    }

    private void añadirBotonesDias() {
        int incrementa = 0;
        for (int i = 0; i < obtenerDiasDelMes(dia, mes, año); ++i) {
            ++incrementa;
            String texto = String.valueOf(incrementa);
            panelCuadricula.add(new Button(texto));
        }
    }

    private int diaInicioMes(int mes, int año) {

        int aniadirDias = 0;

        Calendar calendar = new GregorianCalendar(año, mes - 1, 1); // Mes - 1 porque los meses inician en 0
        // Obtener el día de la semana (1 = Domingo, 2 = Lunes, ..., 7 = Sábado)
        int diaSemana = calendar.get(Calendar.DAY_OF_WEEK);

        if (diaSemana == 1) {

            return aniadirDias = 6;
        }

        return aniadirDias = diaSemana - 2;
    }

    private int obtenerDiasDelMes(int dia, int mes, int año) {
        // Crear una instancia de Calendar con la fecha específica
        Calendar calendar = new GregorianCalendar(año, mes - 1, dia); // Mes - 1 porque los meses inician en 0
        //System.out.println(calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
        // Obtener el número de días del mes
        return calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
    }

}
