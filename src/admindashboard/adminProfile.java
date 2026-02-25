
package admindashboard;


import config.session;
import javax.swing.JOptionPane;  
import config.config;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;
import admindashboard.adminProfile;
import admindashboard.EditAdminProfile;
import userdashboard.loginForm;





public class adminProfile extends javax.swing.JFrame {

   
    public adminProfile() {
        initComponents();
        setLocationRelativeTo(null);
        loadCurrentAdminInfo(); // ✅ load sessio
        logout.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            logoutAdmin();
        }
    });
    }
    
    
    
      private void loadCurrentAdminInfo() {

        if (session.username == null || session.username.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No admin session found. Please log in again.",
                    "Session Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        editprofile.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        openEditProfile();
    }
});
        
        logout.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        logoutAdmin();
    }
});
        
           Usernamehere11.setText(session.username);

        id3.setText(String.valueOf(session.id));
        fullname33.setText(session.fullname != null ? session.fullname : "N/A");
        username33.setText(session.username != null ? session.username : "N/A");
        email33.setText(session.email != null ? session.email : "N/A");
        phonenumber33.setText(session.phonenumber != null ? session.phonenumber : "N/A");
        password33.setText(session.password != null ? session.password : "******");
    }
      
      private void openEditProfile() {
    EditAdminProfile ep = new EditAdminProfile();
    ep.setVisible(true);
    ep.setLocationRelativeTo(null);
    this.dispose();
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        adminProfile1 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        Usernamehere11 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        Id12 = new javax.swing.JLabel();
        fullnameadmin = new javax.swing.JLabel();
        usernameadmin = new javax.swing.JLabel();
        passwordadmin = new javax.swing.JLabel();
        emailadmin = new javax.swing.JLabel();
        phonenumberadmin = new javax.swing.JLabel();
        Backadmin = new javax.swing.JButton();
        id3 = new javax.swing.JLabel();
        fullname33 = new javax.swing.JLabel();
        phonenumber33 = new javax.swing.JLabel();
        username33 = new javax.swing.JLabel();
        password33 = new javax.swing.JLabel();
        email33 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        editprofile = new javax.swing.JPanel();
        editprouser = new javax.swing.JLabel();
        editP = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        logout = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        log = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setPreferredSize(new java.awt.Dimension(1128, 735));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(1230, 790));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(102, 51, 0));
        jPanel1.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        adminProfile1.setFont(new java.awt.Font("Trebuchet MS", 1, 36)); // NOI18N
        adminProfile1.setForeground(new java.awt.Color(255, 255, 255));
        adminProfile1.setText("ADMIN PROFILE");
        jPanel1.add(adminProfile1, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 20, 260, 50));

        jPanel4.setBackground(new java.awt.Color(153, 102, 0));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Usernamehere11.setBackground(new java.awt.Color(153, 102, 0));
        Usernamehere11.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Usernamehere11.setForeground(new java.awt.Color(255, 255, 255));
        Usernamehere11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Usernamehere11.setText("User Name Here");
        jPanel4.add(Usernamehere11, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 250, 320, 30));

        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/pr.png"))); // NOI18N
        jPanel4.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, 270, 210));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 0, 320, 310));

        Id12.setBackground(new java.awt.Color(255, 255, 255));
        Id12.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Id12.setForeground(new java.awt.Color(255, 255, 255));
        Id12.setText("ID :");
        jPanel1.add(Id12, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 100, 40, 40));

        fullnameadmin.setBackground(new java.awt.Color(255, 255, 255));
        fullnameadmin.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        fullnameadmin.setForeground(new java.awt.Color(255, 255, 255));
        fullnameadmin.setText("Fullname :");
        jPanel1.add(fullnameadmin, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 150, 90, 40));

        usernameadmin.setBackground(new java.awt.Color(255, 255, 255));
        usernameadmin.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        usernameadmin.setForeground(new java.awt.Color(255, 255, 255));
        usernameadmin.setText("Username :");
        jPanel1.add(usernameadmin, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 190, 100, 40));

        passwordadmin.setBackground(new java.awt.Color(255, 255, 255));
        passwordadmin.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        passwordadmin.setForeground(new java.awt.Color(255, 255, 255));
        passwordadmin.setText("Password :");
        jPanel1.add(passwordadmin, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 230, 100, 40));

        emailadmin.setBackground(new java.awt.Color(255, 255, 255));
        emailadmin.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        emailadmin.setForeground(new java.awt.Color(255, 255, 255));
        emailadmin.setText("Email :");
        jPanel1.add(emailadmin, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 100, 60, 40));

        phonenumberadmin.setBackground(new java.awt.Color(255, 255, 255));
        phonenumberadmin.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        phonenumberadmin.setForeground(new java.awt.Color(255, 255, 255));
        phonenumberadmin.setText("PhoneNumber :");
        jPanel1.add(phonenumberadmin, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 150, 140, 40));

        Backadmin.setBackground(new java.awt.Color(102, 51, 0));
        Backadmin.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Backadmin.setForeground(new java.awt.Color(255, 255, 255));
        Backadmin.setText("BACK");
        Backadmin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackadminActionPerformed(evt);
            }
        });
        jPanel1.add(Backadmin, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 250, 220, 50));

        id3.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        id3.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(id3, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 100, 180, 40));

        fullname33.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        fullname33.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(fullname33, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 150, 190, 40));

        phonenumber33.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        phonenumber33.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(phonenumber33, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 150, 160, 40));

        username33.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        username33.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(username33, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 190, 220, 40));

        password33.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        password33.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(password33, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 230, 220, 40));

        email33.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        email33.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(email33, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 100, 230, 40));

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 1240, 310));

        jPanel3.setBackground(new java.awt.Color(102, 51, 0));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 300, 740));

        editprofile.setBackground(new java.awt.Color(153, 102, 0));
        editprofile.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        editprouser.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        editprouser.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/editpro .png"))); // NOI18N
        editprofile.add(editprouser, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 190, 140));

        editP.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        editP.setForeground(new java.awt.Color(0, 0, 0));
        editP.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        editP.setText("EDIT PROFILE");
        editprofile.add(editP, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 170, 250, 30));

        jPanel2.add(editprofile, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 460, 250, 220));

        jPanel7.setBackground(new java.awt.Color(153, 102, 0));
        jPanel7.setForeground(new java.awt.Color(255, 255, 255));
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel2.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 460, 270, 220));

        logout.setBackground(new java.awt.Color(153, 102, 0));
        logout.setForeground(new java.awt.Color(255, 255, 255));
        logout.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/logout.png"))); // NOI18N
        logout.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 190, 140));

        log.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        log.setForeground(new java.awt.Color(0, 0, 0));
        log.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        log.setText("LOG OUT");
        logout.add(log, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 170, 250, 30));

        jPanel2.add(logout, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 460, 250, 220));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1240, 740));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BackadminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackadminActionPerformed
      admindashboard dashboard = new admindashboard();
    dashboard.setVisible(true);
    dashboard.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_BackadminActionPerformed

    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(adminProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(adminProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(adminProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(adminProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new adminProfile().setVisible(true);
            }
        });
    }
    
    private void logoutAdmin() {
    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to log out?",
            "Logout",
            JOptionPane.YES_NO_OPTION);

    if (confirm == JOptionPane.YES_OPTION) {

        // clear session
        session.username = null;
        session.fullname = null;
        session.email = null;
        session.phonenumber = null;
        session.password = null;
        session.id = 0;

        JOptionPane.showMessageDialog(this, "Logged out successfully!");

        // go back to login form
      loginForm lf = new loginForm();
lf.setVisible(true);
lf.setLocationRelativeTo(null);
this.dispose();
    }
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Backadmin;
    private javax.swing.JLabel Id12;
    private javax.swing.JLabel Usernamehere11;
    private javax.swing.JLabel adminProfile1;
    private javax.swing.JLabel editP;
    private javax.swing.JPanel editprofile;
    private javax.swing.JLabel editprouser;
    private javax.swing.JLabel email33;
    private javax.swing.JLabel emailadmin;
    private javax.swing.JLabel fullname33;
    private javax.swing.JLabel fullnameadmin;
    private javax.swing.JLabel id3;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JLabel log;
    private javax.swing.JPanel logout;
    private javax.swing.JLabel password33;
    private javax.swing.JLabel passwordadmin;
    private javax.swing.JLabel phonenumber33;
    private javax.swing.JLabel phonenumberadmin;
    private javax.swing.JLabel username33;
    private javax.swing.JLabel usernameadmin;
    // End of variables declaration//GEN-END:variables
}
