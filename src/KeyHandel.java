import java.awt.event.*;
import java.awt.*;

public class KeyHandel implements MouseMotionListener, MouseListener {

	// Facade Pattern - mouse input goes through the Facade
	private GameFacade gameFacade;

	public KeyHandel(GameFacade gameFacade) {
		this.gameFacade = gameFacade;
	}

	public void mouseClicked(MouseEvent e) {
		
	}
	
	public void mouseEntered(MouseEvent e) {
		
	}

	public void mouseExited(MouseEvent e) {
	
	}
	
	public void mousePressed(MouseEvent e) {
		gameFacade.handleClick(e.getButton()); // kuleleri seçme
	}
	
	public void mouseReleased(MouseEvent e) {
		
	}
	
	public void mouseDragged(MouseEvent e) { // kuleleri sürükleme
		gameFacade.moveMouse(new Point((e.getX()) + ((Frame.size.width - Screen.myWidth)/2), (e.getY()) + ((Frame.size.height - (Screen.myHeight))-(Frame.size.width - Screen.myWidth)/2)));
	}
	
	public void mouseMoved(MouseEvent e) { // kuleleri ve shoptaki slotları seçme ve görme
		gameFacade.moveMouse(new Point((e.getX()) - ((Frame.size.width - Screen.myWidth)/2), (e.getY()) - ((Frame.size.height - (Screen.myHeight))-(Frame.size.width - Screen.myWidth)/2)));
	}
	
}
