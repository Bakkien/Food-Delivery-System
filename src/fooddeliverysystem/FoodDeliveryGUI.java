package fooddeliverysystem;

import java.awt.Font;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.JTable;

public class FoodDeliveryGUI extends javax.swing.JFrame {

    private Queue queue = new Queue();
    private Order order = new Order();
    private int selectedFoodRow, selectedBeverageRow, foodQuantity, beverageQuantity;
    private double foodPrice, totalFoodPrice, beveragePrice, totalBeveragePrice;
    private DefaultListModel<String> modelProcess = new DefaultListModel<>(), modelPickUp = new DefaultListModel<>();
    private List<String> deliveredList = new ArrayList();

    public FoodDeliveryGUI() {
        initComponents();
        
        jPanel2.setVisible(false);
        jPanel3.setVisible(false);

        //set components enabled false in case having input error
        sFoodQuantity.setEnabled(false);
        sBeverageQuantity.setEnabled(false);
        tfCustomerName.setEnabled(false);
        taCustomerAddress.setEnabled(false);
        btnAdd.setEnabled(false);
        btnView.setEnabled(false);

        //set the JList model
        lstProcess.setModel(modelProcess);
        lstPickUp.setModel(modelPickUp);

        //model Process and model Pick Up are empty so set components enabled false
        btnComplete.setEnabled(false);
        btnDelivery.setEnabled(false);
    }

    private void handleTableMouseClicked(JTable menu, JLabel lblName, JSpinner sQuantity) {
        int selectedRow = menu.getSelectedRow();
        //auto change
        lblName.setText(menu.getValueAt(selectedRow, 0).toString());//get the food name from FoodMenu row (selected) column 0
        sQuantity.setValue(1);//manual set food quantity as 1
        //once the FoodMenu clicked, the components will set enabled true
        sQuantity.setEnabled(true);
        tfCustomerName.setEnabled(true);
        taCustomerAddress.setEnabled(true);
        btnAdd.setEnabled(true);
    }

    private String decimalFormat(double price) {
        return String.format("%.2f", price);
    }

