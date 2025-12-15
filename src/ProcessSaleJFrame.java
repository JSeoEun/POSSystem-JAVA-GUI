import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProcessSaleJFrame extends JFrame implements ActionListener {

    private Register register;

    private JComboBox<String> itemComboBox;
    private JTextField quantityField;
    private JTextField descriptionField;
    private JTextField currentTotalField;
    private JTextField amountField;
    private JTextField balanceField;

    private JTextArea messageArea;

    private JButton makeNewSaleButton;
    private JButton enterItemButton;
    private JButton endSaleButton;
    private JButton makePaymentButton;

    // 최종 금액
    private int finalPrice = 0;

    public ProcessSaleJFrame(Register register) {
        super("POS System (학번:20220861  이름:장서은)");
        this.register = register;
        initUI();
    }

    private void initUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 730);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // 왼쪽
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        leftPanel.setPreferredSize(new Dimension(200, 0));

        //
        makeNewSaleButton = new JButton("1. makeNewSale()");
        makeNewSaleButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        makeNewSaleButton.addActionListener(this);
        leftPanel.add(makeNewSaleButton);
        leftPanel.add(Box.createVerticalStrut(15));

        // Item ID
        JLabel itemLabel = new JLabel("Item ID");
        itemLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        itemLabel.setHorizontalAlignment(SwingConstants.CENTER);
        itemLabel.setFont(new Font("Dialog", Font.BOLD, 17));
        itemLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 5, 0));

        leftPanel.add(itemLabel);

        itemComboBox = new JComboBox<>(new String[]{"100", "200", "300", "400", "500"});
        itemComboBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
        leftPanel.add(itemComboBox);
        leftPanel.add(Box.createVerticalStrut(10));

        // Quantity
        JLabel qtyLabel = new JLabel("Quantity");
        qtyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        qtyLabel.setHorizontalAlignment(SwingConstants.CENTER);
        qtyLabel.setFont(new Font("Dialog", Font.BOLD, 17));
        qtyLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 5, 0));
        leftPanel.add(qtyLabel);

        quantityField = new JTextField();
        quantityField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
        leftPanel.add(quantityField);
        leftPanel.add(Box.createVerticalStrut(10));

        // Description 
        JLabel descLabel = new JLabel("Description");
        descLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        descLabel.setHorizontalAlignment(SwingConstants.CENTER);
        descLabel.setFont(new Font("Dialog", Font.BOLD, 17));
        descLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 5, 0));
        leftPanel.add(descLabel);


        descriptionField = new JTextField();
        descriptionField.setEditable(false);
        descriptionField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
        leftPanel.add(descriptionField);
        leftPanel.add(Box.createVerticalStrut(10));

        // 2. enterItem()
        enterItemButton = new JButton("2. enterItem() (반복)");
        enterItemButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        enterItemButton.addActionListener(this);
        leftPanel.add(enterItemButton);
        leftPanel.add(Box.createVerticalStrut(10));

        // Current Total 
        JLabel totalLabel = new JLabel("Current Total");
        totalLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        totalLabel.setHorizontalAlignment(SwingConstants.CENTER);
        totalLabel.setFont(new Font("Dialog", Font.BOLD, 17));
        totalLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 5, 0));
        leftPanel.add(totalLabel);

        currentTotalField = new JTextField("0");
        currentTotalField.setEditable(false);
        currentTotalField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
        leftPanel.add(currentTotalField);
        leftPanel.add(Box.createVerticalStrut(10));

        // 3. endSale()
        endSaleButton = new JButton("3. endSale()");
        endSaleButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        endSaleButton.addActionListener(this);
        leftPanel.add(endSaleButton);
        leftPanel.add(Box.createVerticalStrut(15));

        // 이미지 
        ImageIcon icon = new ImageIcon("pos.jpg");

        Image img = icon.getImage();
        Image scaled = img.getScaledInstance(190, 120, Image.SCALE_SMOOTH);
        icon = new ImageIcon(scaled);

        JLabel imageLabel = new JLabel(icon);
        imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        imageLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        leftPanel.add(imageLabel);
        leftPanel.add(Box.createVerticalStrut(15));


        // Amount
        JLabel amountLabel = new JLabel("Amount");
        amountLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        amountLabel.setHorizontalAlignment(SwingConstants.CENTER);
        amountLabel.setFont(new Font("Dialog", Font.BOLD, 17));
        amountLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 5, 0));
        leftPanel.add(amountLabel);


        amountField = new JTextField();
        amountField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
        leftPanel.add(amountField);
        leftPanel.add(Box.createVerticalStrut(10));

        // 4. makePayment()
        makePaymentButton = new JButton("4. makePayment()");
        makePaymentButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        makePaymentButton.addActionListener(this);
        leftPanel.add(makePaymentButton);
        leftPanel.add(Box.createVerticalStrut(10));

        // Balance 
        JLabel balanceLabel = new JLabel("Balance");
        balanceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        balanceLabel.setHorizontalAlignment(SwingConstants.CENTER);
        balanceLabel.setFont(new Font("Dialog", Font.BOLD, 17));
        balanceLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 5, 0));
        leftPanel.add(balanceLabel);


        balanceField = new JTextField("0");
        balanceField.setEditable(false);
        balanceField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
        leftPanel.add(balanceField);
        leftPanel.add(Box.createVerticalGlue());

        // 오른쪽: 메시지 창
        messageArea = new JTextArea();
        messageArea.setEditable(false);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);

        JScrollPane msgScroll = new JScrollPane(messageArea);
        msgScroll.setBorder(BorderFactory.createTitledBorder("Sales Progress"));

        add(leftPanel, BorderLayout.WEST);
        add(msgScroll, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        try {
            if (src == makeNewSaleButton) {
                handleMakeNewSale();
            } else if (src == enterItemButton) {
                handleEnterItem();
            } else if (src == endSaleButton) {
                handleEndSale();
            } else if (src == makePaymentButton) {
                handleMakePayment();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            appendMessage("ERROR: " + ex.getMessage());
        }
    }

    // 1. makeNewSale()
    private void handleMakeNewSale() {
        register.makeNewSale();
        descriptionField.setText("");
        currentTotalField.setText("0");
        amountField.setText("");
        balanceField.setText("0");
        messageArea.setText("");
        finalPrice = 0;
        appendMessage("===================================");
        appendMessage("☎ 새 판매 시작 (makeNewSale)");
        appendMessage("===================================\n");
    }

    // 2. enterItem()
    private void handleEnterItem() {
        if (!register.hasSale()) {
            throw new IllegalStateException("먼저 1. makeNewSale() 버튼을 눌러 판매를 시작하세요.");
        }

        int itemId = Integer.parseInt((String) itemComboBox.getSelectedItem());

        String qtyText = quantityField.getText().trim();
        if (qtyText.isEmpty()) {
            throw new IllegalArgumentException("Quantity(수량)을 입력하세요.");
        }
        int qty = Integer.parseInt(qtyText);

        String desc = register.enterItem(itemId, qty);
        int total = register.getCurrentTotal();

        descriptionField.setText(desc);
        currentTotalField.setText(String.valueOf(total));

        appendMessage("----------------------------------------------------------------");
        appendMessage("□ 상품 입력 (enterItem)");
        appendMessage("----------------------------------------------------------------");
        appendMessage("ItemID : " + itemId);
        appendMessage("Description : " + desc);
        appendMessage("Quantity : " + qty);
        appendMessage("현재 합계는  " + total + "원 입니다.\n");
    }

    // 3. endSale()
    private void handleEndSale() {
        if (!register.hasSale()) {
            throw new IllegalStateException("판매가 시작되지 않았습니다.");
        }

        register.endSale();
        int total = register.getCurrentTotal();

        appendMessage("===================================");
        appendMessage("📌 판매 종료 및 최종 금액 계산 (endSale)");
        appendMessage("===================================\n");

        appendMessage("세금 계산기 TaxMaster를 사용합니다.");
        int taxed = (int) (total * 1.1);  // 10% 세금
        appendMessage("세금 계산 후 금액은 " + taxed + "원 입니다.\n");

        appendMessage("가격 결정 정책BestForCustomer를 사용합니다.");
        int discounted = (int) (taxed * 0.8); // 20% 할인
        appendMessage("할인 후 금액은 " + discounted + "원 입니다.\n");

        finalPrice = discounted; // 결제 시 사용할 최종 금액
    }

    // 4. makePayment()  +  거스름돈 계산
    private void handleMakePayment() {
        if (!register.hasSale()) {
            throw new IllegalStateException("판매가 시작되지 않았습니다.");
        }

        if (finalPrice == 0) {
            throw new IllegalStateException("먼저 3. endSale()을 눌러 최종 금액을 계산하세요.");
        }

        String amountText = amountField.getText().trim();
        if (amountText.isEmpty()) {
            throw new IllegalArgumentException("Amount(고객이 낸 돈)을 입력하세요.");
        }

        int amount = Integer.parseInt(amountText);

        
        register.makePayment(amount);

        int balance = amount - finalPrice;
        balanceField.setText(String.valueOf(balance));

        appendMessage("---------------------------------------------------------------");
        appendMessage("💵 결제 처리 (makePayment)");
        appendMessage("---------------------------------------------------------------");

        appendMessage("지불 금액 : " + amount + "원");
        appendMessage("최종 결제 금액 : " + finalPrice + "원");
        appendMessage("잔액(거스름돈) : " + balance + "원\n");
    }

    private void appendMessage(String msg) {
        messageArea.append(msg + "\n");
    }
}
