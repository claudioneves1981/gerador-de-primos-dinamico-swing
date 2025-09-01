import com.sun.source.util.TaskEvent;
import com.sun.source.util.TaskListener;

import javax.swing.*;
import java.awt.*;


public class Main{

    private static final JPanel panel = new JPanel();
    private static final JFrame frame = new JFrame();
    private static final JButton btnExecutar = new JButton("Executar");
    private static final JButton btnFinalizar = new JButton("Finalizar");
    private static final JProgressBar barraProgresso = new JProgressBar();
    private static final JLabel lblStatus = new JLabel();
    private static final JTextArea txtPrimos = new JTextArea();

    public static void main(String[] args) {

        frame.setTitle("Gerador de Primos dinamico");
        frame.setSize(1000, 400);
        frame.setResizable(false);
        frame.setPreferredSize(new Dimension(1000, 400));
        btnExecutar.setLocation(new Point(20, 20));
        btnExecutar.setSize(new Dimension(100, 30));
        btnFinalizar.setLocation(new Point(140, 20));
        btnFinalizar.setSize(new Dimension(100, 30));
        barraProgresso.setLocation(new Point(20, 70));
        barraProgresso.setSize(new Dimension(440, 25));
        barraProgresso.setMinimum(0);
        barraProgresso.setMaximum(1000);
        lblStatus.setText("Aguardando...");
        lblStatus.setLocation(new Point(20, 110));

        txtPrimos.setBounds(20,140,440,250);
        panel.setLayout(new GridLayout());
        panel.add(painel(),BorderLayout.CENTER);

        txtPrimos.setLineWrap(true);
        txtPrimos.setEditable(false);
        txtPrimos.setVisible(true);

        JScrollPane scroll = new JScrollPane (txtPrimos);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        panel.add(scroll);

        btnExecutar.addActionListener(e -> GerarPrimos());
        btnFinalizar.addActionListener(e -> frame.dispose());

        frame.add(btnExecutar);
        frame.add(btnFinalizar);
        frame.add(barraProgresso);
        frame.add(lblStatus);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.add(panel);

    }

    private static void GerarPrimos(){


        lblStatus.setText("Calculando...");
        txtPrimos.selectAll();
        txtPrimos.replaceSelection("");
        int total = 10000;
        int encontrados = 0;

        int numero = 2;
        while(encontrados < total){

            if(EhPrimo(numero)){

                encontrados++;
                int finalEncontrados = encontrados;
                int finalNumero = numero;
                EventQueue.invokeLater(() -> {

                    txtPrimos.append(finalNumero +"\n");
                    barraProgresso.setValue(finalEncontrados);
                    lblStatus.setText("Encontrados:"+finalEncontrados+"/"+total);

                });

            }

            numero++;

        }

        lblStatus.setText("Concluido");

    }

    private static boolean EhPrimo(int n){

        if(n < 2) return false;
        for(int i = 2; i * i <= n; i++){
            if(n%i == 0) return false;
        }
        return true;

    }

    private static JComponent painel()
    {
        return new JPanel();
    }
}