package controller;

import java.util.concurrent.Semaphore;

import javax.swing.JLabel;

import view.MainMenu;

public class ThreadSlot extends Thread {
	private JLabel label;
	private Semaphore mutexMenu;
	private MainMenu menu;

	private static int rolled = 0;

	public ThreadSlot(JLabel label, MainMenu menu, Semaphore mutexMenu) {
		this.label = label;
		this.mutexMenu = mutexMenu;
		this.menu = menu;
	}

	@Override
	public void run() {
		try {
			go();
		} catch (Exception e) {
			this.menu.showErr(e);
		}
	}

	private void go() throws Exception {
		int maxSpin = (int) ((Math.random() * 150) + 1);
		for (int i = 0; i < maxSpin; i++) {
			int num = (int) ((Math.random() * 7) + 1);
			label.setText(Integer.toString(num));
			try {
				mutexMenu.acquire();
				label.revalidate();
				label.repaint();
				sleep(100);
			} catch (Exception e) {
				throw e;
			} finally {
				mutexMenu.release();
			}
		}
		rolled++;
		if (rolled >= 3) {
			this.menu.getBtnSpin().setVisible(true);
			rolled = 0;
		}
	}
}
