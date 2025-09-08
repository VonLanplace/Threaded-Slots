package controller;

import java.util.concurrent.Semaphore;

import view.MainMenu;

public class Slots {
	private MainMenu menu;
	private Semaphore mutexMenu = new Semaphore(1);

	public Slots(MainMenu menu) {
		this.menu = menu;
	}

	public void bet() {
		ThreadSlot slot1 = new ThreadSlot(menu.getLblNum1(), menu, mutexMenu);
		ThreadSlot slot2 = new ThreadSlot(menu.getLblNum2(), menu, mutexMenu);
		ThreadSlot slot3 = new ThreadSlot(menu.getLblNum3(), menu, mutexMenu);
		slot1.start();
		slot2.start();
		slot3.start();
	}

	public MainMenu getMenu() {
		return menu;
	}
}
