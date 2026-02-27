package packOne;

import java.awt.event.ActionListener;

public class ItemBomboana implements GameItem {

	private ActionListener listener;

	@SuppressWarnings("unused")
	public ItemBomboana(PanelImagineFull mainPanel) {
		// Definim ce se întâmplă când dai click pe bomboana
		this.listener = e -> {
			System.out.println("Acțiune ItemBomboana: Mananca .");

			// 1. Imediat: Punem imaginea corespunzatoare
			mainPanel.setImage("/packOne/bomboana.gif");

			// 2. Programăm revenirea după 5 secunde
			javax.swing.Timer timer = new javax.swing.Timer(5070, evt -> {
				mainPanel.setImage("/packOne/animatie_2.gif");
			});

			timer.setRepeats(false); // Să se execute o singură dată, nu la infinit
			timer.start();
		};
	}

	@Override
	public String getIconPath() {
		return "/packOne/Frame_2.png";
	}

	@Override
	public String getDescription() {
		return "Bomboana Bucuria";
	}

	@Override
	public int getId() {
		return 2;
	}

	@Override
	public void performAction() {
		System.out.println("S-a generat un item: bomboana");
	}

	@Override
	public ActionListener getActionListener() {
		return listener;
	}

}
