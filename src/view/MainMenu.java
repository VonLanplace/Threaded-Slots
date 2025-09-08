package view;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.EtchedBorder;

import controller.Slots;

public class MainMenu extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private JPanel panelNum1 = new JPanel();
	private JLabel lblNum1 = new JLabel("");
	private JPanel panelNum2 = new JPanel();
	private JLabel lblNum2 = new JLabel("");
	private JPanel panelNum3 = new JPanel();
	private JLabel lblNum3 = new JLabel("");
	private JButton btnSpin = new JButton("Spin");
	private JButton btnClose = new JButton("Close");

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainMenu frame = new MainMenu();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MainMenu() {
		Slots slots = new Slots(this);
		MainMenu mainMenu = this;

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 275, 200);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		panelNum1.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panelNum1.setBounds(12, 12, 75, 100);
		contentPane.add(panelNum1);
		panelNum1.setLayout(new BorderLayout(0, 0));

		lblNum1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNum1.setFont(new Font("Dialog", Font.BOLD, 90));
		panelNum1.add(lblNum1);

		panelNum2.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panelNum2.setBounds(99, 12, 75, 100);
		contentPane.add(panelNum2);
		panelNum2.setLayout(new BorderLayout(0, 0));

		lblNum2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNum2.setFont(new Font("Dialog", Font.BOLD, 90));
		panelNum2.add(lblNum2, BorderLayout.CENTER);

		panelNum3.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panelNum3.setBounds(186, 12, 75, 100);
		contentPane.add(panelNum3);
		panelNum3.setLayout(new BorderLayout(0, 0));

		lblNum3.setHorizontalAlignment(SwingConstants.CENTER);
		lblNum3.setFont(new Font("Dialog", Font.BOLD, 90));
		panelNum3.add(lblNum3, BorderLayout.CENTER);
		btnSpin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent a) {
				try {
					btnSpin.setVisible(false);
					slots.bet();
				} catch (Exception e) {
					mainMenu.showErr(e);
					btnSpin.setVisible(true);
					mainMenu.repaintMenu();
					// TODO: handle exception
				}
			}
		});

		btnSpin.setBounds(12, 136, 106, 27);
		contentPane.add(btnSpin);
		btnClose.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mainMenu.dispose();
			}
		});

		btnClose.setBounds(155, 136, 106, 27);
		contentPane.add(btnClose);

	}

	public void showErr(Exception e) {
		String[] e1 = e.getMessage().split(":");
		JOptionPane.showMessageDialog(this, e1[0] + ":", e1[1], JOptionPane.ERROR_MESSAGE);
	}

	public void repaintMenu() {
		this.revalidate();
		this.repaint();
	}

	public JLabel getLblNum1() {
		return lblNum1;
	}

	public JLabel getLblNum2() {
		return lblNum2;
	}

	public JLabel getLblNum3() {
		return lblNum3;
	}

	public JButton getBtnSpin() {
		return btnSpin;
	}
}
