package packOne;

import java.awt.event.ActionListener;

public class ItemCarte implements GameItem {

	private ActionListener listener;

    @SuppressWarnings("unused")
	public ItemCarte(PanelImagineFull mainPanel) {
        // Definim ce se întâmplă când dai click pe carte
        this.listener = e -> {
            System.out.println("Acțiune ItemCarte: Citesti .");
            
            // 1. Punem imaginea corespunzatoare
            mainPanel.setImage("/packOne/carte.gif");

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
        return "/packOne/Frame_4.png"; 
    }

    @Override
    public String getDescription() { 
        return "Biblia?"; 
    }

    @Override
    public int getId() { 
        return 4; 
    }

    @Override
    public void performAction() {
        System.out.println("S-a generat un item: carte");
    }

    @Override
    public ActionListener getActionListener() {
        return listener;
    }

}
