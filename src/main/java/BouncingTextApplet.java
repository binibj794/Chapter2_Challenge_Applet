import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Dimension;

// The class name must match the filename (BouncingTextApplet.java)
public class BouncingTextApplet extends Applet implements Runnable {
    
    // 1. Instance Variables
    private Thread animator; // The thread for animation
    private String nameText; // The text to display (your name)
    private int xPos = 10;   // The current x-coordinate for the text
    private int xStep = 5;   // How many pixels to move per frame
    private Dimension size;  // The size of the applet window

    // 2. init() Method: Setup
    // Called once when the applet is loaded
    @Override
    public void init() {
        // Set the size and background color
        size = getSize();
        setBackground(Color.BLUE); // Set background to blue
        
        // Initialize the String with your name
        nameText = "Your Name Here - Applet!"; 
        
        // Optional: Set foreground color for the text
        setForeground(Color.YELLOW); 
    }

    // 3. start() Method: Thread creation
    // Called when the applet starts or is resumed
    @Override
    public void start() {
        // Create and start a new thread (this refers to the Applet instance, 
        // which implements Runnable)
        if (animator == null) {
            animator = new Thread(this);
            animator.start();
        }
    }

    // 4. stop() Method: Thread termination
    // Called when the applet is paused or stopped
    @Override
    public void stop() {
        // Stop the thread
        animator = null;
    }

    // 5. run() Method: The thread's code (Animation logic)
    @Override
    public void run() {
        // Use a while loop to forever:
        // 'Thread.currentThread() == animator' is a safer way to check if the thread is active
        while (Thread.currentThread() == animator) {
            
            // a. Update the x-coordinate of your text.
            xPos += xStep;

            // b. If the text hits the right edge, reset its position.
            // Check if the left edge of the text is past the right edge of the applet.
            // A more precise check would involve text width, but this is simple:
            if (xPos > size.width) {
                xPos = 10; // Reset to near the left edge
            }

            // c. Call repaint() to request the browser to redraw the screen.
            repaint();

            try {
                // d. Use Thread.sleep(100) to pause the animation for 100 milliseconds.
                Thread.sleep(100); 
            } catch (InterruptedException e) {
                // If the sleep is interrupted, stop the loop.
                break;
            }
        }
    }

    // 6. paint(Graphics g) Method: Drawing the content
    // Called automatically after repaint() or when the applet needs redrawing
    @Override
    public void paint(Graphics g) {
        // Use g.drawString() to draw your text at the current x-coordinate.
        // We use an arbitrary y-coordinate (e.g., 50) to keep it visible.
        g.drawString(nameText, xPos, 50);
    }
}