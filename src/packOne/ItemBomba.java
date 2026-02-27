package packOne;

import java.awt.event.ActionListener;

public class ItemBomba implements GameItem {

	private ActionListener listener;

	@SuppressWarnings("unused")
	public ItemBomba(PanelImagineFull mainPanel) {
		// Definim ce se întâmplă când dam click pe bombă
		this.listener = e -> {
			System.out.println("Acțiune ItemBomba: 💣 Boom! Imagine schimbată.");

			// 1. Punem imaginea de explozie
			mainPanel.setImage("/packOne/explosion.gif");

			// 2. Programăm revenirea după 8 secunde (8000 milisecunde)
			javax.swing.Timer timer = new javax.swing.Timer(8000, evt -> {
				mainPanel.setImage("/packOne/animatie_2.gif");
			});
			timer.setRepeats(false); // Să se execute o singură dată, nu la infinit
			timer.start();
		};
	}

	@Override
	public String getIconPath() {
		return "/packOne/Frame_1.png";
	}

	@Override
	public String getDescription() {
		return "Bombă Turka";
	}

	@Override
	public int getId() {
		return 1;
	}

	@Override
	public void performAction() {
		System.out.println("S-a generat un item: Bombă");
	}

	@Override
	public ActionListener getActionListener() {
		return listener;
	}
}