package Project;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;

public class mainGUI {

    private Distributor distributor;
    private JPanel mainPanel;
    private CardLayout cardLayout;
    private JPanel journalPanel_1;
    private JPanel subscriberPanel;
    private JPanel subscriptionPanel;
    private JPanel journalListPanel;
    private JPanel subscriberListPanel;
    private JComboBox<String> journalComboBox;
    private JComboBox<String> subscriberComboBox;
    private JPanel subscriptionListPanel; 



    public mainGUI() {
        distributor = new Distributor();
        initializeUI();
    }

    private void initializeUI() {
        JFrame frame = new JFrame("Subscription Management System");
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 400);

        JPanel sidebarMenu = new JPanel();
        sidebarMenu.setBackground(new Color(40, 119, 115));
        sidebarMenu.setBounds(0, 0, 150, 400);
        sidebarMenu.setLayout(null);

        JButton journalButton = new JButton("Journal");
        journalButton.setForeground(Color.WHITE);
        journalButton.setBackground(new Color(0, 128, 255));
        journalButton.setBounds(10, 90, 130, 23);
        sidebarMenu.add(journalButton);

        JButton subscriberButton = new JButton("Subscriber");
        subscriberButton.setForeground(Color.WHITE);
        subscriberButton.setBackground(new Color(0, 128, 255));
        subscriberButton.setBounds(10, 124, 130, 23);
        sidebarMenu.add(subscriberButton);

        JButton subscriptionButton = new JButton("Subscription");
        subscriptionButton.setForeground(Color.WHITE);
        subscriptionButton.setBackground(new Color(0, 128, 255));
        subscriptionButton.setBounds(10, 158, 130, 23);
        sidebarMenu.add(subscriptionButton);

        JButton journalListButton = new JButton("Journal List");
        journalListButton.setForeground(Color.WHITE);
        journalListButton.setBackground(new Color(0, 128, 255));
        journalListButton.setBounds(10, 192, 130, 23);
        sidebarMenu.add(journalListButton);

        JButton subscriberListButton = new JButton("Subscriber List");
        subscriberListButton.setForeground(Color.WHITE);
        subscriberListButton.setBackground(new Color(0, 128, 255));
        subscriberListButton.setBounds(10, 226, 130, 23);
        sidebarMenu.add(subscriberListButton);
        
        JButton subscriptionListButton = new JButton("Subscription List");
        subscriptionListButton.setForeground(Color.WHITE);
        subscriptionListButton.setBackground(new Color(0, 128, 255));
        subscriptionListButton.setBounds(10, 260, 130, 23);
        sidebarMenu.add(subscriptionListButton);
        

        mainPanel = new JPanel();
        mainPanel.setBounds(150, 0, 650, 400); 
        cardLayout = new CardLayout();
        mainPanel.setLayout(cardLayout);

        journalPanel_1 = new JPanel();
        createJournalForm(journalPanel_1);
        subscriberPanel = new JPanel();
        createSubscriberForm(subscriberPanel);
        subscriptionPanel = new JPanel();
        createSubscriptionForm(subscriptionPanel);
        journalListPanel = new JPanel();
        subscriberListPanel = new JPanel();
        subscriptionListPanel = new JPanel(); // Burada subscriptionListPanel kullanıldı.
        createSubscriptionListPanel(subscriptionListPanel);


        
        
        mainPanel.add(journalPanel_1, "Journal");
        mainPanel.add(subscriberPanel, "Subscriber");
        mainPanel.add(subscriptionPanel, "Subscription");
        mainPanel.add(journalListPanel, "Journal List");
        mainPanel.add(subscriberListPanel, "Subscriber List");
        mainPanel.add(subscriptionListPanel, "Subscription List");

        frame.getContentPane().setLayout(null);
        frame.getContentPane().add(sidebarMenu);
        
        JLabel lblNewLabel = new JLabel("MANAGEMENT");
        lblNewLabel.setForeground(new Color(255, 255, 255));
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblNewLabel.setBounds(20, 16, 110, 14);
        sidebarMenu.add(lblNewLabel);
        
