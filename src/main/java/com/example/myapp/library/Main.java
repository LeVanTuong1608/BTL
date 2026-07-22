package com.example.myapp.library;

import com.example.myapp.library.util.DemoDataInitializer;
import com.example.myapp.library.view.LoginFrame;

public class Main {
    public static void main(String[] args) {
        DemoDataInitializer.initialize();
        javax.swing.SwingUtilities.invokeLater(LoginFrame::new);
    }
}
