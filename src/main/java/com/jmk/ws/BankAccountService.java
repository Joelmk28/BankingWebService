package com.jmk.ws;

import java.util.Date;
import java.util.List;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import jakarta.jws.WebParam;


@WebService(serviceName = "BankWS")
public class BankAccountService {

//NB ; les @webMethod,@webParam sont optionnels, ils sont utilisés pour spécifier le nom de l'opération et les paramètres. 
//pour les methodes et paramettres qui seront utilises dans le WSDL.


    @WebMethod(operationName = "convertionFrancDollars")
    public double convertToDollars(@WebParam(name = "montant") double amount) {
        return amount / 2200;
    }

    @WebMethod(operationName = "RecuperationCompte")
    public Account getAccount(@WebParam(name = "numeroCompte") String accountNumber) {
        return new Account(accountNumber, 100000, new Date());
    }

    @WebMethod(operationName = "ListeDesComptes")
    public List<Account> listAccounts() {
        return List.of(
            new Account("1234567890", 100000, 
            new Date()), new Account("1234567891", 200000, new Date()),
            new Account("1234567892", 300000, new Date()),
            new Account("1234567893", 400000, new Date()),
            new Account("1234567894", 500000, new Date()),
            new Account("1234567895", 600000, new Date()),
            new Account("1234567896", 700000, new Date()),
            new Account("1234567897", 800000, new Date()),
            new Account("1234567898", 900000, new Date()),
            new Account("1234567899", 1000000, new Date())
        );
    }
}