package org.example.VehicleService;

import org.example.Vehicle.Vehicle;

import java.util.Scanner;

public class VehicleService {
    Scanner sc=new Scanner(System.in);
    Vehicle vehicle=new Vehicle();
    public void startService(){
        System.out.println("Welcome to Vehicle rental service!!!");
        try{
            System.out.print("Please enter your Preference (Bike/ Car): ");
            String vehicleType=sc.nextLine();
            vehicle.setVehicleType(vehicleType);
            if(vehicleType.equalsIgnoreCase("bike")){
                System.out.print("We provide 3 types of bike service (Kawasaki, KTM, Bajaj): ");
                String vehicleBrand=sc.nextLine();
                vehicle.setVehicleBrand(vehicleBrand);
                if(vehicleBrand.equalsIgnoreCase("kawasaki")){
                    System.out.print("We provide 2 bike of this brand (Ninja / H2 ):");
                    String vehicleName=sc.nextLine();
                    vehicle.setVehicleName(vehicleName);
                    if(vehicleName.equalsIgnoreCase("ninja")){
                        System.out.println("You Bill of renting this vehicle is Rs 25000/ day.");
                        System.out.print("Please enter the number of days you want to rent this vehicle: ");
                        int days=sc.nextInt();
                        System.out.println("You are renting: "+ vehicle.getInfo());
                        System.out.println("Your total is : "+days*25000);
                    }
                    else if(vehicleName.equalsIgnoreCase("h2")){
                        System.out.println("You Bill of renting this vehicle is Rs 30000/ day.");
                        System.out.print("Please enter the number of days you want to rent this vehicle: ");
                        int days=sc.nextInt();
                        System.out.println("You are renting: "+ vehicle.getInfo());
                        System.out.println("Your total is : "+days*30000);
                    }

                }
                else if(vehicleBrand.equalsIgnoreCase("ktm")){
                    System.out.print("We provide 2 bike of this brand (Duke 200 / Duke 390 ):");
                    String vehicleName=sc.nextLine();
                    vehicle.setVehicleName(vehicleName);
                    if(vehicleName.equalsIgnoreCase("duke200") || vehicleName.equalsIgnoreCase("duke 200")){
                        System.out.println("You Bill of renting this vehicle is Rs 10000/ day.");
                        System.out.print("Please enter the number of days you want to rent this vehicle: ");
                        int days=sc.nextInt();
                        System.out.println("You are renting: "+ vehicle.getInfo());
                        System.out.println("Your total is : "+days*10000);
                    }
                    else if(vehicleName.equalsIgnoreCase("duke390") || vehicleName.equalsIgnoreCase("duke 390")){
                        System.out.println("You Bill of renting this vehicle is Rs 12000/ day.");
                        System.out.print("Please enter the number of days you want to rent this vehicle: ");
                        int days=sc.nextInt();
                        System.out.println("You are renting: "+ vehicle.getInfo());
                        System.out.println("Your total is : "+days*12000);
                    }
                }
                else if(vehicleBrand.equalsIgnoreCase("bajaj")) {
                    System.out.print("We provide 2 bike of this brand (avenger / pulsar ):");
                    String vehicleName = sc.nextLine();
                    vehicle.setVehicleName(vehicleName);
                    if(vehicleName.equalsIgnoreCase("avenger")){
                        System.out.println("You Bill of renting this vehicle is Rs 7000/ day.");
                        System.out.print("Please enter the number of days you want to rent this vehicle: ");
                        int days=sc.nextInt();
                        System.out.println("You are renting: "+ vehicle.getInfo());
                        System.out.println("Your total is : "+days*7000);
                    }
                    else if(vehicleName.equalsIgnoreCase("pulsar")){
                        System.out.println("You Bill of renting this vehicle is Rs 10000/ day.");
                        System.out.print("Please enter the number of days you want to rent this vehicle: ");
                        int days=sc.nextInt();
                        System.out.println("You are renting: "+ vehicle.getInfo());
                        System.out.println("Your total is : "+days*10000);
                    }
                }
            }
            else if(vehicleType.equalsIgnoreCase("car")){
                System.out.print("We provide 2 types of car (Honda / Mahindra): ");
                String vehicleBrand=sc.nextLine();
                vehicle.setVehicleBrand(vehicleBrand);
                if(vehicleBrand.equalsIgnoreCase("honda")){
                    System.out.print("We provide 2 types of cars of this brand (civic / city): ");
                    String vehicleName=sc.nextLine();
                    vehicle.setVehicleName(vehicleName);
                    if(vehicleName.equalsIgnoreCase("civic")){
                        System.out.println("You Bill of renting this vehicle is Rs 7000/ day.");
                        System.out.print("Please enter the number of days you want to rent this vehicle: ");
                        int days=sc.nextInt();
                        System.out.println("You are renting: "+ vehicle.getInfo());
                        System.out.println("Your total is : "+days*7000);
                    }
                    else if(vehicleName.equalsIgnoreCase("city")){
                        System.out.println("You Bill of renting this vehicle is Rs 10000/ day.");
                        System.out.print("Please enter the number of days you want to rent this vehicle: ");
                        int days=sc.nextInt();
                        System.out.println("You are renting: "+ vehicle.getInfo());
                        System.out.println("Your total is : "+days*10000);
                    }
                }
                else if(vehicleBrand.equalsIgnoreCase("mahindra")){
                    System.out.print("We provide 2 type of cars of this brand (Thar / Sumo):");
                    String vehicleName=sc.nextLine();
                    vehicle.setVehicleName(vehicleName);
                    if(vehicleName.equalsIgnoreCase("thar")){
                        System.out.println("You Bill of renting this vehicle is Rs 15000/ day.");
                        System.out.print("Please enter the number of days you want to rent this vehicle: ");
                        int days=sc.nextInt();
                        System.out.println("You are renting: "+ vehicle.getInfo());
                        System.out.println("Your total is : "+days*15000);
                    }
                    else if(vehicleName.equalsIgnoreCase("sumo")){
                        System.out.println("You Bill of renting this vehicle is Rs 12000/ day.");
                        System.out.print("Please enter the number of days you want to rent this vehicle: ");
                        int days=sc.nextInt();
                        System.out.println("You are renting: "+ vehicle.getInfo());
                        System.out.println("Your total is : "+days*12000);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error occured");
        }

    }

}
