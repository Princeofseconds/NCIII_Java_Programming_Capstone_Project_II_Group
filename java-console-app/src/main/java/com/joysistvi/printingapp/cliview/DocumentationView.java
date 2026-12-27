package com.joysistvi.printingapp.cliview;

import java.awt.Desktop;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Console viewer for the capstone design and presentation documents.
 */
public class DocumentationView {

    private final ConsoleView console;

    public DocumentationView(ConsoleView console) {
        this.console = console;
    }

    public void showMenu() {
        boolean back = false;
        while (!back) {
            console.printHeader("SYSTEM DOCUMENTATION");
            System.out.println("[1] View ERD Summary");
            System.out.println("[2] View Use-Case Summary");
            System.out.println("[3] View Sample Run and Showcase");
            System.out.println("[4] View Scope and Limitations");
            System.out.println("[5] Open PDF Slides Externally");
            System.out.println("[0] Back");

            int choice = console.promptMenuChoice();
            switch (choice) {
                case 1 -> showErdSummary();
                case 2 -> showUseCaseSummary();
                case 3 -> showSampleShowcase();
                case 4 -> showScopeAndLimitations();
                case 5 -> openPdfSlides();
                case 0 -> back = true;
                default -> {
                    console.printError("Invalid menu choice.");
                    console.pause();
                }
            }
        }
    }

    private void showErdSummary() {
        console.printSubHeader("ENTITY RELATIONSHIP DIAGRAM SUMMARY");
        System.out.println("""
                Main tables and relationships:

                users        -> orders        one user can encode many orders
                customers    -> orders        one customer can place many orders
                services     -> orders        one service can be used in many orders
                services     -> service_options  one service has many options
                service_options -> orders     options are selected for orders
                orders       -> payments      one order can have many payments
                users        -> payments      one user can record many payments

                Important design notes:
                - service_options has the types SIZE, MATERIAL, and PRINT_TYPE.
                - orders stores the final unit_price and unit_cost when created.
                - orders does not store balance as a column.
                - balance is computed as total_amount minus total payments.

                Full document: docs/erd.md
                """);
        console.pause();
    }

    private void showUseCaseSummary() {
        console.printSubHeader("USE-CASE SUMMARY");
        System.out.println("""
                Staff use cases:
                - register a staff account
                - log in and log out
                - manage customer records
                - view the service catalog
                - create and track orders
                - record payments and view payment history

                Owner/Admin use cases:
                - perform staff operations
                - manage services, prices, costs, and options
                - manage user accounts
                - correct or delete payment records
                - archive, restore, or delete records
                - view sales and profit reports

                Customers do not log in. Staff or the owner encodes their orders.

                Full document: docs/use-case-diagram.md
                """);
        console.pause();
    }

    private void showSampleShowcase() {
        console.printSubHeader("SAMPLE RUN AND SHOWCASE");
        System.out.println("""
                Demo accounts:
                owner   / admin123  -> ADMIN
                staff01 / staff123  -> STAFF

                Expected sample report:
                Total Orders       : 3
                Total Sales        : PHP 4400.00
                Payments Collected : PHP 3100.00
                Unpaid Balance     : PHP 1300.00
                Estimated Cost     : PHP 2680.00
                Estimated Profit   : PHP 1720.00

                Best live demo:
                1. Log in as staff or register a staff account.
                2. Add a customer.
                3. Create a T-Shirt order using Large, Cotton, and DTF.
                4. Use quantity 10 and down payment PHP 1000.00.
                5. Show that the total becomes PHP 2000.00.
                6. Try to claim the order with balance and show rejection.
                7. Record the remaining payment, then claim the order.
                8. Log in as owner and open the sales report.

                Full document: docs/sample-showcase.md
                """);
        console.pause();
    }

    private void showScopeAndLimitations() {
        console.printSubHeader("SCOPE AND LIMITATIONS");
        System.out.println("""
                Current scope:
                - customer records
                - service, price, cost, and option catalog
                - order creation and status tracking
                - payment recording and history
                - staff/admin roles
                - sales and profit reports

                Current limitations:
                - console-based; no GUI windows
                - no printed receipt or invoice layout
                - no inventory or supplier management
                - profit is only an estimate based on encoded production cost
                - Java and web databases are separate
                - web email verification is simulated locally
                - not configured for public internet deployment

                Full presentation script: docs/java-presentation-script.md
                """);
        console.pause();
    }

    private void openPdfSlides() {
        Path pdf = Path.of("docs", "java-presentation-slides.pdf");
        if (!Files.exists(pdf)) {
            pdf = Path.of("..", "docs", "java-presentation-slides.pdf");
        }

        if (!Files.exists(pdf)) {
            console.printError("PDF slides were not found. Expected path: docs/java-presentation-slides.pdf");
            console.pause();
            return;
        }

        if (!Desktop.isDesktopSupported()) {
            console.printError("Opening external files is not supported in this Java environment.");
            System.out.println("You can open this file manually: " + pdf.toAbsolutePath());
            console.pause();
            return;
        }

        try {
            Desktop.getDesktop().open(pdf.toFile());
            console.printSuccess("PDF slides opened externally.");
        } catch (IOException | IllegalArgumentException e) {
            console.printError("Could not open the PDF automatically: " + e.getMessage());
            System.out.println("You can open this file manually: " + pdf.toAbsolutePath());
        }
        console.pause();
    }
}
