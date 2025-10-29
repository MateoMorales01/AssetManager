package com.pluralsight;

import java.util.ArrayList;

public class AssetApp {
    public static void main(String[] args) {

        ArrayList<Asset>assets = new ArrayList<>();

        Asset house1 = new House("Atlanta","10-29-2025",400000, "56 S Elm St.", 3,  2500, 300);
        Asset house2 = new House("Chicago","12-22-2014",250000, "31 Bryn Mawr Rd.",3,1200,200 );
        Asset vehicle1 = new Vehicle("Honda", "02-14-2017", 4000,"civic", 2004, 10000 );
        Asset vehicle2 = new Vehicle("Ford", "05-27-2019", 300000, "Focus", 2019, 60000);

        assets.add(house1);
        assets.add(house2);
        assets.add(vehicle1);
        assets.add(vehicle2);

        for (Asset a:assets){
            System.out.printf("""
                    Description: %s
                    Date acquired: %s
                    Paid: %.2f
                    Cost: %.2f
                    """, a.getDescription(), a.getDateAquired(), a.getOriginalCost(), a.getValue());

            if (a instanceof House) {
                System.out.printf("""
                        Address: %s
                        """,((House)a).getAddress());
            } else if (a instanceof Vehicle) {
                System.out.printf("""
                        year: %s
                        make/model: %s
                        """,((Vehicle)a).getYear(),((Vehicle)a).getMakeModel());
            }
        }
    }
}
