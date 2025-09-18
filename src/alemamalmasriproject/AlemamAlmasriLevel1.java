/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package alemamalmasriproject;

import alemamalmasriproject.Classes.Generalclasses.AlemamAlmasriPlayer;
import alemamalmasriproject.Classes.LinkedList.AlemamAlmasriLinkedList;
import alemamalmasriproject.Classes.LinkedList.AlemamAlmasriLinkedList.sLinkedlist;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.Icon;
import javax.swing.Timer;

/**
 *
 * @author Administrator
 */
public class AlemamAlmasriLevel1 extends javax.swing.JFrame {

    AlemamAlmasriPlayer player;
    sLinkedlist map;

    int countofsix = 0;
    String way = "right";
    int currentsteps;
    public static String name;
    // Temp variable for diceimages imgs
    int temp1;
    Clip clip;

    public AlemamAlmasriLevel1(String name) {
        initComponents();
        this.name = name;
        Dotcont.setBackground(new Color(252, 250, 250, 1));
        // For Content panel
//        Content.setBackground(new Color(145, 46, 46, 180));
        Tossiebutton.setEnabled(false);
        diceimg1.setVisible(false);
        System.out.println("THe name is : " + this.name);
    }

    public void moveToRight(int step) {
        for (int i = 1; i <= step; i++) {

            Timer timer = new Timer(200 * i, new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    Dotcont.setLocation(Dotcont.getX() + 90, Dotcont.getY());

                    ((Timer) e.getSource()).stop();
                }
            });
            timer.start();
        }
    }

    public void moveToLeft(int step) {
        for (int i = 1; i <= step; i++) {

            Timer timer = new Timer(200 * i, new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    Dotcont.setLocation(Dotcont.getX() - 90, Dotcont.getY());

                    ((Timer) e.getSource()).stop();
                }
            });
            timer.start();
        }
    }

    public void moveToTop() {

        Timer timer = new Timer(200, new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                Dotcont.setLocation(Dotcont.getX(), Dotcont.getY() - 80);

                ((Timer) e.getSource()).stop();
            }
        });
        timer.start();

    }

    public void movesteps(int steps) {
        if (countofsix % 6 == 0 && currentsteps != 0 && countofsix != 0) {
            moveToTop();
            currentsteps--;
            countofsix++;
            if (way.equals("left")) {
                way = "right";
            } else {
                way = "left";
            }
        } else {
            if (way.equals("left") && currentsteps != 0) {
                moveToLeft(1);
                countofsix++;
            } else if (currentsteps != 0) {
                moveToRight(1);
                countofsix++;
            }
            currentsteps--;
        }
    }

    public void saveToFile(String name, int score) {
        try {
            BufferedWriter wr = new BufferedWriter(new FileWriter("C:\\Users\\Administrator\\Documents\\NetBeansProjects\\AlemamAlmasriProject\\src\\alemamalmasriproject\\Classes\\Generalclasses\\score.txt", true));
            wr.write("\n" + name + ", leve11, " + player.points);
            wr.close();
        } catch (Exception e) {
            System.out.println("THere is an error in file operations !");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        Dotcont = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        Content = new javax.swing.JPanel();
        startbutton = new javax.swing.JButton();
        Tossiebutton = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        diceimg1 = new javax.swing.JLabel();
        diceimg2 = new javax.swing.JLabel();
        dicevalue = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        totalscore = new javax.swing.JTextField();
        tot = new javax.swing.JLabel();
        nowscore = new javax.swing.JTextField();
        scoreh = new javax.swing.JLabel();
        pointerOnSpot = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel3.setOpaque(false);
        jPanel3.setPreferredSize(new java.awt.Dimension(1300, 720));
        jPanel3.setLayout(null);

        Dotcont.setLayout(null);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/alemamalmasriproject/Imagges/Dot50x50.png"))); // NOI18N
        Dotcont.add(jLabel1);
        jLabel1.setBounds(10, 0, 60, 70);

        jPanel3.add(Dotcont);
        Dotcont.setBounds(80, 540, 70, 70);

        Content.setBackground(new java.awt.Color(203, 165, 96));
        Content.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        Content.setLayout(null);

        startbutton.setBackground(new java.awt.Color(51, 51, 0));
        startbutton.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        startbutton.setText("START !");
        startbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                startbuttonActionPerformed(evt);
            }
        });
        Content.add(startbutton);
        startbutton.setBounds(280, 250, 130, 67);

        Tossiebutton.setBackground(new java.awt.Color(51, 51, 0));
        Tossiebutton.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        Tossiebutton.setText("TOSS");
        Tossiebutton.setAlignmentX(2.0F);
        Tossiebutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TossiebuttonActionPerformed(evt);
            }
        });
        Content.add(Tossiebutton);
        Tossiebutton.setBounds(50, 250, 120, 67);

        jPanel4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 255, 255), 2, true));
        jPanel4.setMinimumSize(new java.awt.Dimension(370, 100));
        jPanel4.setPreferredSize(new java.awt.Dimension(363, 109));

        diceimg1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/alemamalmasriproject/Imagges/dice2.png"))); // NOI18N

        diceimg2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/alemamalmasriproject/Imagges/dice1.png"))); // NOI18N

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(diceimg1, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(diceimg2)
                .addContainerGap(87, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(diceimg1, javax.swing.GroupLayout.DEFAULT_SIZE, 132, Short.MAX_VALUE)
                    .addComponent(diceimg2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(8, Short.MAX_VALUE))
        );

        Content.add(jPanel4);
        jPanel4.setBounds(50, 30, 150, 150);

        dicevalue.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        dicevalue.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        dicevalue.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 255, 255), 3, true));
        dicevalue.setPreferredSize(new java.awt.Dimension(80, 22));
        Content.add(dicevalue);
        dicevalue.setBounds(350, 70, 80, 70);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(102, 0, 0));
        jLabel3.setText("Dice value is : ");
        Content.add(jLabel3);
        jLabel3.setBounds(230, 90, 110, 40);

        totalscore.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        totalscore.setForeground(new java.awt.Color(0, 0, 0));
        totalscore.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        totalscore.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 255, 255), 3, true));
        totalscore.setPreferredSize(new java.awt.Dimension(80, 22));
        Content.add(totalscore);
        totalscore.setBounds(350, 420, 80, 70);

        tot.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        tot.setForeground(new java.awt.Color(51, 51, 0));
        tot.setText("Total Score : ");
        Content.add(tot);
        tot.setBounds(250, 450, 93, 22);

        nowscore.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        nowscore.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        nowscore.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 255, 255), 3, true));
        nowscore.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nowscoreActionPerformed(evt);
            }
        });
        Content.add(nowscore);
        nowscore.setBounds(130, 420, 80, 70);

        scoreh.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        scoreh.setForeground(new java.awt.Color(102, 51, 0));
        scoreh.setText("Score here : ");
        Content.add(scoreh);
        scoreh.setBounds(30, 450, 87, 22);

        pointerOnSpot.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        pointerOnSpot.setForeground(new java.awt.Color(102, 51, 0));
        pointerOnSpot.setText("Pointer on spot : ");
        Content.add(pointerOnSpot);
        pointerOnSpot.setBounds(20, 540, 160, 20);

        jPanel3.add(Content);
        Content.setBounds(780, 90, 460, 590);

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/alemamalmasriproject/Imagges/Bklevel1.png"))); // NOI18N
        jLabel2.setOpaque(true);
        jPanel3.add(jLabel2);
        jLabel2.setBounds(0, 0, 1280, 720);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 1280, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 6, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public void translatedice() {

//    JLabel diceimg2 = new JPanel();
//    diceimgpanel.add(diceimg2);
        int temp = 1;

        int i = 0;
        for (i = 1; i <= 6; i++) {

            Timer timer = new Timer(100 * i, new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    if (temp1 % 2 == 0) {
                        diceimg1.setVisible(true);
                        diceimg2.setVisible(false);
                    } else {
                        diceimg2.setVisible(true);
                        diceimg1.setVisible(false);

                    }
                    temp1++;
                    ((Timer) e.getSource()).stop();
                }
            });
            timer.start();
        }
    }

    public void soundon(String str) throws UnsupportedAudioFileException, LineUnavailableException, IOException {

        Scanner scanner = new Scanner(System.in);

        File file = new File(str);
        AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
        clip = AudioSystem.getClip();
        clip.open(audioStream);

        clip.start();

    }


    private void startbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_startbuttonActionPerformed
        startbutton.setVisible(false);
        // Change size of Tossie button
        Tossiebutton.setBounds(Tossiebutton.getX(), Tossiebutton.getY(), 350, 68);
        // Make tossie button is visible 
        Tossiebutton.setEnabled(true);
        player = new AlemamAlmasriPlayer(this.name);
        map = new sLinkedlist(36);
        map.generateSpots();
        map.fillSpotsRandomly();
        map.traverse();

        try {
            soundon("C:\\Users\\Administrator\\Documents\\NetBeansProjects\\AlemamAlmasriProject\\src\\alemamalmasriproject\\Imagges\\relaxing-guitar-loop-v5-245859.wav");
        } catch (UnsupportedAudioFileException ex) {
            Logger.getLogger(AlemamAlmasriLevel1.class.getName()).log(Level.SEVERE, null, ex);
        } catch (LineUnavailableException ex) {
            Logger.getLogger(AlemamAlmasriLevel1.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AlemamAlmasriLevel1.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_startbuttonActionPerformed
    public void diceSound() throws UnsupportedAudioFileException, LineUnavailableException, IOException {
        Timer timer = new Timer(200, new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                try {
                    soundon("C:\\Users\\Administrator\\Documents\\NetBeansProjects\\AlemamAlmasriProject\\src\\alemamalmasriproject\\Imagges\\Dicesound1");
                } catch (UnsupportedAudioFileException ex) {
                    Logger.getLogger(AlemamAlmasriLevel1.class.getName()).log(Level.SEVERE, null, ex);
                } catch (LineUnavailableException ex) {
                    Logger.getLogger(AlemamAlmasriLevel1.class.getName()).log(Level.SEVERE, null, ex);
                } catch (IOException ex) {
                    Logger.getLogger(AlemamAlmasriLevel1.class.getName()).log(Level.SEVERE, null, ex);
                }
                ((Timer) e.getSource()).stop();
            }
        });
        timer.start();

    }

    public void showwiner() {
        this.dispose();
        AlemamAlmasriWiner w = new AlemamAlmasriWiner(name);
        w.setVisible(true);
    }

    public void finishthegame() {
        Timer timer = new Timer(2000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                System.out.println("Game is finished!");
                System.out.println("Pointer place is : " + map.pointer.place);
                pointerOnSpot.setText("Pointer on spot : " + map.pointer.place);
                showwiner();
                ((Timer) e.getSource()).stop();
            }
        });
        timer.start();
        map.moveuntilend();
        saveToFile(this.name, map.pointer.point);
                moveToLeft(36 - countofsix + 1);
                clip.close();

    }
    private void TossiebuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TossiebuttonActionPerformed
        try {
            // Function for sound :
            diceSound();
        } catch (UnsupportedAudioFileException ex) {
            Logger.getLogger(AlemamAlmasriLevel1.class.getName()).log(Level.SEVERE, null, ex);
        } catch (LineUnavailableException ex) {
            Logger.getLogger(AlemamAlmasriLevel1.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AlemamAlmasriLevel1.class.getName()).log(Level.SEVERE, null, ex);
        }
        int num = (int) (Math.random() * 6) + 1; // 5
        System.out.println("The dice number is : " + num);

        // Check if the user finished, reachts to the end
        if (player.place + num >= map.numberOfSpots) {
            finishthegame();
        } else {
            currentsteps = num;
            for (int i = 1; i <= num; i++) {
                Timer timer = new Timer(200 * i, new ActionListener() {
                    public void actionPerformed(ActionEvent e) {

                        movesteps(num);
                        ((Timer) e.getSource()).stop();
                    }
                });
                timer.start();
            }
            map.moveforward(num);
            // Changing values
            player.move(num);                                      // change number of the place
            player.changepoints(map.pointer.point); // adding the box he won
            System.out.println("Pointer place is : " + map.pointer.place);
        }
        totalscore.setText("" + player.points);
        nowscore.setText("" + map.pointer.point);
        dicevalue.setText("" + num);
        pointerOnSpot.setText("Pointer on spot : " + map.pointer.place);

        translatedice();

    }//GEN-LAST:event_TossiebuttonActionPerformed

    private void nowscoreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nowscoreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nowscoreActionPerformed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(AlemamAlmasriLevel1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AlemamAlmasriLevel1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AlemamAlmasriLevel1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AlemamAlmasriLevel1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AlemamAlmasriLevel1(name).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Content;
    private javax.swing.JPanel Dotcont;
    private javax.swing.JButton Tossiebutton;
    private javax.swing.JLabel diceimg1;
    private javax.swing.JLabel diceimg2;
    private javax.swing.JTextField dicevalue;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JTextField nowscore;
    private javax.swing.JLabel pointerOnSpot;
    private javax.swing.JLabel scoreh;
    private javax.swing.JButton startbutton;
    private javax.swing.JLabel tot;
    private javax.swing.JTextField totalscore;
    // End of variables declaration//GEN-END:variables
}
