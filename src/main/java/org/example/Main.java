package org.example;

import org.example.VehicleService.VehicleService;

import javax.swing.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main{
    public static void main(String[] args){
        VehicleService vehicleService=new VehicleService();
        vehicleService.startService();


    }
}
