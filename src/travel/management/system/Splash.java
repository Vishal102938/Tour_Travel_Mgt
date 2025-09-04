package travel.management.system;

import javax.swing.*;
import java.awt.*;

public class Splash extends JFrame implements Runnable{
    Thread thread;
    Splash(){
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/splash.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1200,600,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image);
        setVisible(true);
        thread = new Thread(this);
        thread.start();
       
    }
    
    public void run(){
        try{
            Thread.sleep(7000);
            setVisible(false);
        } catch(Exception e){
            System.out.println(e);
        }
    }
    
    public static void main(String[] args){
        Splash frame = new Splash();
        
        int i;
        int x=1;
        for(i=2; i<=600; i+=10, x+=7){
            frame.setLocation(700 - ((i+x)/2), 300 - (i/2));
            frame.setSize(i+x,i);
            try{
                Thread.sleep(10);
            }catch(Exception e){}
        }
    }
}
   
        
   