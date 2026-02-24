package org.example.PhoneManager;

import java.util.*;

class PhoneManagerList extends Phone{

    List<Phone> phones = new ArrayList<>();

    public void addPhone(Phone phone) {
        phones.add(phone);
    }

    public void removePhoneById(int id) {
        Iterator<Phone> iterator = phones.iterator();
        while (iterator.hasNext()) {
            Phone p = iterator.next();
            if (p.id == id) {
                iterator.remove();
            }
        }
    }

    public void sortByDate(String date){
        Collections.sort(phones,(a, b)->{
            String[] ad=a.date.split("-");
            String[] bd=b.date.split("-");
            int aday=Integer.parseInt(ad[0]);
            int amonth=Integer.parseInt(ad[1]);
            int ayear=Integer.parseInt(ad[2]);
            int bday=Integer.parseInt(bd[0]);
            int bmonth=Integer.parseInt(bd[1]);
            int byear=Integer.parseInt(bd[2]);
            if(ayear!=byear)
                return Integer.compare(ayear,byear);
            else if(amonth!=bmonth)
                return Integer.compare(amonth,bmonth);
            else
                return Integer.compare(aday,bday);
        });
    }
    public void sortPhonesByName() {
        Collections.sort(phones, (a, b) -> b.name.compareTo(a.name));
    }
    public void sortPhonesByCameraPixels() {
        Collections.sort(phones, (a, b) -> Integer.compare(a.Camera_pixels, b.Camera_pixels));
    }
    public void sortPhonesByPrice() {
        //Collections.sort(phones, (a, b) -> Double.compare(a.price, b.price));
        Collections.sort(phones, Comparator.comparing(Phone::getPrice));
    }
    public List<Phone> filterPhonesByBrand(String brand) {
        List<Phone> filtered = new ArrayList<>();
        for (Phone p : phones) {
            String b = p.brand.toLowerCase();
            if (b.equals(brand)) {
                filtered.add(p);
            }
        }
        return filtered;
    }

    public void showList() {
        if(phones.size()==0)
            System.out.print("Empty List\n");
        else {
            for (Phone p : phones) {
                System.out.print("ID: " + p.id + " Name: " + p.name + " Brand: " + p.brand + " Camera Pixels: " + p.Camera_pixels + " Price: " + p.price+"\n");
            }
        }
    }
}
