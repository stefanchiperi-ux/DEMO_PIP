package packOne;

import java.awt.event.ActionListener;

public class ItemInima implements GameItem {

	private ActionListener listener;

	@SuppressWarnings("unused")
	public ItemInima(PanelImagineFull mainPanel) {
		// Definim ce se întâmplă când dam click pe inimă
		this.listener = e -> {
			System.out.println("Acțiune ItemInima: Te vindetci .");

			// 1. Punem imaginea corespunzatoare
			mainPanel.setImage("/packOne/pupici.gif");

			// 2. Programăm revenirea după 5 secunde (5000 milisecunde)
			javax.swing.Timer timer = new javax.swing.Timer(6000, evt -> {
				System.out.println("Au trecut 5 secunde. Revenim la normal.");
				mainPanel.setImage("/packOne/animatie_2.gif");
			});

			timer.setRepeats(false); // Să se execute o singură dată, nu la infinit
			timer.start();
		};
	}

	@Override
	public String getIconPath() {
		return "/packOne/Frame_6.png";
	}

	@Override
	public String getDescription() {
		return "Inima +1HP";
	}

	@Override
	public int getId() {
		return 6;
	}

	@Override
	public void performAction() {
		System.out.println("S-a generat un item: Inimă");
	}

	@Override
	public ActionListener getActionListener() {
		return listener;
	}
}