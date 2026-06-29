package com.example.creditcard;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

public class creditCardController
{
    @javafx.fxml.FXML
    private RadioButton visaRadioButton;
    @javafx.fxml.FXML
    private ComboBox<String> gatewayNameForFilteringCB;
    @javafx.fxml.FXML
    private TextField holderNameTF;
    @javafx.fxml.FXML
    private TableView<CreditCard> creditCardTV;
    @javafx.fxml.FXML
    private TableColumn<String,CreditCard> gatewayNameTC;
    @javafx.fxml.FXML
    private TableColumn<String,CreditCard> holderNameTC;
    @javafx.fxml.FXML
    private DatePicker dateOfExpiryDP;
    @javafx.fxml.FXML
    private TableColumn<Float,CreditCard> cardLimitTC;
    @javafx.fxml.FXML
    private RadioButton masterCardRadioButton;
    @javafx.fxml.FXML
    private TextField creditLimitTF;
    @javafx.fxml.FXML
    private ComboBox<String> cardTypeCB;
    @javafx.fxml.FXML
    private ToggleGroup gatewayName;
    @javafx.fxml.FXML
    private TextField cardLimitForFilteringTF;
    @javafx.fxml.FXML
    private TextField cardNoTF;
    @javafx.fxml.FXML
    private TableColumn<Float,CreditCard> cardNoTC;
    @javafx.fxml.FXML
    private Label messageLabel;

    private ArrayList<CreditCard> cardList = new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {
        cardTypeCB.getItems().addAll("(silver","gold","platinum","titanium");
        cardNoTC.setCellValueFactory(new PropertyValueFactory<>("cardNo"));
        holderNameTC.setCellValueFactory(new PropertyValueFactory<>("holderName"));
        gatewayNameTC.setCellValueFactory(new PropertyValueFactory<>("gatewayName"));
        cardLimitTC.setCellValueFactory(new PropertyValueFactory<>("creditLimit"));



    }

    @javafx.fxml.FXML
    public void searchAndLoadTableButtonOA(ActionEvent actionEvent) {
        creditCardTV.getItems().clear();
        for(CreditCard creditCard : cardList){
            if(gatewayNameForFilteringCB.getValue().equals(creditCard.getGatewayName()) && creditCard.getCreditLimit() >= Float.parseFloat(cardLimitForFilteringTF.getText())){
                creditCardTV.getItems().add(creditCard);
            }

        }


    }

    @javafx.fxml.FXML
    public void validateAndAddNewCardToArrayListButtonOA(ActionEvent actionEvent) {
        if (cardNoTF.getText().length() != 16){
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("You failed to match the criteria");
            a.showAndWait();
            return;

        }if(gatewayName.equals("Visa")){
            if(cardNoTF.getText().charAt(0) !=4){
                Alert a = new Alert(Alert.AlertType.ERROR);
                a.setContentText("You failed to match the criteria");
                a.showAndWait();
                return;

            }
            else if(gatewayName.equals("Mastercard")){
                if (cardNoTF.getText().charAt(0)!=5){
                    Alert a = new Alert(Alert.AlertType.ERROR);
                    a.setContentText("You failed to match the criteria");
                    a.showAndWait();
                    return;
                }



            }

        }

        String gatewayName="";
        if(visaRadioButton.isSelected()){
            gatewayName = "Visa";
        }else if(masterCardRadioButton.isSelected()){
            gatewayName = "MasterCard";

        }
        CreditCard cc = new CreditCard(
            cardNoTF.getText(),holderNameTF.getText(),gatewayName, cardTypeCB.getValue(),dateOfExpiryDP.getValue(),Float.parseFloat(creditLimitTF.getText()));
        cardList.add(cc);
        creditCardTV.getItems().clear();
        creditCardTV.getItems().addAll(cardList);


    }

    @javafx.fxml.FXML
    public void showAverageCreditLimitFromLoadedTableViewButtonOA(ActionEvent actionEvent) {
       float sum = 0;
       for(CreditCard cc: creditCardTV.getItems()){
           sum += cc.getCreditLimit();

       }
       float avgCreditLimit = sum/creditCardTV.getItems().size();
       String strAvgCreditLimit = Float.toString(avgCreditLimit);
       messageLabel.setText(strAvgCreditLimit);

    }
}