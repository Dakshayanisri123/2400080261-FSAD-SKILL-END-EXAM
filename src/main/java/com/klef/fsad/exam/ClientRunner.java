package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.Scanner;

@Component
public class ClientRunner implements CommandLineRunner 
{
    @Autowired
    private DepartmentService service;

    @Override
    public void run(String... args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Insert");
        System.out.println("2. Delete");
        System.out.print("Enter choice: ");
        int ch = sc.nextInt();

        if(ch == 1) 
        {
            sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Description: ");
            String desc = sc.nextLine();

            System.out.print("Status: ");
            String status = sc.nextLine();

            Department d = new Department(name, desc, new Date(), status);
            service.insertDepartment(d);

            System.out.println("Inserted Successfully");
        } 
        else if(ch == 2) 
        {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();

            if(service.deleteDepartment(id))
                System.out.println("Deleted Successfully");
            else
                System.out.println("Not Found");
        }
    }
}