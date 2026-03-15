package com.example.resturant;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.FileNotFoundException;
import java.util.Scanner;

public class RestaurantController {

    // ---------- FOOD ----------
    @FXML private CheckBox chkFood1, chkFood2, chkFood3;
    @FXML private Spinner<Integer> qtyFood1, qtyFood2, qtyFood3;
    @FXML private ImageView imgFood1, imgFood2, imgFood3;  // Food images

    // ---------- DESSERT ----------
    @FXML private RadioButton rbDessert1, rbDessert2, rbDessert3;
    @FXML private ImageView imgDessert1, imgDessert2, imgDessert3;  // Dessert images
    private ToggleGroup dessertGroup = new ToggleGroup();

    // ---------- DRINK ----------
    @FXML private ComboBox<String> comboDrinks;
    @FXML private ListView<String> drinkListView;  // Alternative to ComboBox for showing images
    @FXML private ImageView imgDrink1, imgDrink2, imgDrink3, imgDrink4, imgDrink5;  // Drink images

    // ---------- PAYMENT ----------
    @FXML private TextField txtTotal, txtPaid, txtChange;
    @FXML private ToggleGroup paymentGroup;
    @FXML private RadioButton rbCash, rbCreditCard;
    @FXML private Label lblCardDetails;
    @FXML private TextField txtCardNumber, txtCardHolder, txtExpiryDate, txtCVV;
    @FXML private Button btnProcessPayment;

    // ---------- UI ----------
    @FXML private ImageView logoImageView;
    @FXML private VBox mainVBox;
    @FXML private VBox cardDetailsVBox;