    //display error
    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Invalid Order", JOptionPane.ERROR_MESSAGE);
    }
    
    private void reset(){
        FoodMenu.clearSelection();
        BeverageMenu.clearSelection();

        lblFoodName.setText("");
        sFoodQuantity.setValue(1);
        sFoodQuantity.setEnabled(false);
        lblFoodPrice.setText("RM");
        totalFoodPrice = 0.0;

        lblBeverageName.setText("");
        sBeverageQuantity.setValue(1);
        sBeverageQuantity.setEnabled(false);
        lblBeveragePrice.setText("RM");
        totalBeveragePrice = 0.0;

        tfCustomerName.setText("");
        tfCustomerName.setEnabled(false);
        taCustomerAddress.setText("");
        taCustomerAddress.setEnabled(false);

        btnAdd.setEnabled(false);
        if (queue.isEmpty()) {
            btnView.setEnabled(false);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        BeverageMenu = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        FoodMenu = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        lblFoodPrice = new javax.swing.JLabel();
        lblBeveragePrice = new javax.swing.JLabel();
        sBeverageQuantity = new javax.swing.JSpinner();
        sFoodQuantity = new javax.swing.JSpinner();
        tfCustomerName = new javax.swing.JTextField();
        jScrollPane3 = new javax.swing.JScrollPane();
        taCustomerAddress = new javax.swing.JTextArea();
        btnAdd = new javax.swing.JButton();
        btnView = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        btnCancelOrder = new javax.swing.JButton();
        lblFoodName = new javax.swing.JLabel();
        lblBeverageName = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        lstProcess = new javax.swing.JList<>();
        jScrollPane5 = new javax.swing.JScrollPane();
        lstPickUp = new javax.swing.JList<>();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        btnComplete = new javax.swing.JButton();
        btnDelivery = new javax.swing.JButton();
        btnReport = new javax.swing.JButton();
        btnCancelView = new javax.swing.JButton();
        jLabel15 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 153, 153));
        setPreferredSize(new java.awt.Dimension(710, 510));

        jPanel1.setBackground(new java.awt.Color(255, 255, 153));
        jPanel1.setName(""); // NOI18N
        jPanel1.setPreferredSize(new java.awt.Dimension(710, 510));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Perpetua", 3, 28)); // NOI18N
        jLabel2.setText("WELCOME TO");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 30, -1, 40));

        jLabel1.setFont(new java.awt.Font("Gloucester MT Extra Condensed", 1, 60)); // NOI18N
        jLabel1.setText("FOOD DELIVERY SERVICE");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 60, 500, -1));

        jButton1.setBackground(new java.awt.Color(255, 153, 51));
        jButton1.setFont(new java.awt.Font("Tw Cen MT Condensed Extra Bold", 0, 36)); // NOI18N
        jButton1.setText("Add Order");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 150, 230, 70));

        jButton2.setBackground(new java.awt.Color(255, 153, 0));
        jButton2.setFont(new java.awt.Font("Tw Cen MT Condensed Extra Bold", 0, 36)); // NOI18N
        jButton2.setText("View Order");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 250, 230, 70));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/gui1.png"))); // NOI18N
        jPanel1.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(-320, -360, 1050, 840));

        jPanel2.setPreferredSize(new java.awt.Dimension(710, 510));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        BeverageMenu.setFont(new java.awt.Font("Centaur", 0, 14)); // NOI18N
        BeverageMenu.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"Milo", "15", "3.00"},
                {"Teh O Ais", "12", "1.50"},
                {"Kopi O", "26", "2.40"},
                {"Watermelon Juice", "30", "6.00"},
                {"Sirap", "23", "2.50"},
                {"Chinese Tea", "40", "0.60"},
                {"Orange Juice", "33", "6.00"}
            },
            new String [] {
                "Name", "Quantity", "Price (RM)"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        BeverageMenu.setPreferredSize(new java.awt.Dimension(105, 140));
        BeverageMenu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BeverageMenuMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(BeverageMenu);
        if (BeverageMenu.getColumnModel().getColumnCount() > 0) {
            BeverageMenu.getColumnModel().getColumn(1).setPreferredWidth(0);
            BeverageMenu.getColumnModel().getColumn(2).setPreferredWidth(0);
        }

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 60, 290, 90));

        FoodMenu.setFont(new java.awt.Font("Centaur", 0, 14)); // NOI18N
        FoodMenu.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"Nasi Lemak", "15", "3.50"},
                {"Roti Canai", "7", "2.00"},
                {"Maggi Goreng", "23", "6.00"},
                {"Nasi Goreng", "34", "6.00"},
                {"Pizza", "30", "12.00"},
                {"Pasta", "20", "10.70"},
                {"Burger", "25", "7.00"}
            },
            new String [] {
                "Name", "Quantity", "Price (RM)"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        FoodMenu.setPreferredSize(new java.awt.Dimension(105, 140));
        FoodMenu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                FoodMenuMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(FoodMenu);
        if (FoodMenu.getColumnModel().getColumnCount() > 0) {
            FoodMenu.getColumnModel().getColumn(1).setResizable(false);
            FoodMenu.getColumnModel().getColumn(1).setPreferredWidth(0);
            FoodMenu.getColumnModel().getColumn(2).setResizable(false);
            FoodMenu.getColumnModel().getColumn(2).setPreferredWidth(0);
        }

        jPanel2.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 60, 290, 90));

        jLabel4.setFont(new java.awt.Font("Sitka Subheading", 1, 15)); // NOI18N
        jLabel4.setText("Food Name:");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 160, -1, -1));

        jLabel5.setFont(new java.awt.Font("Sitka Subheading", 1, 15)); // NOI18N
        jLabel5.setText("Food Quantity:");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 190, -1, -1));

        jLabel6.setFont(new java.awt.Font("Sitka Subheading", 1, 15)); // NOI18N
        jLabel6.setText("Food Price:");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 220, -1, -1));

        jLabel7.setFont(new java.awt.Font("Sitka Subheading", 1, 15)); // NOI18N
        jLabel7.setText("Beverage Name:");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 160, -1, -1));

        jLabel8.setFont(new java.awt.Font("Sitka Subheading", 1, 15)); // NOI18N
        jLabel8.setText("Beverage Quantity:");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 190, -1, -1));

        jLabel9.setFont(new java.awt.Font("Sitka Subheading", 1, 15)); // NOI18N
        jLabel9.setText("Beverage Price:");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 220, -1, 20));

        jLabel3.setFont(new java.awt.Font("Sitka Subheading", 1, 15)); // NOI18N
        jLabel3.setText("Customer Name:");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 280, -1, -1));

        jLabel10.setFont(new java.awt.Font("Sitka Subheading", 1, 15)); // NOI18N
        jLabel10.setText("Customer Address:");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 320, -1, -1));

        lblFoodPrice.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblFoodPrice.setText("RM");
        jPanel2.add(lblFoodPrice, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 210, 110, 30));

        lblBeveragePrice.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblBeveragePrice.setText("RM");
        jPanel2.add(lblBeveragePrice, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 200, 100, 50));

        sBeverageQuantity.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                sBeverageQuantityStateChanged(evt);
            }
        });
        jPanel2.add(sBeverageQuantity, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 190, 80, 20));

        sFoodQuantity.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                sFoodQuantityStateChanged(evt);
            }
        });
        jPanel2.add(sFoodQuantity, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 190, 80, 20));
        jPanel2.add(tfCustomerName, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 280, 230, -1));

        taCustomerAddress.setColumns(20);
        taCustomerAddress.setRows(5);
        jScrollPane3.setViewportView(taCustomerAddress);

        jPanel2.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 320, 230, 90));

        btnAdd.setFont(new java.awt.Font("Tw Cen MT Condensed Extra Bold", 0, 19)); // NOI18N
        btnAdd.setText("Add");
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });
        jPanel2.add(btnAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 430, -1, -1));

        btnView.setFont(new java.awt.Font("Tw Cen MT Condensed Extra Bold", 0, 19)); // NOI18N
        btnView.setText("View Order");
        btnView.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewActionPerformed(evt);
            }
        });
        jPanel2.add(btnView, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 430, -1, -1));

        btnReset.setFont(new java.awt.Font("Tw Cen MT Condensed Extra Bold", 0, 19)); // NOI18N
        btnReset.setText("Reset");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });
        jPanel2.add(btnReset, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 430, -1, -1));

        btnCancelOrder.setFont(new java.awt.Font("Tw Cen MT Condensed Extra Bold", 0, 19)); // NOI18N
        btnCancelOrder.setText("Cancel");
        btnCancelOrder.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelOrderActionPerformed(evt);
            }
        });
        jPanel2.add(btnCancelOrder, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 430, -1, -1));

        lblFoodName.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jPanel2.add(lblFoodName, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 150, 140, 30));

        lblBeverageName.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jPanel2.add(lblBeverageName, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 150, 100, 30));

        jLabel18.setFont(new java.awt.Font("Segoe UI Black", 1, 36)); // NOI18N
        jLabel18.setText("MENU");
        jPanel2.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 10, 140, 30));

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/gui2.png"))); // NOI18N
        jPanel2.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(-380, -490, 1080, 970));

        jPanel3.setPreferredSize(new java.awt.Dimension(710, 510));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jScrollPane4.setViewportView(lstProcess);

        jPanel3.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 60, 330, 140));

        jScrollPane5.setViewportView(lstPickUp);

        jPanel3.add(jScrollPane5, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 290, 330, 140));

        jLabel12.setFont(new java.awt.Font("Perpetua", 1, 20)); // NOI18N
        jLabel12.setText("Ready for Pick Up");
        jPanel3.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 260, -1, -1));

        jLabel13.setFont(new java.awt.Font("Perpetua", 1, 20)); // NOI18N
        jLabel13.setText("Processing");
        jPanel3.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 30, -1, -1));

        btnComplete.setFont(new java.awt.Font("Tw Cen MT Condensed Extra Bold", 0, 16)); // NOI18N
        btnComplete.setText("Complete");
        btnComplete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCompleteActionPerformed(evt);
            }
        });
        jPanel3.add(btnComplete, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 210, -1, -1));

        btnDelivery.setFont(new java.awt.Font("Tw Cen MT Condensed Extra Bold", 0, 16)); // NOI18N
        btnDelivery.setText("Delivery");
        btnDelivery.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeliveryActionPerformed(evt);
            }
        });
        jPanel3.add(btnDelivery, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 440, -1, -1));

        btnReport.setFont(new java.awt.Font("Tw Cen MT Condensed Extra Bold", 0, 16)); // NOI18N
        btnReport.setText("Report");
        btnReport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReportActionPerformed(evt);
            }
        });
        jPanel3.add(btnReport, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 440, -1, -1));

        btnCancelView.setFont(new java.awt.Font("Tw Cen MT Condensed Extra Bold", 0, 16)); // NOI18N
        btnCancelView.setText("Cancel");
        btnCancelView.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelViewActionPerformed(evt);
            }
        });
        jPanel3.add(btnCancelView, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 440, -1, -1));

        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/gui3.png"))); // NOI18N
        jPanel3.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(-250, -420, 1190, 1070));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 699, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 744, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 513, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 544, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(61, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void FoodMenuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_FoodMenuMouseClicked
        selectedFoodRow = FoodMenu.getSelectedRow();
        foodPrice = Double.parseDouble(FoodMenu.getValueAt(selectedFoodRow, 2).toString());//get the food price from FoodMenu row (selected) column 2
        totalFoodPrice = foodPrice;//ensuring the total of food price is start from pre price
        lblFoodPrice.setText("RM " + decimalFormat(foodPrice));//set the text in decimal format
        handleTableMouseClicked(FoodMenu, lblFoodName, sFoodQuantity);
    }//GEN-LAST:event_FoodMenuMouseClicked

    private void BeverageMenuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BeverageMenuMouseClicked
        selectedBeverageRow = BeverageMenu.getSelectedRow();
        beveragePrice = Double.parseDouble(BeverageMenu.getValueAt(selectedBeverageRow, 2).toString());//get the food price from FoodMenu row (selected) column 2
        totalBeveragePrice = beveragePrice;//ensuring the total of beverage price is start from pre price
        lblBeveragePrice.setText("RM " + decimalFormat(beveragePrice));//set the text in decimal format
        handleTableMouseClicked(BeverageMenu, lblBeverageName, sBeverageQuantity);
    }//GEN-LAST:event_BeverageMenuMouseClicked

    private void sFoodQuantityStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_sFoodQuantityStateChanged
        foodQuantity = (int) sFoodQuantity.getValue();//get the food quantity from JSpinner
        if (foodQuantity >= 1) {
            totalFoodPrice = foodPrice * foodQuantity;//auto calcultate the total price
            lblFoodPrice.setText("RM " + decimalFormat(totalFoodPrice));//set the text in decimal format
        } else {
            showError("Order can't be zero or negative value.");
            sFoodQuantity.setValue(1);
        }
    }//GEN-LAST:event_sFoodQuantityStateChanged

    private void sBeverageQuantityStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_sBeverageQuantityStateChanged
        beverageQuantity = (int) sBeverageQuantity.getValue();//get the beverage quantity from JSpinner
        if (beverageQuantity >= 1) {
            totalBeveragePrice = beveragePrice * beverageQuantity;//auto calcultate the total price
            lblBeveragePrice.setText("RM " + decimalFormat(totalBeveragePrice));//set the text in decimal format
        } else {
            showError("Order can't be zero or negative value.");
            sBeverageQuantity.setValue(1);
        }
    }//GEN-LAST:event_sBeverageQuantityStateChanged

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        try {
            String foodName = lblFoodName.getText();
            int quantityOfFood = Integer.parseInt(FoodMenu.getValueAt(selectedFoodRow, 1).toString());//get the index of quantity food from table

            String beverageName = lblBeverageName.getText();
            int quantityOfBeverage = Integer.parseInt(BeverageMenu.getValueAt(selectedBeverageRow, 1).toString());//get the index of quantity food from table

            String customerName = tfCustomerName.getText();
            String customerAddress = taCustomerAddress.getText().replaceAll("\n", " ");

            if (foodQuantity > quantityOfFood || beverageQuantity > quantityOfBeverage) { //make sure quantity food want to order didnt over the total of quantity food
                showError("Not enough stock.");
            } else if (!customerName.isEmpty() && !customerAddress.isEmpty()) {
                if (!queue.isFull()) {
                    order.setOrderID(order.getOrderID()+1);
                    queue.enqueue(new Order(order.getOrderID(), new Food(foodName, foodQuantity, totalFoodPrice),
                            new Beverage(beverageName, beverageQuantity, totalBeveragePrice), new Customer(customerName, customerAddress)));

                    FoodMenu.setValueAt(quantityOfFood - foodQuantity, selectedFoodRow, 1); // auto substract when the order made
                    BeverageMenu.setValueAt(quantityOfBeverage - beverageQuantity, selectedBeverageRow, 1); // auto substract when the order made

                    modelProcess.addElement("Order " + order.getOrderID() + " processing.");
                    btnComplete.setEnabled(true);//current model Process has data so set the component enabled true

                    btnView.setEnabled(true);
                } else {
                    showError("The order is full.");
                    btnAdd.setEnabled(false);
                }
            } else {
                showError("Please enter all the field.");
            }
        } catch (NumberFormatException e) {
            showError("Please enter valid the field.");
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnViewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewActionPerformed
        JDialog dialog = new JDialog();
        dialog.setTitle("Order List");

        JLabel orderList = new JLabel();
        orderList.setFont(new Font("Segoe UI", Font.BOLD, 14));
        if (!queue.isEmpty()) {
            orderList.setText("<html>" + queue.displayQueue().replace("\n", "<br>") + "</html>");
        }
        dialog.add(orderList);

        int labelWidth = orderList.getPreferredSize().width;
        int labelHeight = orderList.getPreferredSize().height;
        dialog.setSize(labelWidth + 20, labelHeight + 50);

        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
    }//GEN-LAST:event_btnViewActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        reset();
    }//GEN-LAST:event_btnResetActionPerformed

    private void btnCompleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCompleteActionPerformed
        int selected = lstProcess.getSelectedIndex();
        if (selected == -1 || selected == 0) {
            modelProcess.removeElementAt(0);
            modelPickUp.addElement("Order " + queue.dequeue() + " ready fo pick up.");
            btnDelivery.setEnabled(true);
        } else if (selected > 0) {
            JOptionPane.showMessageDialog(this, "Order should complete from first.", "Order Processing", JOptionPane.ERROR_MESSAGE);
        }
        if (modelProcess.isEmpty()) {
            btnComplete.setEnabled(false);
        }
    }//GEN-LAST:event_btnCompleteActionPerformed

    private void btnDeliveryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeliveryActionPerformed
        int selected = lstPickUp.getSelectedIndex();

        if (selected != -1) {
            String selectedList = modelPickUp.getElementAt(selected).substring(0, 11);

            LocalTime deliveredTime = LocalTime.now();//get local time
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm:ss");//give specific format
            String formattedTime = deliveredTime.format(formatter);//change format time
            deliveredList.add(selectedList + " delivered at " + formattedTime);

            modelPickUp.removeElementAt(lstPickUp.getSelectedIndex());
        } else {
            JOptionPane.showMessageDialog(this, "There is nothing can delivery", "Invalid Order", JOptionPane.ERROR_MESSAGE);
        }
        if (modelPickUp.isEmpty()) {
            btnDelivery.setEnabled(false);
        }
    }//GEN-LAST:event_btnDeliveryActionPerformed

    private void btnReportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReportActionPerformed
        if (!deliveredList.isEmpty()) {
            JDialog dialog = new JDialog();
            dialog.setTitle("Report");

            JLabel lblPickUp = new JLabel();
            lblPickUp.setFont(new Font("Segoe UI", Font.BOLD, 14));

            StringBuilder delivered = new StringBuilder("<html>");
            deliveredList.forEach(s -> {
                delivered.append(s).append("<br>");
            });
            delivered.append("</html>");

            lblPickUp.setText(delivered.toString());
            dialog.add(lblPickUp);

            int labelWidth = lblPickUp.getPreferredSize().width;
            int labelHeight = lblPickUp.getPreferredSize().height;
            dialog.setSize(labelWidth + 20, labelHeight + 50);

            dialog.setLocationRelativeTo(null);
            dialog.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "You dont have delivery anything", "Invalid Order", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnReportActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        jPanel1.setVisible(false);
        jPanel2.setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        jPanel1.setVisible(false);
        jPanel3.setVisible(true);
    }//GEN-LAST:event_jButton2ActionPerformed

    private void btnCancelOrderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelOrderActionPerformed
        reset();
        jPanel1.setVisible(true);
        jPanel2.setVisible(false);
    }//GEN-LAST:event_btnCancelOrderActionPerformed

    private void btnCancelViewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelViewActionPerformed
        jPanel1.setVisible(true);
        jPanel3.setVisible(false);
    }//GEN-LAST:event_btnCancelViewActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FoodDeliveryGUI().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable BeverageMenu;
    private javax.swing.JTable FoodMenu;
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnCancelOrder;
    private javax.swing.JButton btnCancelView;
    private javax.swing.JButton btnComplete;
    private javax.swing.JButton btnDelivery;
    private javax.swing.JButton btnReport;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnView;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JLabel lblBeverageName;
    private javax.swing.JLabel lblBeveragePrice;
    private javax.swing.JLabel lblFoodName;
    private javax.swing.JLabel lblFoodPrice;
    private javax.swing.JList<String> lstPickUp;
    private javax.swing.JList<String> lstProcess;
    private javax.swing.JSpinner sBeverageQuantity;
    private javax.swing.JSpinner sFoodQuantity;
    private javax.swing.JTextArea taCustomerAddress;
    private javax.swing.JTextField tfCustomerName;
    // End of variables declaration//GEN-END:variables
}