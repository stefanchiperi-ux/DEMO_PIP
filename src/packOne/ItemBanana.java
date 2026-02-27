package packOne;

import java.awt.event.ActionListener;

public class ItemBanana implements GameItem {

	private ActionListener listener;

	@SuppressWarnings("unused")
	public ItemBanana(PanelImagineFull mainPanel) {
		// Definim ce se întâmplă când dam click pe banana
		this.listener = e -> {
			System.out.println("Acțiune ItemBanana: Push .");

			// 1. Imediat: Punem imaginea corespunzatoare
			mainPanel.setImage("/packOne/banana.gif");

			// 2. Programăm revenirea după 5 secunde
			javax.swing.Timer timer = new javax.swing.Timer(5030, evt -> {
				mainPanel.setImage("/packOne/animatie_2.gif");
			});

			timer.setRepeats(false); // Să se execute o singură dată, nu la infinit
			timer.start();
		};
	}

	@Override
	public String getIconPath() {
		return "/packOne/Frame_5.png";
	}

	@Override
	public String getDescription() {
		return "Bannana neagra";
	}

	@Override
	public int getId() {
		return 5;
	}

	@Override
	public void performAction() {
		System.out.println("S-a generat un item: banană");
	}

	@Override
	public ActionListener getActionListener() {
		return listener;
	}
}