package org.example;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        PhoneManagerList pm=new PhoneManagerList();
        pm.addPhone(new Phone(101,"iPhone 13","Apple",12,999.99,"15-09-2021"));
        pm.addPhone(new Phone(102,"Galaxy S21","Samsung",64,799.99,"29-01-2021"));
        pm.addPhone(new Phone(103,"Pixel 6","Google",50,599.99,"28-10-2021"));
        pm.showList();
        pm.removePhoneById(103);
        pm.showList();

        System.out.println();
        System.out.println();
        PhoneManagerMap pm2=new PhoneManagerMap();
        pm2.addPhone(new Phone(201,"iPhone 14","Apple",12,1099.99,"07-09-2022"));
        pm2.addPhone(new Phone(202,"Galaxy S22","Samsung",64,899.99,"25-02-2022"));
        pm2.addPhone(new Phone(203,"Pixel 7","Google",50,699.99,"13-10-2022"));
        pm2.showPhones();
        pm2.removePhoneById(202);
        pm2.showPhones();
        pm2.sortPhonesByName();
        pm2.sortByDate();
        pm2.showPhones();
    }
}
