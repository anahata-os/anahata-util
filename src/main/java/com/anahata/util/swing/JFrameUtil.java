package com.anahata.util.swing;

import java.awt.EventQueue;
import javax.swing.JFrame;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * Helpers for frames.
 * 
 * @author Robert Nagajek
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class JFrameUtil {
    
    
    /**
     * Show a JFrame centered. It is invoked on the event queue.
     * 
     * @param jframe The JFrame to show.
     */
    public static void showCentered(JFrame jframe) {
        EventQueue.invokeLater(new JFrameRunner(jframe));
    }
    
    /**
     * Shows the centered JFrame.
     */
    private static final class JFrameRunner implements Runnable {
        /**
         * The JFrame.
         */
        private JFrame jframe;
        
        /**
         * Default constructor.
         * @param jframe  the jframe
         */
        private JFrameRunner(JFrame jframe) {
            this.jframe = jframe;
        }
        
        @Override
        public void run() {
            jframe.setVisible(true);
            jframe.setLocationRelativeTo(null);
        }
    }
}