        JLabel lblNewLabel_1 = new JLabel("MENU");
        lblNewLabel_1.setForeground(new Color(255, 255, 255));
        lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblNewLabel_1.setBounds(56, 32, 65, 14);
        sidebarMenu.add(lblNewLabel_1);
        
        JSeparator separator = new JSeparator();
        separator.setBounds(0, 53, 150, 2);
        sidebarMenu.add(separator);
        frame.getContentPane().add(mainPanel);

        journalButton.addActionListener(e -> cardLayout.show(mainPanel, "Journal"));
        subscriberButton.addActionListener(e -> cardLayout.show(mainPanel, "Subscriber"));
        subscriptionButton.addActionListener(e -> cardLayout.show(mainPanel, "Subscription"));
        journalListButton.addActionListener(e -> {
            updateJournalList();
            cardLayout.show(mainPanel, "Journal List");
        });
        subscriberListButton.addActionListener(e -> {
            updateSubscriberList();
            cardLayout.show(mainPanel, "Subscriber List");
        });
        subscriptionListButton.addActionListener(e -> cardLayout.show(mainPanel, "Subscription List"));

        frame.setVisible(true);
    }

    private void createJournalForm(JPanel journalPanel) {
        journalPanel_1.setLayout(null);
        JLabel label = new JLabel("Name:");
        label.setFont(new Font("Tahoma", Font.BOLD, 11));
        label.setBounds(140, 104, 71, 31);
        journalPanel.add(label);
        JTextField nameField = new JTextField();
        nameField.setBounds(221, 104, 157, 31);
        journalPanel.add(nameField);

        JLabel label_1 = new JLabel("ISSN:");
        label_1.setFont(new Font("Tahoma", Font.BOLD, 11));
        label_1.setBounds(140, 149, 90, 31);
        journalPanel.add(label_1);
        JTextField issnField = new JTextField();
        issnField.setBounds(221, 149, 157, 31);
        journalPanel.add(issnField);

        JLabel lblFrequency = new JLabel("Frequency:");
        lblFrequency.setFont(new Font("Tahoma", Font.BOLD, 11));
        lblFrequency.setBounds(140, 193, 71, 26);
        journalPanel.add(lblFrequency);
        JTextField frequencyField = new JTextField();
        frequencyField.setBounds(221, 191, 157, 31);
        journalPanel.add(frequencyField);

        JLabel label_3 = new JLabel("Issue Price:");
        label_3.setFont(new Font("Tahoma", Font.BOLD, 11));
        label_3.setBounds(140, 238, 71, 31);
        journalPanel.add(label_3);
        JTextField issuePriceField = new JTextField();
        issuePriceField.setBounds(221, 238, 157, 31);
        journalPanel.add(issuePriceField);

        JButton createButton = new JButton("Create Journal");
        createButton.setBounds(221, 280, 157, 38);
        journalPanel.add(createButton);
        createButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String issn = issnField.getText();
                int frequency = Integer.parseInt(frequencyField.getText());
                double issuePrice = Double.parseDouble(issuePriceField.getText());

                Journal newJournal = new Journal(name, issn, frequency, issuePrice);
                distributor.addJournal(newJournal);

                JOptionPane.showMessageDialog(journalPanel, "Journal Created!");
                updateJournalsInSubscriptionPanel(); // Dergi combobox'ını güncelle
                updateSubscriptionList();

            }
        });
    }

    private void createSubscriberForm(JPanel subscriberPanel) {
        subscriberPanel.setLayout(null);

        // Subscriber Type Selection
        JLabel typeLabel = new JLabel("Subscriber Type:");
        typeLabel.setBounds(10, 10, 120, 25);
        subscriberPanel.add(typeLabel);

        JComboBox<String> subscriberTypeComboBox = new JComboBox<>(new String[]{"Individual", "Corporation"});
        subscriberTypeComboBox.setBounds(140, 10, 150, 25);
        subscriberPanel.add(subscriberTypeComboBox);

        // Individual Panel
        JPanel individualPanel = new JPanel();
        individualPanel.setLayout(null);
        individualPanel.setBounds(10, 40, 630, 300);
        individualPanel.setVisible(false);
        subscriberPanel.add(individualPanel);

        // Individual Form Fields
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(10, 10, 80, 25);
        individualPanel.add(nameLabel);
        JTextField nameField = new JTextField();
        nameField.setBounds(100, 10, 200, 25);
        individualPanel.add(nameField);

        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(10, 45, 80, 25);
        individualPanel.add(addressLabel);
        JTextField addressField = new JTextField();
        addressField.setBounds(100, 45, 200, 25);
        individualPanel.add(addressField);

        JLabel cardNumberLabel = new JLabel("Card Number:");
        cardNumberLabel.setBounds(10, 80, 80, 25);
        individualPanel.add(cardNumberLabel);
        JTextField cardNumberField = new JTextField();
        cardNumberField.setBounds(100, 80, 200, 25);
        individualPanel.add(cardNumberField);

        JLabel expMonthLabel = new JLabel("Exp Month:");
        expMonthLabel.setBounds(10, 115, 80, 25);
        individualPanel.add(expMonthLabel);
        JTextField expMonthField = new JTextField();
        expMonthField.setBounds(100, 115, 50, 25);
        individualPanel.add(expMonthField);

        JLabel expYearLabel = new JLabel("Exp Year:");
        expYearLabel.setBounds(160, 115, 60, 25);
        individualPanel.add(expYearLabel);
        JTextField expYearField = new JTextField();
        expYearField.setBounds(220, 115, 80, 25);
        individualPanel.add(expYearField);

        JLabel cvvLabel = new JLabel("CVV:");
        cvvLabel.setBounds(10, 150, 80, 25);
        individualPanel.add(cvvLabel);
        JTextField cvvField = new JTextField();
        cvvField.setBounds(100, 150, 50, 25);
        individualPanel.add(cvvField);

        JButton createIndividualButton = new JButton("Create Individual Subscriber");
        createIndividualButton.setBounds(10, 185, 290, 25);
        individualPanel.add(createIndividualButton);
        createIndividualButton.addActionListener(e -> {
        	String name = nameField.getText();
            String address = addressField.getText();
            String cardNumber = cardNumberField.getText();
            int expMonth = Integer.parseInt(expMonthField.getText());
            int expYear = Integer.parseInt(expYearField.getText());
            int cvv = Integer.parseInt(cvvField.getText());

            // Boş bir abonelik listesi oluştur
            Vector<Subscription> subscriptions = new Vector<>();

            // Yeni Individual abone oluştur ve sisteme ekle
            Individual newIndividual = new Individual(name, address, subscriptions, cardNumber, expMonth, expYear, cvv);
            distributor.addSubscriber(newIndividual);

            JOptionPane.showMessageDialog(individualPanel, "Individual subscriber created successfully.");
            updateSubscribersInSubscriptionPanel(); // Abone combobox'ını güncelle
            updateSubscriptionList();
        });

        // Corporation Panel
        JPanel corporationPanel = new JPanel();
        corporationPanel.setLayout(null);
        corporationPanel.setBounds(10, 40, 630, 300);
        corporationPanel.setVisible(false);
        subscriberPanel.add(corporationPanel);

        JLabel corpNameLabel = new JLabel("Name:");
        corpNameLabel.setBounds(10, 10, 80, 25);
        corporationPanel.add(corpNameLabel);
        JTextField corpNameField = new JTextField();
        corpNameField.setBounds(100, 10, 200, 25);
        corporationPanel.add(corpNameField);

        JLabel corpAddressLabel = new JLabel("Address:");
        corpAddressLabel.setBounds(10, 45, 80, 25);
        corporationPanel.add(corpAddressLabel);
        JTextField corpAddressField = new JTextField();
        corpAddressField.setBounds(100, 45, 200, 25);
        corporationPanel.add(corpAddressField);

        JLabel bankCodeLabel = new JLabel("Bank Code:");
        bankCodeLabel.setBounds(10, 80, 80, 25);
        corporationPanel.add(bankCodeLabel);
        JTextField bankCodeField = new JTextField();
        bankCodeField.setBounds(100, 80, 200, 25);
        corporationPanel.add(bankCodeField);

        JLabel bankNameLabel = new JLabel("Bank Name:");
        bankNameLabel.setBounds(10, 115, 80, 25);
        corporationPanel.add(bankNameLabel);
        JTextField bankNameField = new JTextField();
        bankNameField.setBounds(100, 115, 200, 25);
        corporationPanel.add(bankNameField);

        JLabel issueDayLabel = new JLabel("Issue Day:");
        issueDayLabel.setBounds(10, 150, 80, 25);
        corporationPanel.add(issueDayLabel);
        JTextField issueDayField = new JTextField();
        issueDayField.setBounds(100, 150, 50, 25);
        corporationPanel.add(issueDayField);

        JLabel issueMonthLabel = new JLabel("Issue Month:");
        issueMonthLabel.setBounds(160, 150, 80, 25);
        corporationPanel.add(issueMonthLabel);
        JTextField issueMonthField = new JTextField();
        issueMonthField.setBounds(250, 150, 50, 25);
        corporationPanel.add(issueMonthField);

        JLabel issueYearLabel = new JLabel("Issue Year:");
        issueYearLabel.setBounds(310, 150, 80, 25);
        corporationPanel.add(issueYearLabel);
        JTextField issueYearField = new JTextField();
        issueYearField.setBounds(400, 150, 80, 25);
        corporationPanel.add(issueYearField);

        JLabel accountNumberLabel = new JLabel("Account Number:");
        accountNumberLabel.setBounds(10, 185, 120, 25);
        corporationPanel.add(accountNumberLabel);
        JTextField accountNumberField = new JTextField();
        accountNumberField.setBounds(130, 185, 200, 25);
        corporationPanel.add(accountNumberField);
        
        JButton createCorporationButton = new JButton("Create Corporation Subscriber");
        createCorporationButton.setBounds(10, 220, 320, 25);
        corporationPanel.add(createCorporationButton);
        createCorporationButton.addActionListener(e -> {
        	 String name = corpNameField.getText();
             String address = corpAddressField.getText();
             String bankCode = bankCodeField.getText();
             String bankName = bankNameField.getText();
             int issueDay = Integer.parseInt(issueDayField.getText());
             int issueMonth = Integer.parseInt(issueMonthField.getText());
             int issueYear = Integer.parseInt(issueYearField.getText());
             int accountNumber = Integer.parseInt(accountNumberField.getText());

             // Boş bir abonelikler listesi oluştur
             Vector<Subscription> subscriptions = new Vector<>();

             // Yeni Corporation abone oluştur ve sisteme ekle
             Corporation newCorporation = new Corporation(name, address, subscriptions, bankCode, bankName, issueDay, issueMonth, issueYear, accountNumber);
             distributor.addSubscriber(newCorporation);

             JOptionPane.showMessageDialog(corporationPanel, "Corporation subscriber created successfully.");
             updateSubscribersInSubscriptionPanel(); // Abone combobox'ını güncelle
             updateSubscriptionList();

        });
        
        subscriberTypeComboBox.addActionListener(e -> {
            if (subscriberTypeComboBox.getSelectedItem().equals("Individual")) {
                individualPanel.setVisible(true);
                corporationPanel.setVisible(false);
            } else {
                corporationPanel.setVisible(true);
                individualPanel.setVisible(false);
            }
        });
    }

    
    private void createSubscriptionForm(JPanel subscriptionPanel) {
        subscriptionPanel.setLayout(null);

        // Start Date
        JLabel startDateLabel = new JLabel("Start Date (dd/mm/yyyy):");
        startDateLabel.setBounds(10, 20, 180, 25);
        subscriptionPanel.add(startDateLabel);
        JTextField startDateField = new JTextField();
        startDateField.setBounds(200, 20, 150, 25);
        subscriptionPanel.add(startDateField);

        // End Date
        JLabel endDateLabel = new JLabel("End Date (dd/mm/yyyy):");
        endDateLabel.setBounds(10, 60, 180, 25);
        subscriptionPanel.add(endDateLabel);
        JTextField endDateField = new JTextField();
        endDateField.setBounds(200, 60, 150, 25);
        subscriptionPanel.add(endDateField);

        // Amount
        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(10, 100, 180, 25);
        subscriptionPanel.add(amountLabel);
        JTextField amountField = new JTextField();
        amountField.setBounds(200, 100, 150, 25);
        subscriptionPanel.add(amountField);

        // Copies
        JLabel copiesLabel = new JLabel("Copies:");
        copiesLabel.setBounds(10, 140, 180, 25);
        subscriptionPanel.add(copiesLabel);
        JTextField copiesField = new JTextField();
        copiesField.setBounds(200, 140, 150, 25);
        subscriptionPanel.add(copiesField);

        // Journal Selection
        JLabel journalLabel = new JLabel("Select Journal:");
        journalLabel.setBounds(10, 180, 180, 25);
        subscriptionPanel.add(journalLabel);

        journalComboBox = new JComboBox<>();
        updateJournalsInSubscriptionPanel(); // Dergileri güncelle
        journalComboBox.setBounds(200, 180, 150, 25);
        subscriptionPanel.add(journalComboBox);

        // Subscriber Selection
        JLabel subscriberLabel = new JLabel("Select Subscriber:");
        subscriberLabel.setBounds(10, 220, 180, 25);
        subscriptionPanel.add(subscriberLabel);

        subscriberComboBox = new JComboBox<>();
        updateSubscribersInSubscriptionPanel(); // Aboneleri güncelle
        subscriberComboBox.setBounds(200, 220, 150, 25);
        subscriptionPanel.add(subscriberComboBox);

        // Create Subscription Button
        JButton createSubscriptionButton = new JButton("Create Subscription");
        createSubscriptionButton.setBounds(10, 260, 340, 30);
        createSubscriptionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                    Date startDate = sdf.parse(startDateField.getText());
                    Date endDate = sdf.parse(endDateField.getText());
                    double amount = Double.parseDouble(amountField.getText());
                    int copies = Integer.parseInt(copiesField.getText());
                    String selectedJournalName = (String) journalComboBox.getSelectedItem();
                    String selectedSubscriberName = (String) subscriberComboBox.getSelectedItem();

                    Journal selectedJournal = distributor.getJournal(selectedJournalName);
                    Subscriber selectedSubscriber = distributor.getSubscriber(selectedSubscriberName);

                    Subscription newSubscription = new Subscription(startDate, endDate, amount, copies, selectedJournal, selectedSubscriber);
                    distributor.addSubscription(newSubscription);

                    JOptionPane.showMessageDialog(subscriptionPanel, "Subscription created successfully.");
                    updateSubscriptionList(); // Update subscription list
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(subscriptionPanel, "Error creating subscription: " + ex.getMessage());
                }
            }
        });
        subscriptionPanel.add(createSubscriptionButton);
    }
    
    private void updateJournalsInSubscriptionPanel() {
        if (journalComboBox != null) {
            journalComboBox.removeAllItems(); // Mevcut öğeleri temizle
            for (Journal journal : distributor.getJournals().values()) {
                journalComboBox.addItem(journal.getName()); // Yeni dergileri ekle
            }
        }
    }

    // Yeni abone eklendiğinde aboneleri güncelle
    private void updateSubscribersInSubscriptionPanel() {
        if (subscriberComboBox != null) {
            subscriberComboBox.removeAllItems(); // Mevcut öğeleri temizle
            for (Subscriber subscriber : distributor.getSubscribers()) {
                subscriberComboBox.addItem(subscriber.getName()); // Yeni aboneleri ekle
            }
        }
    }
    
    private void updateJournalList() {
        journalListPanel.removeAll();
        journalListPanel.setLayout(new BorderLayout());

        // Tablo başlığını oluşturun
        JLabel titleLabel = new JLabel("Dergilerin Listesi", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
        journalListPanel.add(titleLabel, BorderLayout.NORTH);

        String[] columnNames = {"Name", "ISSN", "Frequency", "Issue Price"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

        for (Journal journal : distributor.getJournals().values()) {
            Object[] row = new Object[]{
                journal.getName(), 
                journal.getIssn(), 
                journal.getFrequency(), 
                journal.getIssuePrice()
            };
            tableModel.addRow(row);
        }

        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        journalListPanel.add(scrollPane, BorderLayout.CENTER);

        journalListPanel.revalidate();
        journalListPanel.repaint();
    }
    
    private void updateSubscriberList() {
        subscriberListPanel.removeAll();
        subscriberListPanel.setLayout(new BorderLayout());

        // Dropdown for selecting subscriber type
        JComboBox<String> subscriberTypeComboBox = new JComboBox<>(new String[]{"Individual", "Corporation"});
        subscriberListPanel.add(subscriberTypeComboBox, BorderLayout.NORTH);

        // Table model for showing subscribers
        String[] columnNames = {"Name", "Address"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        subscriberListPanel.add(scrollPane, BorderLayout.CENTER);

        // Update table based on selected subscriber type
        subscriberTypeComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedType = (String) subscriberTypeComboBox.getSelectedItem();
                tableModel.setRowCount(0); // Clear existing rows
                if ("Individual".equals(selectedType)) {
                    for (Subscriber subscriber : distributor.getSubscribers()) {
                        if (subscriber instanceof Individual) {
                            tableModel.addRow(new Object[]{subscriber.getName(), subscriber.getAddress()});
                        }
                    }
                } else if ("Corporation".equals(selectedType)) {
                    for (Subscriber subscriber : distributor.getSubscribers()) {
                        if (subscriber instanceof Corporation) {
                            tableModel.addRow(new Object[]{subscriber.getName(), subscriber.getAddress()});
                        }
                    }
                }
            }
        });

        // Initial population of the table
        for (Subscriber subscriber : distributor.getSubscribers()) {
            if (subscriber instanceof Individual) {
                tableModel.addRow(new Object[]{subscriber.getName(), subscriber.getAddress()});
            }
        }

        subscriberListPanel.revalidate();
        subscriberListPanel.repaint();
    }
    
    private void createSubscriptionListPanel(JPanel subscriptionListPanel) {
        subscriptionListPanel.setLayout(new BorderLayout());
        JLabel titleLabel = new JLabel("Aboneliklerin Listesi", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
        subscriptionListPanel.add(titleLabel, BorderLayout.NORTH);

        String[] columnNames = {"Start Date", "End Date", "Amount", "Copies", "Journal", "Subscriber"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        subscriptionListPanel.add(scrollPane, BorderLayout.CENTER);
    }
    
    private void updateSubscriptionList() {
    	 JScrollPane scrollPane = (JScrollPane) subscriptionListPanel.getComponent(1); // JScrollPane'ı al
         JTable table = (JTable) scrollPane.getViewport().getView(); // JScrollPane içinden JTable'ı al
         DefaultTableModel tableModel = (DefaultTableModel) table.getModel();
         tableModel.setRowCount(0); // Mevcut tabloyu temizle

         for (Subscription subscription : distributor.getSubscriptions()) {
             SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
             String startDate = sdf.format(subscription.getStartDate());
             String endDate = sdf.format(subscription.getEndDate());
             Object[] row = {
                 startDate,
                 endDate,
                 subscription.getAmount(),
                 subscription.getCopies(),
                 subscription.getJournal().getName(),
                 subscription.getSubscriber().getName()
             };
             tableModel.addRow(row); // Tabloya yeni satır ekle
         }
     }

    
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new mainGUI();
            }
        });
    }
}