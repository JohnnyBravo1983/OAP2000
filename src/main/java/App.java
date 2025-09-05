package team2.oap2000;

import team2.oap2000.views.LoginPanel;
import javax.swing.SwingUtilities;

/**
 * The App class contains the main entry point for the application.
 * This class is responsible for initiating the application's user interface
 * by launching the LoginPanel.
 * <p>
 * It ensures that the LoginPanel is started on the Event Dispatch Thread (EDT),
 * which is the proper way to launch a Swing application. The EDT is a
 * background
 * thread used by Swing to handle all updates to the user interface, ensuring
 * thread-safe operations.
 * <p>
 * Usage:
 * 
 * <pre>
 * java com.oap200.app.App
 * </pre>
 * 
 * @since 1.0
 * @author Sindre Simarud Novi
 */
public class App {

	/**
	 * The main method is the entry point for the application. It creates and
	 * displays
	 * the LoginPanel using SwingUtilities.invokeLater to ensure GUI updates are
	 * handled correctly on the EDT.
	 *
	 * @param args Command line arguments (not used in this application).
	 */
	public static void main(String[] args) {
		// Launch the LoginPanel on the Event Dispatch Thread
		SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				new LoginPanel().setVisible(true);
			}
		});
	}
}
