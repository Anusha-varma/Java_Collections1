package org.example.PhoneManager;
import java.util.*;
public class PhoneManagerMap extends Phone{
    Map<Integer,Phone> phoneMap = new HashMap<>();

    public void addPhone(Phone phone) {
        phoneMap.put(phone.id, phone);
    }

    public void removePhoneById(int id) {
        phoneMap.remove(id);
    }

    public void showPhones() {
        for (Phone p : phoneMap.values()) {
            System.out.println("ID: " + p.id + ", Name: " + p.name + ", Brand: " + p.brand + ", Camera Pixels: " + p.Camera_pixels + ", Price: " + p.price);
        }
    }

    public List<Phone> filterPhonesByBrand(String brand) {
        List<Phone> filtered = new ArrayList<>();
        for (Phone p : phoneMap.values()) {
            String b = p.brand.toLowerCase();
            if (b.equals(brand)) {
                filtered.add(p);
            }
        }
        return filtered;
    }

    public void sortById(){
        List<Map.Entry<Integer, Phone>> entries = new ArrayList<>(phoneMap.entrySet());
        Collections.sort(entries, (a, b) -> Integer.compare(a.getKey(), b.getKey()));
        phoneMap.clear();
        for (Map.Entry<Integer, Phone> entry : entries) {
            phoneMap.put(entry.getKey(), entry.getValue());
        }
    }
    public void sortByDate(){
        List<Map.Entry<Integer, Phone>> entries = new ArrayList<>(phoneMap.entrySet());
        Collections.sort(entries, (a, b) -> {
            String[] ad = a.getValue().date.split("-");
            String[] bd = b.getValue().date.split("-");
            int aday = Integer.parseInt(ad[0]);
            int amonth = Integer.parseInt(ad[1]);
            int ayear = Integer.parseInt(ad[2]);
            int bday = Integer.parseInt(bd[0]);
            int bmonth = Integer.parseInt(bd[1]);
            int byear = Integer.parseInt(bd[2]);
            if (ayear != byear)
                return Integer.compare(ayear, byear);
            else if (amonth != bmonth)
                return Integer.compare(amonth, bmonth);
            else
                return Integer.compare(aday, bday);
        });
        phoneMap.clear();
        for (Map.Entry<Integer, Phone> entry : entries) {
            phoneMap.put(entry.getKey(), entry.getValue());
        }
    }
    public void sortPhonesByName(){
        List<Map.Entry<Integer,Phone>> ent=new ArrayList<>(phoneMap.entrySet());
        Collections.sort(ent,(a,b)->a.getValue().name.compareTo(b.getValue().name));
        phoneMap.clear();
        for(Map.Entry<Integer,Phone> e:ent) {
            phoneMap.put(e.getKey(), e.getValue());
        }
    }
}
