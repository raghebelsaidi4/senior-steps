package net.senior.bll;

import net.senior.common.bean.CityBean;

import java.util.List;

public class App {

    public static void main(String[] args) {

//        SeniorBLGateway gateway = new SeniorBLGateway();
//
////        System.out.println("====================================");
//        System.out.println("       SENIOR PROJECT TESTING");
//        System.out.println("====================================");
//
//        testFindAllCities(gateway);
//
//        testAddCity(gateway);
//
//        testFindAllCities(gateway);
//
//        System.out.println("\n====================================");
//        System.out.println("       TESTING FINISHED");
//        System.out.println("====================================");
//    }
//
//    // =========================================
//    // TEST: FIND ALL CITIES
//    // =========================================
//
//    private static void testFindAllCities(SeniorBLGateway gateway) {
//
//        System.out.println("\n[TEST] Find All Cities");
//        System.out.println("------------------------------------");
//
//        try {
//
//            List<CityBean> cities = gateway.findAllCities();
//
//            if (cities == null || cities.isEmpty()) {
//                System.out.println("No cities found.");
//                return;
//            }
//
//            System.out.println("Total cities: " + cities.size());
//
//            for (CityBean city : cities) {
//
//                System.out.println("ID      : " + city.getId());
//                System.out.println("Name AR : " + city.getNameAr());
//                System.out.println("Name EN : " + city.getNameEn());
//                System.out.println("------------------------------------");
//            }
//
//            System.out.println("[SUCCESS] Find all cities completed.");
//
//        } catch (Exception e) {
//
//            System.out.println("[FAILED] Find all cities.");
//            e.printStackTrace();
//        }
//    }
//
//    // =========================================
//    // TEST: ADD CITY
//    // =========================================
//
//    private static void testAddCity(SeniorBLGateway gateway) {
//
//        System.out.println("\n[TEST] Add City");
//        System.out.println("------------------------------------");
//
//        try {
//
//            String nameAr = "الإسكندرية";
//            String nameEn = "Alexandria";
//
//            // Avoid inserting the same city again
//            List<CityBean> existingCities = gateway.findAllCities();
//
//            boolean alreadyExists = existingCities.stream()
//                    .anyMatch(city ->
//                            nameAr.equals(city.getNameAr())
//                                    || nameEn.equals(city.getNameEn())
//                    );
//
//            if (alreadyExists) {
//                System.out.println(
//                        "[SKIPPED] City already exists: " + nameEn
//                );
//                return;
//            }
//
//            CityBean city = new CityBean();
//
//            city.setNameAr(nameAr);
//            city.setNameEn(nameEn);
//
//            CityBean savedCity = gateway.addCity(city);
//
//            if (savedCity == null) {
//                System.out.println(
//                        "[FAILED] Add city returned null."
//                );
//                return;
//            }
//
//            System.out.println("[SUCCESS] City added.");
//            System.out.println("ID      : " + savedCity.getId());
//            System.out.println("Name AR : " + savedCity.getNameAr());
//            System.out.println("Name EN : " + savedCity.getNameEn());
//
//        } catch (Exception e) {
//
//            System.out.println("[FAILED] Add city.");
//            e.printStackTrace();
//        }
    }
}
