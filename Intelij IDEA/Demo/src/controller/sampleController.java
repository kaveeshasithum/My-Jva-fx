package controller;

import javafx.event.ActionEvent;
import javafx.scene.control.TextField;
import model.User;

public class sampleController {

    public TextField txtCusName;
    public TextField txtCusId;
    public TextField txtCusEmail;
    public TextField txtCusSalary;
    public TextField txtCusAddres;
    public TextField txtPostcode;

    public void btnAddAction(ActionEvent actionEvent) {

        int id = Integer.parseInt(txtCusId.getText());
        String name = txtCusName.getText();
        String email = txtCusEmail.getText();
        String address = txtCusAddres.getText();
        String postcode = txtPostcode.getText();
        double salary = Double.parseDouble(txtCusSalary.getText());

        User user = new User(id, name, address, email, postcode, salary);

        System.out.println(user);

    }


}