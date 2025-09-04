
package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BookHotel extends JFrame implements ActionListener{
    
    Choice chotel, cac,cfood;
    JTextField tfpersons,tfdays;
    String username;
    JLabel labelusername,labelid,labelnumber,labelphone,labelprice;
    JButton checkprice,bookpackage,back;
    
    BookHotel(String username){
        this.username = username;
        setBounds(280,50,1000,600);
        setLayout(null);
        
        getContentPane().setBackground(Color.WHITE);
        JLabel text = new JLabel("Book Hotel");
        text.setBounds(100,10,200,30);
        text.setFont(new Font("tahoma",Font.BOLD,20));
        add(text);
        
        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(30,70,100,20);
        lblusername.setFont(new Font("tahoma",Font.PLAIN,16));
        add(lblusername);
        
        labelusername = new JLabel();
        labelusername.setBounds(250,70,100,20);
        labelusername.setFont(new Font("tahoma",Font.PLAIN,16));
        add(labelusername);
        
        JLabel lblpackage = new JLabel("Select Hotel");
        lblpackage.setFont(new Font("tahoma",Font.PLAIN,16));
        lblpackage.setBounds(30,110,150,20);
        add(lblpackage);
        
        chotel = new Choice();
        chotel.setBounds(250,110,130,25);
        add(chotel);
        
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from hotel");
            while(rs.next()){
                chotel.add(rs.getString("name"));
            }
        } catch(Exception e){
            e.printStackTrace();
        }
        
        JLabel lblpersons = new JLabel("Total Persons");
        lblpersons.setFont(new Font("tahoma",Font.PLAIN,16));
        lblpersons.setBounds(30,150,200,25);
        add(lblpersons);
        
        tfpersons = new JTextField();
        tfpersons.setBounds(250,150,130,25);
        add(tfpersons);
        
        JLabel lbldays = new JLabel("No. of Days");
        lbldays.setFont(new Font("tahoma",Font.PLAIN,16));
        lbldays.setBounds(30,190,200,25);
        add(lbldays);
        
        tfdays = new JTextField();
        tfdays.setBounds(250,190,130,25);
        add(tfdays);
        
        JLabel lblac = new JLabel("AC / Non-AC");
        lblac.setFont(new Font("tahoma",Font.PLAIN,16));
        lblac.setBounds(30,230,130,25);
        add(lblac);
        
        cac = new Choice();
        cac.add("AC");
        cac.add("Non-AC");
        cac.setBounds(250,230,130,20);
        add(cac);
        
        JLabel lblfood = new JLabel("Food included");
        lblfood.setFont(new Font("tahoma",Font.PLAIN,16));
        lblfood.setBounds(30,270,200,25);
        add(lblfood);
        
        cfood = new Choice();
        cfood.add("Yes");
        cfood.add("No");
        cfood.setBounds(250,270,130,20);
        add(cfood);
        
        JLabel lblid = new JLabel("Id");
        lblid.setFont(new Font("tahoma",Font.PLAIN,16));
        lblid.setBounds(30,310,150,25);
        add(lblid);
        
        labelid = new JLabel();
        labelid.setBounds(250,310,200,25);
        add(labelid);
        
        JLabel lblnumber = new JLabel("Number");
        lblnumber.setBounds(30,350,150,25);
        lblnumber.setFont(new Font("tahoma",Font.PLAIN,16));
        add(lblnumber);
        
        labelnumber = new JLabel();
        labelnumber.setBounds(250,350,200,25);
        add(labelnumber);
        
        JLabel lbphone = new JLabel("Phone");
        lbphone.setFont(new Font("tahoma",Font.PLAIN,16));
        lbphone.setBounds(30,390,200,25);
        add(lbphone);
        
        labelphone = new JLabel();
        labelphone.setBounds(250,390,200,25);
        add(labelphone);
        
        JLabel lbltotal = new JLabel("Total Price");
        lbltotal.setBounds(30,430,150,25);
        lbltotal.setFont(new Font("tahoma",Font.PLAIN,16));
        add(lbltotal);
        
        labelprice = new JLabel();
        labelprice.setBounds(250,430,200,25);
        add(labelprice);
        
        try{
            Conn c = new Conn();
            String query = "select * from customer where username = '"+username+"'";
            ResultSet rs = c.s.executeQuery(query);
            
            while(rs.next()){
                labelusername.setText(rs.getString("username"));
                labelid.setText(rs.getString("id"));
                labelnumber.setText(rs.getString("number"));
                labelphone.setText(rs.getString("phone"));
            
            }
        } catch(Exception e){
            e.printStackTrace();
        }
        
        checkprice = new JButton("Check Price");
        checkprice.setForeground(Color.WHITE);
        checkprice.setBackground(Color.BLACK);
        checkprice.setBounds(60,490,120,25);
        checkprice.addActionListener(this);
        add(checkprice);
        
        bookpackage = new JButton("Book Hotel");
        bookpackage.setForeground(Color.WHITE);
        bookpackage.setBackground(Color.BLACK);
        bookpackage.setBounds(200,490,120,25);
        bookpackage.addActionListener(this);
        add(bookpackage);
        
        back = new JButton("Back");
        back.setForeground(Color.WHITE);
        back.setBackground(Color.BLACK);
        back.setBounds(340,490,120,25);
        back.addActionListener(this);
        add(back);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/book.jpg"));
        Image i2 = i1.getImage().getScaledInstance(600,400,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel i12 = new JLabel(i3);
        i12.setBounds(430,50,600,400);
        add(i12);
        
        setVisible(true);
                
    }
    @Override
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == checkprice){
            try{
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery("select * from hotel where name='"+chotel.getSelectedItem()+"'");
                while(rs.next()){
                    int cost = Integer.parseInt(rs.getString("costperperson"));
                    int food = Integer.parseInt(rs.getString("foodincluded"));
                    int ac = Integer.parseInt(rs.getString("acroom"));
                    
                    int persons = Integer.parseInt(tfpersons.getText());
                    int days = Integer.parseInt(tfdays.getText());
                    
                    String acselected = cac.getSelectedItem();
                    String foodselected = cfood.getSelectedItem();
                    
                    if(persons * days >0){
                        int total = 0;
                        total += acselected.equals("AC") ? ac : 0;
                        total += foodselected.equals("Yes") ? food : 0;
                        total += cost;
                        total = total *persons *days;
                        labelprice.setText("Rs " + total);
                    } else{
                        JOptionPane.showMessageDialog(null, "Please enter a valid number");
                    }
                }
            }catch(Exception e){
                e.printStackTrace();
            }
        } else if(ae.getSource() == bookpackage){
            try{
                Conn c = new Conn();
                c.s.executeUpdate("insert into bookhotel values('"+labelusername.getText()+"', '"+chotel.getSelectedItem()+"', '"+tfpersons.getText()+"','"+tfdays.getText()+"','"+cac.getSelectedItem()+"','"+cfood.getSelectedItem()+"', '"+labelid.getText()+"','"+labelnumber.getText()+"', '"+labelphone.getText()+"','"+labelprice.getText()+"')");
                JOptionPane.showMessageDialog(null, "Hotel Booked Successfully");
                setVisible(false);
            } catch(Exception e){
                e.printStackTrace();
            }
        } else{
            setVisible(false);
        }
    }
    public static void main(String[] args){
        new BookHotel("Vishal12");
    }
}
