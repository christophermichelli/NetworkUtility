package edu.monmouth.networkutility;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class NetworkUtility {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            printMenu();  // display option for user
            int choice = getUserChoice();

            // based on their choice execute appropriate method which handles all exceptions
            switch (choice) {
                case 1 -> resolveDomainNameToIP();
                case 2 -> getDNSnameForIP();
                case 3 -> displayLocalHostInfo();
                case 4 -> checkReachability();
                case 5 -> {
                    System.out.println("Exiting program");
                    return;
                }
                default -> System.out.println("Invalid option, please try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- Network Utility Tool ---");
        System.out.println("1. Resolve Domain Name to IP");
        System.out.println("2. Retrieve DNS name given IP");
        System.out.println("3. Display Local Host Info");
        System.out.println("4. Determine Reachability");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
    }

    private static int getUserChoice() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1; // Invalid input
        }
    }

    private static void resolveDomainNameToIP() {
        // prompt & retrieve domain name
        System.out.print("Enter the domain name: ");
        String domain = scanner.nextLine();

        try {
            // get the full set of IPs for this hostname
            InetAddress[] addresses = InetAddress.getAllByName(domain);

            System.out.println("IP Addresses:");
            for (InetAddress addr : addresses) {
                System.out.println(addr.getHostAddress());
            }

            System.out.println("Host Name: " + addresses[0].getHostName());
            System.out.println("Fully Qualified Domain Name: " + addresses[0].getCanonicalHostName());

        } catch (UnknownHostException e) {
            System.out.println("Error, Unable to resolve the domain.");
        }
    }

    private static void getDNSnameForIP() {
        // prompt & retrieve IP address
        System.out.print("Enter the IP address: ");
        String ip = scanner.nextLine();

        try {
            // determine DNS name for the IP address
            InetAddress address = InetAddress.getByName(ip);

            System.out.println("Host Name: " + address.getHostName());
            System.out.println("Fully Qualified Domain Name: " + address.getCanonicalHostName());

        } catch (UnknownHostException e) {
            System.out.println("Error, Unable to resolve the IP address.");
        }
    }

    private static void displayLocalHostInfo() {
        try {
            // print your local hosts IP address, hostname & fully qualifies domain name
            InetAddress localHost = InetAddress.getLocalHost();

            System.out.println("IP Address: " + localHost.getHostAddress());
            System.out.println("Host Name: " + localHost.getHostName());
            System.out.println("Fully Qualified Domain Name: " + localHost.getCanonicalHostName());

        } catch (UnknownHostException e) {
            System.out.println("Error, Unable to retrieve the local host info.");
        }
    }

    private static void checkReachability() {
        // prompt & retrieve either a hostname or IP address
        System.out.print("Enter the domain or IP: ");
        String input = scanner.nextLine();

        try {
            InetAddress address = InetAddress.getByName(input);

            // determine if this is reachable within 3 seconds-print result either way
            boolean reachable = address.isReachable(3000);

            if (reachable) {
                System.out.println("Host is reachable.");
            } else {
                System.out.println("Host is not reachable.");
            }

        } catch (IOException e) {
            System.out.println("Error, Unable to check the reachability.");
        }
    }
}