    @FXML
    public void initialize() {

        // Logo
        logoImageView.setImage(new Image(
                getClass().getResourceAsStream("/com/example/resturant/llll.png")
        ));

        // Background
        mainVBox.setStyle(
                "-fx-background-image: url('" +
                        getClass().getResource("/com/example/resturant/restaurant-bg.jpg") +
                        "'); -fx-background-size: cover;"
        );

        // ========== LOAD ALL ITEM IMAGES ==========
        // Food Images - Replace these with your actual image names
        try {
            imgFood1.setImage(new Image(getClass().getResourceAsStream("/com/example/resturant/rice_beef.png")));
            imgFood2.setImage(new Image(getClass().getResourceAsStream("/com/example/resturant/rice_chicken.png")));
            imgFood3.setImage(new Image(getClass().getResourceAsStream("/com/example/resturant/macaroni_beef.png")));
        } catch (Exception e) {
            System.out.println("Food images not found, using default");
            setDefaultImage(imgFood1);
            setDefaultImage(imgFood2);
            setDefaultImage(imgFood3);
        }

        // Dessert Images
        try {
            imgDessert1.setImage(new Image(getClass().getResourceAsStream("/com/example/resturant/custard_jelly.png")));
            imgDessert2.setImage(new Image(getClass().getResourceAsStream("/com/example/resturant/chocolate_cake.png")));
            imgDessert3.setImage(new Image(getClass().getResourceAsStream("/com/example/resturant/cupcake.png")));
        } catch (Exception e) {
            System.out.println("Dessert images not found, using default");
            setDefaultImage(imgDessert1);
            setDefaultImage(imgDessert2);
            setDefaultImage(imgDessert3);
        }

        // Drink Images
        try {
            imgDrink1.setImage(new Image(getClass().getResourceAsStream("/com/example/resturant/mineral_water.png")));
            imgDrink2.setImage(new Image(getClass().getResourceAsStream("/com/example/resturant/coca_cola.png")));
            imgDrink3.setImage(new Image(getClass().getResourceAsStream("/com/example/resturant/orange_juice.png")));
            imgDrink4.setImage(new Image(getClass().getResourceAsStream("/com/example/resturant/green_tea.png")));
            imgDrink5.setImage(new Image(getClass().getResourceAsStream("/com/example/resturant/cappuccino.png")));
        } catch (Exception e) {
            System.out.println("Drink images not found, using default");
            setDefaultImage(imgDrink1);
            setDefaultImage(imgDrink2);
            setDefaultImage(imgDrink3);
            setDefaultImage(imgDrink4);
            setDefaultImage(imgDrink5);
        }

        // Toggle group for dessert
        rbDessert1.setToggleGroup(dessertGroup);
        rbDessert2.setToggleGroup(dessertGroup);
        rbDessert3.setToggleGroup(dessertGroup);

        // Payment method toggle group
        paymentGroup = new ToggleGroup();
        rbCash.setToggleGroup(paymentGroup);
        rbCreditCard.setToggleGroup(paymentGroup);

        // Set cash as default
        rbCash.setSelected(true);

        // Initially hide card details
        cardDetailsVBox.setVisible(false);

        // Add listener for payment method selection
        paymentGroup.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
            if (newToggle == rbCreditCard) {
                cardDetailsVBox.setVisible(true);
                txtPaid.setEditable(false);
                txtPaid.setText(txtTotal.getText()); // Set paid amount equal to total for credit card
            } else {
                cardDetailsVBox.setVisible(false);
                txtPaid.setEditable(true);
                txtPaid.clear();
            }
        });

        // ---------- FOOD ----------
        chkFood1.setText("Rice & Beef (M65)");
        chkFood2.setText("Rice & Chicken (M70)");
        chkFood3.setText("Macaroni & Beef (M60)");

        // ---------- DESSERT ----------
        rbDessert1.setText("Custard & Jelly (M18)");
        rbDessert2.setText("Chocolate Cake (M25)");
        rbDessert3.setText("Cupcake (M15)");

        // ---------- DRINKS ----------
        comboDrinks.setItems(FXCollections.observableArrayList(
                "Mineral Water (M6)",
                "Coca-Cola (M12)",
                "Orange Juice (M15)",
                "Green Tea (M10)",
                "Cappuccino (M20)"
        ));

        // Setup custom cell factory for ComboBox to show images (optional)
        comboDrinks.setCellFactory(lv -> new ListCell<String>() {
            private final ImageView imageView = new ImageView();
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setGraphic(null);
                    setText(null);
                } else {
                    imageView.setFitHeight(20);
                    imageView.setFitWidth(20);
                    // Set appropriate image based on selection
                    if (item.contains("Mineral")) imageView.setImage(imgDrink1.getImage());
                    else if (item.contains("Coca")) imageView.setImage(imgDrink2.getImage());
                    else if (item.contains("Orange")) imageView.setImage(imgDrink3.getImage());
                    else if (item.contains("Green")) imageView.setImage(imgDrink4.getImage());
                    else if (item.contains("Cappuccino")) imageView.setImage(imgDrink5.getImage());

                    setGraphic(imageView);
                    setText(item);
                }
            }
        });

        // Spinners
        qtyFood1.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0,100,0));
        qtyFood2.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0,100,0));
        qtyFood3.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0,100,0));

        // Listeners
        chkFood1.setOnAction(e -> calculateTotal());
        chkFood2.setOnAction(e -> calculateTotal());
        chkFood3.setOnAction(e -> calculateTotal());

        qtyFood1.valueProperty().addListener((obs,o,n)->calculateTotal());
        qtyFood2.valueProperty().addListener((obs,o,n)->calculateTotal());
        qtyFood3.valueProperty().addListener((obs,o,n)->calculateTotal());

        dessertGroup.selectedToggleProperty().addListener((obs,o,n)->calculateTotal());

        comboDrinks.setOnAction(e->calculateTotal());
    }

    // Helper method to set a default image if the actual image is not found
    private void setDefaultImage(ImageView imageView) {
        try {
            // Try to load a default placeholder image
            Image defaultImage = new Image(getClass().getResourceAsStream("/com/example/resturant/images/default_food.png"));
            imageView.setImage(defaultImage);
        } catch (Exception e) {
            // If even default image is not found, just leave it empty
            System.out.println("Default image also not found");
        }
    }

    // ================= CALCULATE TOTAL =================
    @FXML
    private void calculateTotal() {

        double total = 0;

        if(chkFood1.isSelected())
            total += qtyFood1.getValue()*65;

        if(chkFood2.isSelected())
            total += qtyFood2.getValue()*70;

        if(chkFood3.isSelected())
            total += qtyFood3.getValue()*60;

        Toggle selected = dessertGroup.getSelectedToggle();

        if(selected!=null){
            RadioButton rb = (RadioButton) selected;

            if(rb.getText().contains("18")) total+=18;
            if(rb.getText().contains("25")) total+=25;
            if(rb.getText().contains("15")) total+=15;
        }

        String drink = comboDrinks.getValue();

        if(drink!=null){

            if(drink.contains("M6")) total+=6;
            if(drink.contains("M10")) total+=10;
            if(drink.contains("M12")) total+=12;
            if(drink.contains("M15")) total+=15;
            if(drink.contains("M20")) total+=20;
        }

        txtTotal.setText(String.format("%.2f",total));

        // If credit card is selected, update paid amount automatically
        if (rbCreditCard.isSelected()) {
            txtPaid.setText(String.format("%.2f", total));
        }
    }

    // ================= PROCESS PAYMENT =================
    @FXML
    private void processPayment() {

        try {
            double total = Double.parseDouble(txtTotal.getText());

            if (total <= 0) {
                showAlert("Please select items before processing payment.");
                return;
            }

            RadioButton selectedPayment = (RadioButton) paymentGroup.getSelectedToggle();
            String paymentMethod = selectedPayment.getText();

            if (selectedPayment == rbCash) {
                processCashPayment(total);
            } else if (selectedPayment == rbCreditCard) {
                processCreditCardPayment(total);
            }

        } catch (NumberFormatException e) {
            showAlert("Invalid total amount.");
        }
    }

    private void processCashPayment(double total) {
        try {
            double paid = Double.parseDouble(txtPaid.getText());

            if (paid < total) {
                showAlert("Insufficient payment. Please enter amount equal to or greater than total.");
                return;
            }

            double change = paid - total;
            txtChange.setText(String.format("%.2f", change));

            // Save transaction
            String receipt = buildReceipt(total, paid, change, "CASH");
            UsersServices.saveTransaction(receipt);

            showAlert("Cash payment processed successfully!\nChange: M" + String.format("%.2f", change));

        } catch (NumberFormatException e) {
            showAlert("Please enter a valid amount in the 'Paid' field.");
        }
    }

    private void processCreditCardPayment(double total) {
        // Validate card details
        if (!validateCardDetails()) {
            return;
        }

        // In a real application, you would integrate with a payment gateway here
        // For this example, we'll simulate a successful credit card payment

        txtPaid.setText(String.format("%.2f", total));
        txtChange.setText("0.00");

        // Save transaction with masked card number
        String maskedCard = "****-****-****-" +
                txtCardNumber.getText().substring(Math.max(0, txtCardNumber.getText().length() - 4));

        String receipt = buildReceipt(total, total, 0, "CREDIT CARD (" + maskedCard + ")");
        UsersServices.saveTransaction(receipt);

        showAlert("Credit card payment processed successfully!\nCard: " + maskedCard);

        // Clear card details for security
        clearCardDetails();
    }

    private boolean validateCardDetails() {
        String cardNumber = txtCardNumber.getText().replaceAll("\\s", "");
        String cardHolder = txtCardHolder.getText();
        String expiryDate = txtExpiryDate.getText();
        String cvv = txtCVV.getText();

        // Basic validation
        if (cardNumber.isEmpty() || cardNumber.length() < 16) {
            showAlert("Please enter a valid 16-digit card number.");
            return false;
        }

        if (cardHolder.isEmpty()) {
            showAlert("Please enter the card holder name.");
            return false;
        }

        if (expiryDate.isEmpty() || !expiryDate.matches("\\d{2}/\\d{2}")) {
            showAlert("Please enter a valid expiry date (MM/YY).");
            return false;
        }

        if (cvv.isEmpty() || cvv.length() < 3) {
            showAlert("Please enter a valid CVV (3-4 digits).");
            return false;
        }

        return true;
    }

    private void clearCardDetails() {
        txtCardNumber.clear();
        txtCardHolder.clear();
        txtExpiryDate.clear();
        txtCVV.clear();
    }

    // ================= RECEIPT =================
    private String buildReceipt(double total, double paid, double change, String paymentMethod) {
        StringBuilder r = new StringBuilder();

        r.append("=== RESTAURANT RECEIPT ===\n");
        r.append("Date: ").append(new java.util.Date()).append("\n");
        r.append("==========================\n");
        r.append("Items Sold:\n");

        if(chkFood1.isSelected())
            r.append("Rice & Beef x ").append(qtyFood1.getValue()).append(" = M").append(qtyFood1.getValue()*65).append("\n");

        if(chkFood2.isSelected())
            r.append("Rice & Chicken x ").append(qtyFood2.getValue()).append(" = M").append(qtyFood2.getValue()*70).append("\n");

        if(chkFood3.isSelected())
            r.append("Macaroni & Beef x ").append(qtyFood3.getValue()).append(" = M").append(qtyFood3.getValue()*60).append("\n");

        Toggle selected = dessertGroup.getSelectedToggle();
        if(selected != null)
            r.append(((RadioButton)selected).getText()).append("\n");

        if(comboDrinks.getValue() != null)
            r.append(comboDrinks.getValue()).append("\n");

        r.append("\n--------------------------\n");
        r.append("SUBTOTAL: M").append(String.format("%.2f", total)).append("\n");
        r.append("Payment Method: ").append(paymentMethod).append("\n");
        r.append("PAID: M").append(String.format("%.2f", paid)).append("\n");
        r.append("CHANGE: M").append(String.format("%.2f", change)).append("\n");
        r.append("==========================\n");
        r.append("Thank you for dining with us!\n");

        return r.toString();
    }

    // ================= RESET =================
    @FXML
    private void resetSystem() {
        chkFood1.setSelected(false);
        chkFood2.setSelected(false);
        chkFood3.setSelected(false);

        qtyFood1.getValueFactory().setValue(0);
        qtyFood2.getValueFactory().setValue(0);
        qtyFood3.getValueFactory().setValue(0);

        dessertGroup.selectToggle(null);
        comboDrinks.setValue(null);

        txtTotal.clear();
        txtPaid.clear();
        txtChange.clear();

        // Reset payment method to cash
        rbCash.setSelected(true);
        cardDetailsVBox.setVisible(false);

        // Clear card details
        clearCardDetails();
    }

    // ================= EXIT =================
    @FXML
    private void exitSystem() {
        Stage stage = (Stage) txtTotal.getScene().getWindow();
        stage.close();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Notice");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // ================= SALES =================
    @FXML
    private void openFileManager() {
        Stage stage = new Stage();
        stage.setTitle("Sales Records");

        TextArea textArea = new TextArea();
        textArea.setEditable(false);

        try(Scanner scanner = new Scanner(new java.io.File("sales.txt"))) {
            StringBuilder sb = new StringBuilder();
            while(scanner.hasNextLine())
                sb.append(scanner.nextLine()).append("\n");
            textArea.setText(sb.toString());
        } catch(FileNotFoundException e) {
            textArea.setText("No sales recorded yet.");
        }

        VBox root = new VBox(textArea);
        root.setSpacing(10);
        root.setStyle("-fx-padding:10;");

        stage.setScene(new javafx.scene.Scene(root,500,400));
        stage.show();
    }

    public void calculateChange(ActionEvent actionEvent) {
    }
}