package com.example.main;

import com.example.entity.*;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class MainApp {
    private static Scanner scanner = new Scanner(System.in);
    private static SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("      WAREHOPS LITE - WAREHOUSE SYSTEM");
        System.out.println("=========================================");
        
        boolean exit = false;
        while (!exit) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    registerWarehouse(); // UC-CRUD-01
                    break;
                case 2:
                    registerProduct(); // UC-CRUD-02
                    break;
                case 3:
                    registerSupplier(); // UC-CRUD-03
                    break;
                case 4:
                    createBinLocation(); // UC-CRUD-04
                    break;
                case 5:
                    createPurchaseReceipt(); // UC-CRUD-05
                    break;
                case 6:
                    createSalesOrder(); // UC-CRUD-06
                    break;
                case 7:
                    dispatchShipment(); // UC-CRUD-07
                    break;
                case 8:
                    confirmDelivery(); // UC-CRUD-08
                    break;
                case 9:
                    processReturn(); // UC-CRUD-09
                    break;
                case 10:
                    deactivateProduct(); // UC-CRUD-10
                    break;
                case 11:
                    runReports();
                    break;
                case 0:
                    exit = true;
                    System.out.println("Exiting system. Goodbye!");
                    HibernateUtil.shutdown();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }
    
    // ==================== DISPLAY MAIN MENU ====================
    private static void displayMainMenu() {
        System.out.println("\n===== MAIN MENU =====");
        System.out.println("1. Register Warehouse (UC-CRUD-01)");
        System.out.println("2. Register Product (UC-CRUD-02)");
        System.out.println("3. Register Supplier (UC-CRUD-03)");
        System.out.println("4. Create Bin Location (UC-CRUD-04)");
        System.out.println("5. Create Purchase Receipt (UC-CRUD-05)");
        System.out.println("6. Create Sales Order (UC-CRUD-06)");
        System.out.println("7. Dispatch Shipment (UC-CRUD-07)");
        System.out.println("8. Confirm Delivery (UC-CRUD-08)");
        System.out.println("9. Process Return (UC-CRUD-09)");
        System.out.println("10. Deactivate Product (UC-CRUD-10)");
        System.out.println("11. Run HQL Reports");
        System.out.println("0. Exit");
        System.out.println("=====================");
    }
    
    // ==================== UC-CRUD-01: Register Warehouse ====================
    private static void registerWarehouse() {
        System.out.println("\n--- UC-CRUD-01: Register Warehouse ---");
        
        int warehouseId = getIntInput("Enter Warehouse ID: ");
        
        // Check if warehouse ID already exists
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Warehouse existing = session.get(Warehouse.class, warehouseId);
            if (existing != null) {
                System.out.println("Error: Warehouse ID " + warehouseId + " already exists!");
                return;
            }
        }
        
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter City: ");
        String city = scanner.nextLine();
        
        System.out.print("Enter Status (ACTIVE/INACTIVE): ");
        String status = scanner.nextLine();
        
        // Save warehouse
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            
            Warehouse warehouse = new Warehouse(warehouseId, name, city, status);
            session.save(warehouse);
            
            transaction.commit();
            System.out.println("✓ Warehouse registered successfully!");
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    // ==================== UC-CRUD-02: Register Product Master ====================
    private static void registerProduct() {
        System.out.println("\n--- UC-CRUD-02: Register Product Master ---");
        
        int productId = getIntInput("Enter Product ID: ");
        
        System.out.print("Enter SKU: ");
        String sku = scanner.nextLine();
        
        // Check if SKU already exists
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Product existing = session.createQuery(
                "FROM Product WHERE sku = :sku", Product.class)
                .setParameter("sku", sku)
                .uniqueResult();
            if (existing != null) {
                System.out.println("Error: SKU " + sku + " already exists!");
                return;
            }
        }
        
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Category: ");
        String category = scanner.nextLine();
        
        double unitPrice = getDoubleInput("Enter Unit Price: ");
        int reorderLevel = getIntInput("Enter Reorder Level: ");
        
        System.out.print("Enter Status (ACTIVE/INACTIVE): ");
        String status = scanner.nextLine();
        
        // Save product
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            
            Product product = new Product(productId, sku, name, category, 
                                         unitPrice, reorderLevel, status);
            session.save(product);
            
            transaction.commit();
            System.out.println("✓ Product registered successfully!");
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    // ==================== UC-CRUD-03: Register Supplier ====================
    private static void registerSupplier() {
        System.out.println("\n--- UC-CRUD-03: Register Supplier ---");
        
        int supplierId = getIntInput("Enter Supplier ID: ");
        
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter GST Number: ");
        String gstNumber = scanner.nextLine();
        
        // Simple GST validation
        if (gstNumber.length() < 12 || gstNumber.length() > 15) {
            System.out.println("Error: GST number must be 12-15 characters!");
            return;
        }
        
        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();
        
        System.out.print("Enter City: ");
        String city = scanner.nextLine();
        
        System.out.print("Enter Status: ");
        String status = scanner.nextLine();
        
        // Save supplier
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            
            Supplier supplier = new Supplier(supplierId, name, gstNumber, phone, city, status);
            session.save(supplier);
            
            transaction.commit();
            System.out.println("✓ Supplier registered successfully!");
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    // ==================== UC-CRUD-04: Create Bin Location ====================
    private static void createBinLocation() {
        System.out.println("\n--- UC-CRUD-04: Create Bin Location ---");
        
        int binId = getIntInput("Enter Bin ID: ");
        int warehouseId = getIntInput("Enter Warehouse ID: ");
        
        // Check if warehouse exists
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Warehouse warehouse = session.get(Warehouse.class, warehouseId);
            if (warehouse == null) {
                System.out.println("Error: Warehouse ID " + warehouseId + " does not exist!");
                return;
            }
        }
        
        System.out.print("Enter Bin Code: ");
        String code = scanner.nextLine();
        
        // Check if code already exists in same warehouse
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Bin existing = session.createQuery(
                "FROM Bin WHERE warehouseid = :warehouseId AND code = :code", Bin.class)
                .setParameter("warehouseId", warehouseId)
                .setParameter("code", code)
                .uniqueResult();
            if (existing != null) {
                System.out.println("Error: Bin code " + code + " already exists in this warehouse!");
                return;
            }
        }
        
        System.out.print("Enter Zone: ");
        String zone = scanner.nextLine();
        
        int capacity = getIntInput("Enter Capacity: ");
        
        System.out.print("Enter Status: ");
        String status = scanner.nextLine();
        
        // Save bin
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            
            Bin bin = new Bin(binId, warehouseId, code, zone, capacity, status);
            session.save(bin);
            
            transaction.commit();
            System.out.println("✓ Bin location created successfully!");
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    // ==================== UC-CRUD-05: Create Purchase Receipt ====================
    private static void createPurchaseReceipt() {
        System.out.println("\n--- UC-CRUD-05: Create Purchase Receipt ---");
        
        int receiptId = getIntInput("Enter Receipt ID: ");
        
        // Check if receipt ID already exists
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            PurchaseReceipt existing = session.get(PurchaseReceipt.class, receiptId);
            if (existing != null) {
                System.out.println("Error: Receipt ID " + receiptId + " already exists!");
                return;
            }
        }
        
        int warehouseId = getIntInput("Enter Warehouse ID: ");
        int supplierId = getIntInput("Enter Supplier ID: ");
        
        // Validate warehouse and supplier exist
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Warehouse warehouse = session.get(Warehouse.class, warehouseId);
            Supplier supplier = session.get(Supplier.class, supplierId);
            
            if (warehouse == null || supplier == null) {
                System.out.println("Error: Warehouse or Supplier not found!");
                return;
            }
        }
        
        System.out.print("Enter Invoice Number: ");
        String invoiceNo = scanner.nextLine();
        
        Date receiptDate = new Date(); // current date
        
        // Add purchase items
        List<PurchaseItem> items = new ArrayList<>();
        boolean addMore = true;
        double totalAmount = 0.0;
        int itemCounter = 1;
        
        while (addMore) {
            System.out.println("\n--- Add Product to Receipt (Item #" + itemCounter + ") ---");
            int productId = getIntInput("Enter Product ID: ");
            
            // Validate product exists
            Product product = null;
            try (Session session = HibernateUtil.getSessionFactory().openSession()) {
                product = session.get(Product.class, productId);
                if (product == null) {
                    System.out.println("Error: Product ID " + productId + " not found!");
                    System.out.print("Skip this product? (yes/no): ");
                    if (scanner.nextLine().equalsIgnoreCase("yes")) {
                        continue;
                    } else {
                        return;
                    }
                }
                System.out.println("Product: " + product.getName() + ", Category: " + product.getCategory());
            }
            
            int qty = getIntInput("Enter Quantity: ");
            if (qty <= 0) {
                System.out.println("Error: Quantity must be positive!");
                continue;
            }
            
            double unitCost = getDoubleInput("Enter Unit Cost [" + product.getUnitprice() + "]: ");
            if (unitCost <= 0) {
                System.out.println("Error: Unit cost must be positive!");
                continue;
            }
            
            // Generate unique ID for purchase item
            int purchaseItemId = generateUniqueId("purchaseitem", "purchaseitemid");
            
            PurchaseItem item = new PurchaseItem(purchaseItemId, receiptId, productId, qty, unitCost);
            items.add(item);
            totalAmount += (qty * unitCost);
            
            System.out.println("Added: " + product.getName() + " x " + qty + 
                             " @ $" + unitCost + " each = $" + (qty * unitCost));
            
            System.out.print("Add another product? (yes/no): ");
            addMore = scanner.nextLine().equalsIgnoreCase("yes");
            itemCounter++;
        }
        
        if (items.isEmpty()) {
            System.out.println("Error: No products added to receipt!");
            return;
        }
        
        // Create purchase receipt header
        PurchaseReceipt receipt = new PurchaseReceipt(receiptId, warehouseId, 
                                                     supplierId, receiptDate, 
                                                     invoiceNo, totalAmount);
        
        // Save everything in ONE TRANSACTION
        Transaction transaction = null;
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        try {
            transaction = session.beginTransaction();
            
            // 1. Save receipt header
            session.save(receipt);
            
            // 2. Save purchase items and stock ledger
            for (PurchaseItem item : items) {
                session.save(item);
                
                // 3. Add stock ledger entry for each item
                int ledgerId = generateUniqueId("stockledger", "ledgerid");
                StockLedger ledger = new StockLedger(
                    ledgerId, warehouseId, item.getProductid(), receiptDate,
                    "IN", item.getQty(), "RECEIPT", receiptId
                );
                session.save(ledger);
            }
            
            transaction.commit();
            System.out.println("\n✓ Purchase receipt created successfully!");
            System.out.println("════════════════════════════════════════════════");
            System.out.println("RECEIPT SUMMARY");
            System.out.println("════════════════════════════════════════════════");
            System.out.println("Receipt ID: " + receiptId);
            System.out.println("Invoice No: " + invoiceNo);
            System.out.println("Warehouse ID: " + warehouseId);
            System.out.println("Supplier ID: " + supplierId);
            System.out.println("Date: " + dateFormat.format(receiptDate));
            System.out.println("Total Items: " + items.size());
            System.out.println("Total Amount: $" + totalAmount);
            System.out.println("════════════════════════════════════════════════");
            
            // Print items list
            System.out.println("\nITEMS RECEIVED:");
            for (int i = 0; i < items.size(); i++) {
                PurchaseItem item = items.get(i);
                Product p = session.get(Product.class, item.getProductid());
                if (p != null) {
                    System.out.println((i+1) + ". " + p.getName() + " [" + p.getSku() + 
                                     "] x " + item.getQty() + " @ $" + item.getUnitcost());
                }
            }
            System.out.println("\n✅ Stock updated in ledger.");
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
                System.out.println("Error: Transaction rolled back!");
            }
            System.out.println("Failed to create purchase receipt: " + e.getMessage());
        } finally {
            session.close();
        }
    }
    
    // ==================== UC-CRUD-06: Create Sales Order ====================
    private static void createSalesOrder() {
        System.out.println("\n--- UC-CRUD-06: Create Sales Order ---");
        
        int orderId = getIntInput("Enter Order ID: ");
        
        // Check if order ID already exists
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            SalesOrder existingOrder = session.get(SalesOrder.class, orderId);
            if (existingOrder != null) {
                System.out.println("Error: Order ID " + orderId + " already exists!");
                return;
            }
        }
        
        // Warehouse selection
        int warehouseId = getIntInput("Enter Warehouse ID: ");
        
        Warehouse warehouse = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            warehouse = session.get(Warehouse.class, warehouseId);
            if (warehouse == null) {
                System.out.println("Error: Warehouse ID " + warehouseId + " not found!");
                return;
            }
            System.out.println("Warehouse: " + warehouse.getName() + ", " + warehouse.getCity());
        }
        
        // Customer handling
        System.out.println("\n--- Customer Information ---");
        System.out.println("1. Use existing customer");
        System.out.println("2. Register new customer");
        int customerChoice = getIntInput("Enter choice: ");
        
        Customer customer = null;
        int customerId;
        
        if (customerChoice == 1) {
            // Use existing customer
            customerId = getIntInput("Enter Customer ID: ");
            
            try (Session session = HibernateUtil.getSessionFactory().openSession()) {
                customer = session.get(Customer.class, customerId);
                if (customer == null) {
                    System.out.println("Error: Customer ID " + customerId + " not found!");
                    return;
                }
                System.out.println("Customer: " + customer.getName() + " (" + customer.getCustomertype() + ")");
            }
        } else {
            // Register new customer
            customerId = getIntInput("Enter new Customer ID: ");
            
            // Check if customer ID already exists
            try (Session session = HibernateUtil.getSessionFactory().openSession()) {
                Customer existing = session.get(Customer.class, customerId);
                if (existing != null) {
                    System.out.println("Error: Customer ID " + customerId + " already exists!");
                    return;
                }
            }
            
            System.out.print("Enter Customer Name: ");
            String customerName = scanner.nextLine();
            
            System.out.print("Enter Phone: ");
            String phone = scanner.nextLine();
            
            System.out.print("Enter City: ");
            String city = scanner.nextLine();
            
            System.out.print("Enter Customer Type (RETAIL/WHOLESALE): ");
            String type = scanner.nextLine().toUpperCase();
            
            if (!type.equals("RETAIL") && !type.equals("WHOLESALE")) {
                System.out.println("Invalid customer type. Defaulting to RETAIL.");
                type = "RETAIL";
            }
            
            // Save new customer
            Transaction transaction = null;
            try (Session session = HibernateUtil.getSessionFactory().openSession()) {
                transaction = session.beginTransaction();
                
                customer = new Customer(customerId, customerName, phone, city, type);
                session.save(customer);
                
                transaction.commit();
                System.out.println("✓ New customer registered: " + customerName + " (" + type + ")");
            } catch (Exception e) {
                if (transaction != null) transaction.rollback();
                System.out.println("Error registering customer: " + e.getMessage());
                return;
            }
        }
        
        // Order date and promised date
        Date orderDate = new Date();
        System.out.println("Order Date: " + dateFormat.format(orderDate));
        
        System.out.print("Enter Promised Date (YYYY-MM-DD) or press Enter for tomorrow: ");
        String promisedDateStr = scanner.nextLine();
        
        Date promisedDate;
        if (promisedDateStr.isEmpty()) {
            // Default to tomorrow
            Calendar cal = Calendar.getInstance();
            cal.add(Calendar.DAY_OF_MONTH, 1);
            promisedDate = cal.getTime();
            System.out.println("Promised Date set to tomorrow: " + dateFormat.format(promisedDate));
        } else {
            try {
                promisedDate = dateFormat.parse(promisedDateStr);
                if (promisedDate.before(orderDate)) {
                    System.out.println("Warning: Promised date is in the past!");
                }
            } catch (ParseException e) {
                System.out.println("Invalid date format. Using tomorrow's date.");
                Calendar cal = Calendar.getInstance();
                cal.add(Calendar.DAY_OF_MONTH, 1);
                promisedDate = cal.getTime();
            }
        }
        
        // Add order items
        List<OrderItem> items = new ArrayList<>();
        boolean addMore = true;
        int itemCounter = 1;
        
        System.out.println("\n--- Add Products to Order ---");
        
        while (addMore) {
            System.out.println("\nProduct #" + itemCounter);
            int productId = getIntInput("Enter Product ID: ");
            
            // Validate product exists and is active
            Product product = null;
            try (Session session = HibernateUtil.getSessionFactory().openSession()) {
                product = session.get(Product.class, productId);
                if (product == null) {
                    System.out.println("Error: Product ID " + productId + " not found!");
                    System.out.print("Skip this product? (yes/no): ");
                    if (scanner.nextLine().equalsIgnoreCase("yes")) {
                        continue;
                    } else {
                        return;
                    }
                }
                if ("INACTIVE".equals(product.getStatus())) {
                    System.out.println("Error: Product '" + product.getName() + "' is INACTIVE!");
                    System.out.print("Skip this product? (yes/no): ");
                    if (scanner.nextLine().equalsIgnoreCase("yes")) {
                        continue;
                    } else {
                        return;
                    }
                }
                
                System.out.println("Product: " + product.getName() + 
                                 ", Category: " + product.getCategory() +
                                 ", Current Price: $" + product.getUnitprice());
            }
            
            int qty = getIntInput("Enter Quantity: ");
            if (qty <= 0) {
                System.out.println("Error: Quantity must be positive!");
                continue;
            }
            
            double sellingPrice = getDoubleInput("Enter Selling Price per unit [" + 
                                               product.getUnitprice() + "]: ");
            if (sellingPrice <= 0) {
                System.out.println("Error: Selling price must be positive!");
                continue;
            }
            
            // Generate unique ID for order item
            int orderItemId = generateUniqueId("orderitem", "orderitemid");
            
            // Create order item
            OrderItem item = new OrderItem(orderItemId, orderId, productId, qty, sellingPrice);
            items.add(item);
            
            System.out.println("Added: " + product.getName() + " x " + qty + 
                             " @ $" + sellingPrice + " each = $" + (qty * sellingPrice));
            
            System.out.print("\nAdd another product? (yes/no): ");
            addMore = scanner.nextLine().equalsIgnoreCase("yes");
            itemCounter++;
        }
        
        if (items.isEmpty()) {
            System.out.println("Error: No products added to order!");
            return;
        }
        
        // Calculate order summary
        double totalAmount = 0;
        int totalQty = 0;
        System.out.println("\n--- Order Summary ---");
        System.out.println("Order ID: " + orderId);
        System.out.println("Warehouse: " + warehouse.getName());
        System.out.println("Customer: " + (customer != null ? customer.getName() : "ID: " + customerId));
        System.out.println("Order Date: " + dateFormat.format(orderDate));
        System.out.println("Promised Date: " + dateFormat.format(promisedDate));
        System.out.println("\nItems:");
        System.out.println("-------------------------------------------------------");
        System.out.printf("%-20s | %-8s | %-10s | %-10s\n", 
                         "Product", "Qty", "Price", "Total");
        System.out.println("-------------------------------------------------------");
        
        for (OrderItem item : items) {
            try (Session session = HibernateUtil.getSessionFactory().openSession()) {
                Product p = session.get(Product.class, item.getProductid());
                String productName = (p != null) ? p.getName() : "Product " + item.getProductid();
                double itemTotal = item.getQty() * item.getSellingprice();
                totalQty += item.getQty();
                totalAmount += itemTotal;
                
                System.out.printf("%-20s | %-8d | $%-9.2f | $%-9.2f\n", 
                                productName, item.getQty(), item.getSellingprice(), itemTotal);
            }
        }
        System.out.println("-------------------------------------------------------");
        System.out.printf("%-20s | %-8d | %-10s | $%-9.2f\n", 
                         "TOTAL", totalQty, "", totalAmount);
        
        // Confirm order creation
        System.out.print("\nConfirm and create this sales order? (yes/no): ");
        String confirm = scanner.nextLine();
        
        if (!confirm.equalsIgnoreCase("yes")) {
            System.out.println("Order creation cancelled.");
            return;
        }
        
        // Save everything in ONE TRANSACTION
        Transaction transaction = null;
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        try {
            transaction = session.beginTransaction();
            
            // 1. Create sales order
            SalesOrder order = new SalesOrder(orderId, warehouseId, customerId, 
                                             orderDate, promisedDate, "NEW");
            session.save(order);
            
            // 2. Save all order items
            for (OrderItem item : items) {
                session.save(item);
            }
            
            transaction.commit();
            
            System.out.println("\n✓ Sales order created successfully!");
            System.out.println("════════════════════════════════════════════════");
            System.out.println("ORDER CONFIRMATION");
            System.out.println("════════════════════════════════════════════════");
            System.out.println("Order ID: " + orderId);
            System.out.println("Customer: " + (customer != null ? customer.getName() : "ID: " + customerId));
            System.out.println("Delivery To: " + (customer != null ? customer.getCity() : ""));
            System.out.println("Total Items: " + items.size());
            System.out.println("Total Quantity: " + totalQty);
            System.out.println("Total Amount: $" + totalAmount);
            System.out.println("Status: NEW - Ready for packing");
            System.out.println("Promised Delivery: " + dateFormat.format(promisedDate));
            System.out.println("════════════════════════════════════════════════");
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
                System.out.println("Error: Transaction rolled back!");
            }
            System.out.println("Failed to create sales order: " + e.getMessage());
        } finally {
            session.close();
        }
    }
    
    // ==================== UC-CRUD-07: Dispatch Shipment ====================
    private static void dispatchShipment() {
        System.out.println("\n--- UC-CRUD-07: Dispatch Shipment ---");
        
        int orderId = getIntInput("Enter Order ID to dispatch: ");
        
        // Get order and check status
        SalesOrder order;
        List<OrderItem> orderItems;
        
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            order = session.get(SalesOrder.class, orderId);
            if (order == null) {
                System.out.println("Error: Order ID " + orderId + " not found!");
                return;
            }
            
            if (!"NEW".equals(order.getStatus()) && !"PACKED".equals(order.getStatus())) {
                System.out.println("Error: Order status must be NEW or PACKED. Current status: " + order.getStatus());
                return;
            }
            
            // Get order items
            orderItems = session.createQuery(
                "FROM OrderItem WHERE orderid = :orderId", OrderItem.class)
                .setParameter("orderId", orderId)
                .list();
                
            if (orderItems.isEmpty()) {
                System.out.println("Error: No items in this order!");
                return;
            }
            
            // Check stock availability for each product
            for (OrderItem item : orderItems) {
                // Get current stock for this product in this warehouse
                List<StockLedger> stockRecords = session.createQuery(
                    "FROM StockLedger WHERE warehouseid = :warehouseId AND productid = :productId", 
                    StockLedger.class)
                    .setParameter("warehouseId", order.getWarehouseid())
                    .setParameter("productId", item.getProductid())
                    .list();
                    
                int currentStock = 0;
                for (StockLedger ledger : stockRecords) {
                    if ("IN".equals(ledger.getMovementtype())) {
                        currentStock += ledger.getQty();
                    } else if ("OUT".equals(ledger.getMovementtype())) {
                        currentStock -= ledger.getQty();
                    }
                }
                
                if (currentStock < item.getQty()) {
                    System.out.println("Error: Insufficient stock for Product ID " + item.getProductid());
                    System.out.println("Required: " + item.getQty() + ", Available: " + currentStock);
                    return;
                }
            }
        }
        
        int dispatchId = getIntInput("Enter Dispatch ID: ");
        System.out.print("Enter Courier: ");
        String courier = scanner.nextLine();
        System.out.print("Enter Tracking Number: ");
        String trackingNo = scanner.nextLine();
        
        Date dispatchDate = new Date(); // current date
        
        // Create dispatch and update in ONE TRANSACTION
        Transaction transaction = null;
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        try {
            transaction = session.beginTransaction();
            
            // 1. Create dispatch
            Dispatch dispatch = new Dispatch(dispatchId, order.getWarehouseid(), 
                                           orderId, dispatchDate, courier, 
                                           trackingNo, null, "IN_TRANSIT");
            session.save(dispatch);
            
            // 2. Update order status
            order.setStatus("DISPATCHED");
            session.update(order);
            
            // 3. Add stock ledger OUT entries
            for (OrderItem item : orderItems) {
                int ledgerId = generateUniqueId("stockledger", "ledgerid");
                StockLedger ledger = new StockLedger(
                    ledgerId, order.getWarehouseid(), item.getProductid(), dispatchDate,
                    "OUT", item.getQty(), "ORDER", orderId
                );
                session.save(ledger);
            }
            
            transaction.commit();
            System.out.println("✓ Dispatch created successfully!");
            System.out.println("Order Status: DISPATCHED");
            System.out.println("Dispatch Status: IN_TRANSIT");
            System.out.println("Stock reduced from ledger.");
            
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.out.println("Error: Transaction rolled back. " + e.getMessage());
        } finally {
            session.close();
        }
    }
    
    // ==================== UC-CRUD-08: Confirm Delivery ====================
    private static void confirmDelivery() {
        System.out.println("\n--- UC-CRUD-08: Confirm Delivery ---");
        
        int dispatchId = getIntInput("Enter Dispatch ID: ");
        
        // Get dispatch
        Dispatch dispatch;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            dispatch = session.get(Dispatch.class, dispatchId);
            if (dispatch == null) {
                System.out.println("Error: Dispatch ID " + dispatchId + " not found!");
                return;
            }
            
            if (!"IN_TRANSIT".equals(dispatch.getStatus())) {
                System.out.println("Error: Dispatch status must be IN_TRANSIT. Current status: " + dispatch.getStatus());
                return;
            }
        }
        
        System.out.print("Enter Delivery Date (YYYY-MM-DD, press Enter for today): ");
        String deliveryDateStr = scanner.nextLine();
        Date deliveredDate;
        
        if (deliveryDateStr.isEmpty()) {
            deliveredDate = new Date();
        } else {
            try {
                deliveredDate = dateFormat.parse(deliveryDateStr);
            } catch (ParseException e) {
                System.out.println("Invalid date format. Using current date.");
                deliveredDate = new Date();
            }
        }
        
        // Update dispatch
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            
            dispatch.setDelivereddate(deliveredDate);
            dispatch.setStatus("DELIVERED");
            session.update(dispatch);
            
            transaction.commit();
            System.out.println("✓ Delivery confirmed successfully!");
            System.out.println("Dispatch Status: DELIVERED");
            System.out.println("Delivery Date: " + dateFormat.format(deliveredDate));
            
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    // ==================== UC-CRUD-09: Process Return ====================
    private static void processReturn() {
        System.out.println("\n--- UC-CRUD-09: Process Return ---");
        
        int returnId = getIntInput("Enter Return ID: ");
        int orderId = getIntInput("Enter Order ID: ");
        int productId = getIntInput("Enter Product ID: ");
        int warehouseId = getIntInput("Enter Warehouse ID: ");
        
        // Validate order and product exist
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            SalesOrder order = session.get(SalesOrder.class, orderId);
            Product product = session.get(Product.class, productId);
            
            if (order == null || product == null) {
                System.out.println("Error: Order or Product not found!");
                return;
            }
            
            // Check if product was in the order
            OrderItem orderItem = session.createQuery(
                "FROM OrderItem WHERE orderid = :orderId AND productid = :productId", 
                OrderItem.class)
                .setParameter("orderId", orderId)
                .setParameter("productId", productId)
                .uniqueResult();
                
            if (orderItem == null) {
                System.out.println("Error: Product was not part of this order!");
                return;
            }
            
            int returnQty = getIntInput("Enter Return Quantity: ");
            
            // Validate return quantity doesn't exceed ordered quantity
            if (returnQty > orderItem.getQty()) {
                System.out.println("Error: Return quantity exceeds ordered quantity!");
                System.out.println("Ordered: " + orderItem.getQty() + ", Return: " + returnQty);
                return;
            }
            
            Date returnDate = new Date();
            
            System.out.print("Enter Return Reason: ");
            String reason = scanner.nextLine();
            
            double refundAmount = getDoubleInput("Enter Refund Amount: ");
            
            // Process return in ONE TRANSACTION
            Transaction transaction = session.beginTransaction();
            
            try {
                // 1. Create return log
                ReturnLog returnLog = new ReturnLog(returnId, warehouseId, orderId, 
                                                   productId, returnDate, returnQty, 
                                                   reason, refundAmount, "OPEN");
                session.save(returnLog);
                
                // 2. Add stock ledger IN entry (if returning to stock)
                System.out.print("Return item to stock? (yes/no): ");
                boolean returnToStock = scanner.nextLine().equalsIgnoreCase("yes");
                
                if (returnToStock) {
                    int ledgerId = generateUniqueId("stockledger", "ledgerid");
                    StockLedger ledger = new StockLedger(
                        ledgerId, warehouseId, productId, returnDate,
                        "IN", returnQty, "RETURN", returnId
                    );
                    session.save(ledger);
                    System.out.println("Stock increased in ledger.");
                }
                
                transaction.commit();
                System.out.println("✓ Return processed successfully!");
                System.out.println("Return Status: OPEN");
                System.out.println("Refund Amount: $" + refundAmount);
                
            } catch (Exception e) {
                transaction.rollback();
                System.out.println("Error: Transaction rolled back. " + e.getMessage());
            }
        }
    }
    
    // ==================== UC-CRUD-10: Deactivate Product ====================
    private static void deactivateProduct() {
        System.out.println("\n--- UC-CRUD-10: Deactivate Product ---");
        
        int productId = getIntInput("Enter Product ID: ");
        
        // Get product
        Product product;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            product = session.get(Product.class, productId);
            if (product == null) {
                System.out.println("Error: Product ID " + productId + " not found!");
                return;
            }
        }
        
        System.out.println("Current Product: " + product);
        System.out.print("Confirm deactivation? (yes/no): ");
        String confirm = scanner.nextLine();
        
        if (!confirm.equalsIgnoreCase("yes")) {
            System.out.println("Deactivation cancelled.");
            return;
        }
        
        // Update product status
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            
            product.setStatus("INACTIVE");
            session.update(product);
            
            transaction.commit();
            System.out.println("✓ Product deactivated successfully!");
            System.out.println("Product Status: INACTIVE");
            System.out.println("Product not available for new transactions.");
            
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    // ==================== HQL REPORTS ====================
    private static void runReports() {
        System.out.println("\n===== HQL REPORTS =====");
        System.out.println("1. Monthly Sales Revenue by Warehouse (RPT-01)");
        System.out.println("2. Top Selling Products by Quantity (RPT-02)");
        System.out.println("3. Low Stock Alert (RPT-03)");
        System.out.println("4. Supplier Spend - Monthly Procurement (RPT-04)");
        System.out.println("5. Inbound vs Outbound Movement - Daily Trend (RPT-05)");
        System.out.println("6. Late Deliveries - SLA Breach (RPT-06)");
        System.out.println("7. Return Rate by Product (RPT-07)");
        System.out.println("8. Customer Revenue Ranking (RPT-08)");
        System.out.println("9. Readable Revenue With Customer Names (RPT-09)");
        System.out.println("10. Paged Order Listing - Operations View (RPT-10)");
        System.out.println("11. Bulk Close Old Returns - Operational Cleanup (RPT-11)");
        System.out.println("12. Bulk Delete Old Cancelled Orders - Policy Cleanup (RPT-12)");
        System.out.println("0. Back to Main Menu");
        
        int choice = getIntInput("Enter choice: ");
        
        switch (choice) {
            case 1:
                monthlySalesRevenue();
                break;
            case 2:
                topSellingProducts();
                break;
            case 3:
                lowStockAlert();
                break;
            case 4:
                supplierSpend();
                break;
            case 5:
                inboundOutboundMovement();
                break;
            case 6:
                lateDeliveries();
                break;
            case 7:
                returnRateByProduct();
                break;
            case 8:
                customerRevenueRanking();
                break;
            case 9:
                revenueWithCustomerNames();
                break;
            case 10:
                pagedOrderListing();
                break;
            case 11:
                bulkCloseOldReturns();
                break;
            case 12:
                bulkDeleteOldCancelledOrders();
                break;
            case 0:
                return;
            default:
                System.out.println("Invalid choice.");
        }
    }
    
    // ==================== RPT-01: Monthly Sales Revenue by Warehouse ====================
    private static void monthlySalesRevenue() {
        System.out.println("\n--- RPT-01: Monthly Sales Revenue by Warehouse ---");
        int month = getIntInput("Enter Month (1-12): ");
        int year = getIntInput("Enter Year: ");
        
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Object[]> query = session.createQuery(
                "SELECT o.warehouseid, SUM(i.qty * i.sellingprice) " +
                "FROM SalesOrder o, OrderItem i " +
                "WHERE o.orderid = i.orderid " +
                "AND MONTH(o.orderdate) = :m AND YEAR(o.orderdate) = :y " +
                "AND o.status <> 'CANCELLED' " +
                "GROUP BY o.warehouseid " +
                "ORDER BY SUM(i.qty * i.sellingprice) DESC", Object[].class);
            
            query.setParameter("m", month);
            query.setParameter("y", year);
            
            List<Object[]> results = query.list();
            
            System.out.println("\n=== Monthly Sales Revenue by Warehouse ===");
            System.out.println("Period: " + getMonthName(month) + " " + year);
            System.out.println("------------------------------------------------");
            System.out.printf("%-15s | %-15s\n", "Warehouse ID", "Revenue");
            System.out.println("------------------------------------------------");
            
            if (results.isEmpty()) {
                System.out.println("No sales data found for this period.");
            } else {
                double totalRevenue = 0;
                for (Object[] row : results) {
                    int warehouseId = (int) row[0];
                    double revenue = (double) row[1];
                    totalRevenue += revenue;
                    System.out.printf("%-15d | $%-14.2f\n", warehouseId, revenue);
                }
                System.out.println("------------------------------------------------");
                System.out.printf("%-15s | $%-14.2f\n", "TOTAL", totalRevenue);
            }
        }
    }
    
    // ==================== RPT-02: Top Selling Products by Quantity ====================
    private static void topSellingProducts() {
        System.out.println("\n--- RPT-02: Top Selling Products by Quantity ---");
        int month = getIntInput("Enter Month (1-12): ");
        int year = getIntInput("Enter Year: ");
        
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Object[]> query = session.createQuery(
                "SELECT i.productid, SUM(i.qty) " +
                "FROM SalesOrder o, OrderItem i " +
                "WHERE o.orderid = i.orderid " +
                "AND MONTH(o.orderdate) = :m AND YEAR(o.orderdate) = :y " +
                "AND o.status <> 'CANCELLED' " +
                "GROUP BY i.productid " +
                "ORDER BY SUM(i.qty) DESC", Object[].class);
            
            query.setParameter("m", month);
            query.setParameter("y", year);
            
            List<Object[]> results = query.list();
            
            System.out.println("\n=== Top Selling Products by Quantity ===");
            System.out.println("Period: " + getMonthName(month) + " " + year);
            System.out.println("-----------------------------------------");
            System.out.printf("%-15s | %-15s\n", "Product ID", "Total Quantity");
            System.out.println("-----------------------------------------");
            
            if (results.isEmpty()) {
                System.out.println("No sales data found for this period.");
            } else {
                int rank = 1;
                for (Object[] row : results) {
                    int productId = (int) row[0];
                    long totalQty = (long) row[1];
                    System.out.printf("%-15d | %-15d\n", productId, totalQty);
                    rank++;
                    if (rank > 10) break; // Show top 10 only
                }
            }
        }
    }
    
    // ==================== RPT-03: Low Stock Alert ====================
    private static void lowStockAlert() {
        System.out.println("\n--- RPT-03: Low Stock Alert ---");
        int warehouseId = getIntInput("Enter Warehouse ID: ");
        
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Object[]> query = session.createQuery(
                "SELECT p.productid, p.name, " +
                "SUM(CASE WHEN l.movementtype = 'IN' THEN l.qty ELSE -l.qty END) as currentStock, " +
                "p.reorderlevel " +
                "FROM Product p, StockLedger l " +
                "WHERE p.productid = l.productid " +
                "AND l.warehouseid = :warehouseId " +
                "GROUP BY p.productid, p.name, p.reorderlevel " +
                "HAVING SUM(CASE WHEN l.movementtype = 'IN' THEN l.qty ELSE -l.qty END) < p.reorderlevel " +
                "ORDER BY p.productid ASC", Object[].class);
            
            query.setParameter("warehouseId", warehouseId);
            
            List<Object[]> results = query.list();
            
            System.out.println("\n=== Low Stock Alert ===");
            System.out.println("Warehouse ID: " + warehouseId);
            System.out.println("Date: " + new Date());
            System.out.println("----------------------------------------------------------------");
            System.out.printf("%-12s | %-25s | %-15s | %-15s\n", 
                             "Product ID", "Product Name", "Current Stock", "Reorder Level");
            System.out.println("----------------------------------------------------------------");
            
            if (results.isEmpty()) {
                System.out.println("✓ All products are above reorder level.");
            } else {
                for (Object[] row : results) {
                    int productId = (int) row[0];
                    String productName = (String) row[1];
                    Long currentStock = (Long) row[2];
                    int reorderLevel = (int) row[3];
                    
                    System.out.printf("%-12d | %-25s | %-15d | %-15d\n", 
                                     productId, productName, currentStock, reorderLevel);
                }
                System.out.println("\n⚠ ACTION REQUIRED: Please reorder these products immediately!");
            }
        }
    }
    
    // ==================== RPT-04: Supplier Spend - Monthly Procurement ====================
    private static void supplierSpend() {
        System.out.println("\n--- RPT-04: Supplier Spend - Monthly Procurement ---");
        int month = getIntInput("Enter Month (1-12): ");
        int year = getIntInput("Enter Year: ");
        
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Object[]> query = session.createQuery(
                "SELECT r.supplierid, s.name, SUM(pi.qty * pi.unitcost) " +
                "FROM PurchaseReceipt r, PurchaseItem pi, Supplier s " +
                "WHERE r.receiptid = pi.receiptid " +
                "AND r.supplierid = s.supplierid " +
                "AND MONTH(r.receiptdate) = :m AND YEAR(r.receiptdate) = :y " +
                "GROUP BY r.supplierid, s.name " +
                "ORDER BY SUM(pi.qty * pi.unitcost) DESC", Object[].class);
            
            query.setParameter("m", month);
            query.setParameter("y", year);
            
            List<Object[]> results = query.list();
            
            System.out.println("\n=== Supplier Spend - Monthly Procurement ===");
            System.out.println("Period: " + getMonthName(month) + " " + year);
            System.out.println("-------------------------------------------------------------");
            System.out.printf("%-12s | %-25s | %-15s\n", "Supplier ID", "Supplier Name", "Total Spend");
            System.out.println("-------------------------------------------------------------");
            
            if (results.isEmpty()) {
                System.out.println("No procurement data found for this period.");
            } else {
                double totalSpend = 0;
                for (Object[] row : results) {
                    int supplierId = (int) row[0];
                    String supplierName = (String) row[1];
                    double spend = (double) row[2];
                    totalSpend += spend;
                    System.out.printf("%-12d | %-25s | $%-14.2f\n", supplierId, supplierName, spend);
                }
                System.out.println("-------------------------------------------------------------");
                System.out.printf("%-12s | %-25s | $%-14.2f\n", "", "TOTAL SPEND", totalSpend);
            }
        }
    }
    
    // ==================== RPT-05: Inbound vs Outbound Movement - Daily Trend ====================
    private static void inboundOutboundMovement() {
        System.out.println("\n--- RPT-05: Inbound vs Outbound Movement - Daily Trend ---");
        int warehouseId = getIntInput("Enter Warehouse ID: ");
        
        System.out.print("Enter From Date (YYYY-MM-DD): ");
        String fromDateStr = scanner.nextLine();
        System.out.print("Enter To Date (YYYY-MM-DD): ");
        String toDateStr = scanner.nextLine();
        
        try {
            Date fromDate = dateFormat.parse(fromDateStr);
            Date toDate = dateFormat.parse(toDateStr);
            
            try (Session session = HibernateUtil.getSessionFactory().openSession()) {
                Query<Object[]> query = session.createQuery(
                    "SELECT l.movementdate, " +
                    "SUM(CASE WHEN l.movementtype = 'IN' THEN l.qty ELSE 0 END), " +
                    "SUM(CASE WHEN l.movementtype = 'OUT' THEN l.qty ELSE 0 END) " +
                    "FROM StockLedger l " +
                    "WHERE l.warehouseid = :warehouseId " +
                    "AND l.movementdate BETWEEN :from AND :to " +
                    "GROUP BY l.movementdate " +
                    "ORDER BY l.movementdate ASC", Object[].class);
                
                query.setParameter("warehouseId", warehouseId);
                query.setParameter("from", fromDate);
                query.setParameter("to", toDate);
                
                List<Object[]> results = query.list();
                
                System.out.println("\n=== Inbound vs Outbound Movement - Daily Trend ===");
                System.out.println("Warehouse ID: " + warehouseId);
                System.out.println("Period: " + fromDateStr + " to " + toDateStr);
                System.out.println("--------------------------------------------------------");
                System.out.printf("%-12s | %-15s | %-15s | %-15s\n", 
                                "Date", "Inbound Qty", "Outbound Qty", "Net Change");
                System.out.println("--------------------------------------------------------");
                
                if (results.isEmpty()) {
                    System.out.println("No movement data found for this period.");
                } else {
                    long totalIn = 0, totalOut = 0;
                    for (Object[] row : results) {
                        Date movementDate = (Date) row[0];
                        Long inQty = (Long) row[1];
                        Long outQty = (Long) row[2];
                        long netChange = inQty - outQty;
                        
                        totalIn += inQty;
                        totalOut += outQty;
                        
                        System.out.printf("%-12s | %-15d | %-15d | %-15d\n", 
                                         dateFormat.format(movementDate), inQty, outQty, netChange);
                    }
                    System.out.println("--------------------------------------------------------");
                    System.out.printf("%-12s | %-15d | %-15d | %-15d\n", 
                                     "TOTAL", totalIn, totalOut, totalIn - totalOut);
                }
            }
        } catch (ParseException e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
        }
    }
    
    // ==================== RPT-06: Late Deliveries - SLA Breach ====================
    private static void lateDeliveries() {
        System.out.println("\n--- RPT-06: Late Deliveries - SLA Breach ---");
        int warehouseId = getIntInput("Enter Warehouse ID: ");
        
        System.out.print("Enter From Date (YYYY-MM-DD): ");
        String fromDateStr = scanner.nextLine();
        System.out.print("Enter To Date (YYYY-MM-DD): ");
        String toDateStr = scanner.nextLine();
        
        try {
            Date fromDate = dateFormat.parse(fromDateStr);
            Date toDate = dateFormat.parse(toDateStr);
            
            try (Session session = HibernateUtil.getSessionFactory().openSession()) {
                Query<Object[]> query = session.createQuery(
                    "SELECT d.dispatchid, d.orderid, o.promiseddate, d.delivereddate, d.courier " +
                    "FROM Dispatch d, SalesOrder o " +
                    "WHERE d.orderid = o.orderid " +
                    "AND d.warehouseid = :warehouseId " +
                    "AND d.delivereddate IS NOT NULL " +
                    "AND d.delivereddate > o.promiseddate " +
                    "AND d.dispatchdate BETWEEN :from AND :to " +
                    "ORDER BY d.delivereddate DESC", Object[].class);
                
                query.setParameter("warehouseId", warehouseId);
                query.setParameter("from", fromDate);
                query.setParameter("to", toDate);
                
                List<Object[]> results = query.list();
                
                System.out.println("\n=== Late Deliveries - SLA Breach ===");
                System.out.println("Warehouse ID: " + warehouseId);
                System.out.println("Period: " + fromDateStr + " to " + toDateStr);
                System.out.println("--------------------------------------------------------------------------------");
                System.out.printf("%-12s | %-10s | %-15s | %-15s | %-20s | %-10s\n", 
                                "Dispatch ID", "Order ID", "Promised Date", "Delivered Date", 
                                "Courier", "Days Late");
                System.out.println("--------------------------------------------------------------------------------");
                
                if (results.isEmpty()) {
                    System.out.println("✓ No late deliveries found. Good job!");
                } else {
                    for (Object[] row : results) {
                        int dispatchId = (int) row[0];
                        int orderId = (int) row[1];
                        Date promisedDate = (Date) row[2];
                        Date deliveredDate = (Date) row[3];
                        String courier = (String) row[4];
                        
                        long daysLate = (deliveredDate.getTime() - promisedDate.getTime()) / (1000 * 60 * 60 * 24);
                        
                        System.out.printf("%-12d | %-10d | %-15s | %-15s | %-20s | %-10d\n", 
                                         dispatchId, orderId, dateFormat.format(promisedDate), 
                                         dateFormat.format(deliveredDate), courier, daysLate);
                    }
                    System.out.println("\n⚠ ATTENTION: " + results.size() + " late deliveries found!");
                }
            }
        } catch (ParseException e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
        }
    }
    
    // ==================== RPT-07: Return Rate by Product ====================
    private static void returnRateByProduct() {
        System.out.println("\n--- RPT-07: Return Rate by Product ---");
        int warehouseId = getIntInput("Enter Warehouse ID: ");
        
        System.out.print("Enter From Date (YYYY-MM-DD): ");
        String fromDateStr = scanner.nextLine();
        System.out.print("Enter To Date (YYYY-MM-DD): ");
        String toDateStr = scanner.nextLine();
        
        try {
            Date fromDate = dateFormat.parse(fromDateStr);
            Date toDate = dateFormat.parse(toDateStr);
            
            try (Session session = HibernateUtil.getSessionFactory().openSession()) {
                Query<Object[]> query = session.createQuery(
                    "SELECT r.productid, p.name, SUM(r.qty) " +
                    "FROM ReturnLog r, Product p " +
                    "WHERE r.productid = p.productid " +
                    "AND r.warehouseid = :warehouseId " +
                    "AND r.returndate BETWEEN :from AND :to " +
                    "GROUP BY r.productid, p.name " +
                    "ORDER BY SUM(r.qty) DESC", Object[].class);
                
                query.setParameter("warehouseId", warehouseId);
                query.setParameter("from", fromDate);
                query.setParameter("to", toDate);
                
                List<Object[]> results = query.list();
                
                System.out.println("\n=== Return Rate by Product ===");
                System.out.println("Warehouse ID: " + warehouseId);
                System.out.println("Period: " + fromDateStr + " to " + toDateStr);
                System.out.println("---------------------------------------------");
                System.out.printf("%-12s | %-25s | %-15s\n", "Product ID", "Product Name", "Return Quantity");
                System.out.println("---------------------------------------------");
                
                if (results.isEmpty()) {
                    System.out.println("No returns found for this period.");
                } else {
                    long totalReturns = 0;
                    for (Object[] row : results) {
                        int productId = (int) row[0];
                        String productName = (String) row[1];
                        Long returnQty = (Long) row[2];
                        totalReturns += returnQty;
                        
                        System.out.printf("%-12d | %-25s | %-15d\n", 
                                         productId, productName, returnQty);
                    }
                    System.out.println("---------------------------------------------");
                    System.out.printf("%-12s | %-25s | %-15d\n", "", "TOTAL RETURNS", totalReturns);
                }
            }
        } catch (ParseException e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
        }
    }
    
    // ==================== RPT-08: Customer Revenue Ranking ====================
    private static void customerRevenueRanking() {
        System.out.println("\n--- RPT-08: Customer Revenue Ranking ---");
        int month = getIntInput("Enter Month (1-12): ");
        int year = getIntInput("Enter Year: ");
        
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Object[]> query = session.createQuery(
                "SELECT o.customerid, SUM(i.qty * i.sellingprice) " +
                "FROM SalesOrder o, OrderItem i " +
                "WHERE o.orderid = i.orderid " +
                "AND MONTH(o.orderdate) = :m AND YEAR(o.orderdate) = :y " +
                "AND o.status <> 'CANCELLED' " +
                "GROUP BY o.customerid " +
                "ORDER BY SUM(i.qty * i.sellingprice) DESC", Object[].class);
            
            query.setParameter("m", month);
            query.setParameter("y", year);
            
            List<Object[]> results = query.list();
            
            System.out.println("\n=== Customer Revenue Ranking ===");
            System.out.println("Period: " + getMonthName(month) + " " + year);
            System.out.println("--------------------------------------");
            System.out.printf("%-5s | %-12s | %-15s\n", "Rank", "Customer ID", "Revenue");
            System.out.println("--------------------------------------");
            
            if (results.isEmpty()) {
                System.out.println("No sales data found for this period.");
            } else {
                int rank = 1;
                double totalRevenue = 0;
                for (Object[] row : results) {
                    int customerId = (int) row[0];
                    double revenue = (double) row[1];
                    totalRevenue += revenue;
                    
                    System.out.printf("%-5d | %-12d | $%-14.2f\n", rank, customerId, revenue);
                    rank++;
                }
                System.out.println("--------------------------------------");
                System.out.printf("%-5s | %-12s | $%-14.2f\n", "", "TOTAL", totalRevenue);
            }
        }
    }
    
    // ==================== RPT-09: Readable Revenue With Customer Names ====================
    private static void revenueWithCustomerNames() {
        System.out.println("\n--- RPT-09: Readable Revenue With Customer Names ---");
        int month = getIntInput("Enter Month (1-12): ");
        int year = getIntInput("Enter Year: ");
        
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Object[]> query = session.createQuery(
                "SELECT c.name, SUM(i.qty * i.sellingprice) " +
                "FROM Customer c, SalesOrder o, OrderItem i " +
                "WHERE c.customerid = o.customerid " +
                "AND o.orderid = i.orderid " +
                "AND MONTH(o.orderdate) = :m AND YEAR(o.orderdate) = :y " +
                "AND o.status <> 'CANCELLED' " +
                "GROUP BY c.name " +
                "ORDER BY SUM(i.qty * i.sellingprice) DESC", Object[].class);
            
            query.setParameter("m", month);
            query.setParameter("y", year);
            
            List<Object[]> results = query.list();
            
            System.out.println("\n=== Revenue With Customer Names ===");
            System.out.println("Period: " + getMonthName(month) + " " + year);
            System.out.println("------------------------------------------------");
            System.out.printf("%-25s | %-15s\n", "Customer Name", "Revenue");
            System.out.println("------------------------------------------------");
            
            if (results.isEmpty()) {
                System.out.println("No sales data found for this period.");
            } else {
                for (Object[] row : results) {
                    String customerName = (String) row[0];
                    double revenue = (double) row[1];
                    System.out.printf("%-25s | $%-14.2f\n", customerName, revenue);
                }
            }
        }
    }
    
    // ==================== RPT-10: Paged Order Listing - Operations View ====================
    private static void pagedOrderListing() {
        System.out.println("\n--- RPT-10: Paged Order Listing - Operations View ---");
        int warehouseId = getIntInput("Enter Warehouse ID: ");
        int pageNo = getIntInput("Enter Page Number (starting from 1): ");
        int pageSize = getIntInput("Enter Page Size (records per page): ");
        
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<SalesOrder> query = session.createQuery(
                "FROM SalesOrder o " +
                "WHERE o.warehouseid = :warehouseId " +
                "ORDER BY o.orderdate DESC", SalesOrder.class);
            
            query.setParameter("warehouseId", warehouseId);
            query.setFirstResult((pageNo - 1) * pageSize);
            query.setMaxResults(pageSize);
            
            List<SalesOrder> results = query.list();
            
            System.out.println("\n=== Paged Order Listing ===");
            System.out.println("Warehouse ID: " + warehouseId);
            System.out.println("Page: " + pageNo + " (Showing " + results.size() + " of " + pageSize + " records)");
            System.out.println("--------------------------------------------------------------------------------");
            System.out.printf("%-10s | %-15s | %-12s | %-15s | %-15s | %-12s\n", 
                             "Order ID", "Customer ID", "Order Date", "Promised Date", "Status", "Items Count");
            System.out.println("--------------------------------------------------------------------------------");
            
            if (results.isEmpty()) {
                System.out.println("No orders found for this warehouse.");
            } else {
                for (SalesOrder order : results) {
                    // Count items in this order
                    Long itemCount = session.createQuery(
                        "SELECT COUNT(*) FROM OrderItem WHERE orderid = :orderId", Long.class)
                        .setParameter("orderId", order.getOrderid())
                        .uniqueResult();
                    
                    System.out.printf("%-10d | %-15d | %-12s | %-15s | %-15s | %-12d\n", 
                                     order.getOrderid(), order.getCustomerid(), 
                                     dateFormat.format(order.getOrderdate()),
                                     dateFormat.format(order.getPromiseddate()),
                                     order.getStatus(), itemCount != null ? itemCount : 0);
                }
            }
        }
    }
    
    // ==================== RPT-11: Bulk Close Old Returns - Operational Cleanup ====================
    private static void bulkCloseOldReturns() {
        System.out.println("\n--- RPT-11: Bulk Close Old Returns - Operational Cleanup ---");
        System.out.print("Enter Cutoff Date (YYYY-MM-DD): ");
        String cutoffDateStr = scanner.nextLine();
        
        try {
            Date cutoffDate = dateFormat.parse(cutoffDateStr);
            
            try (Session session = HibernateUtil.getSessionFactory().openSession()) {
                // First, show what will be updated
                Query<ReturnLog> previewQuery = session.createQuery(
                    "FROM ReturnLog r " +
                    "WHERE r.status = 'OPEN' " +
                    "AND r.returndate < :cutoffDate", ReturnLog.class);
                
                previewQuery.setParameter("cutoffDate", cutoffDate);
                List<ReturnLog> toBeUpdated = previewQuery.list();
                
                System.out.println("\n=== Preview of Returns to be Closed ===");
                System.out.println("Cutoff Date: " + cutoffDateStr);
                System.out.println("OPEN returns older than this date will be closed.");
                System.out.println("-------------------------------------------------------");
                System.out.printf("%-10s | %-12s | %-10s | %-12s | %-10s\n", 
                                "Return ID", "Return Date", "Product ID", "Quantity", "Refund Amount");
                System.out.println("-------------------------------------------------------");
                
                for (ReturnLog rl : toBeUpdated) {
                    System.out.printf("%-10d | %-12s | %-10d | %-12d | $%-9.2f\n", 
                                     rl.getReturnid(), dateFormat.format(rl.getReturndate()),
                                     rl.getProductid(), rl.getQty(), rl.getRefundamount());
                }
                
                if (toBeUpdated.isEmpty()) {
                    System.out.println("No OPEN returns found older than " + cutoffDateStr);
                    return;
                }
                
                System.out.println("\n" + toBeUpdated.size() + " returns will be closed.");
                System.out.print("Confirm bulk update? (yes/no): ");
                String confirm = scanner.nextLine();
                
                if (confirm.equalsIgnoreCase("yes")) {
                    Transaction transaction = session.beginTransaction();
                    
                    Query<?> updateQuery = session.createQuery(
                        "UPDATE ReturnLog r SET r.status = 'CLOSED' " +
                        "WHERE r.status = 'OPEN' " +
                        "AND r.returndate < :cutoffDate");
                    
                    updateQuery.setParameter("cutoffDate", cutoffDate);
                    int updatedCount = updateQuery.executeUpdate();
                    
                    transaction.commit();
                    
                    System.out.println("✓ Bulk update completed successfully!");
                    System.out.println("Updated row count: " + updatedCount);
                    System.out.println("Returns have been marked as CLOSED.");
                } else {
                    System.out.println("Bulk update cancelled.");
                }
            }
        } catch (ParseException e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
        }
    }
    
    // ==================== RPT-12: Bulk Delete Old Cancelled Orders ====================
    private static void bulkDeleteOldCancelledOrders() {
        System.out.println("\n--- RPT-12: Bulk Delete Old Cancelled Orders ---");
        System.out.println("WARNING: This will PERMANENTLY DELETE data!");
        System.out.print("Enter Cutoff Date (YYYY-MM-DD): ");
        String cutoffDateStr = scanner.nextLine();
        
        try {
            Date cutoffDate = dateFormat.parse(cutoffDateStr);
            
            try (Session session = HibernateUtil.getSessionFactory().openSession()) {
                // First, show what will be deleted
                Query<SalesOrder> previewQuery = session.createQuery(
                    "FROM SalesOrder o " +
                    "WHERE o.status = 'CANCELLED' " +
                    "AND o.orderdate < :cutoffDate", SalesOrder.class);
                
                previewQuery.setParameter("cutoffDate", cutoffDate);
                List<SalesOrder> toBeDeleted = previewQuery.list();
                
                System.out.println("\n=== Preview of Orders to be Deleted ===");
                System.out.println("Cutoff Date: " + cutoffDateStr);
                System.out.println("CANCELLED orders older than this date will be PERMANENTLY DELETED.");
                System.out.println("-----------------------------------------------------------------");
                System.out.printf("%-10s | %-12s | %-15s | %-12s\n", 
                                "Order ID", "Order Date", "Customer ID", "Warehouse ID");
                System.out.println("-----------------------------------------------------------------");
                
                for (SalesOrder order : toBeDeleted) {
                    System.out.printf("%-10d | %-12s | %-15d | %-12d\n", 
                                     order.getOrderid(), dateFormat.format(order.getOrderdate()),
                                     order.getCustomerid(), order.getWarehouseid());
                }
                
                if (toBeDeleted.isEmpty()) {
                    System.out.println("No CANCELLED orders found older than " + cutoffDateStr);
                    return;
                }
                
                System.out.println("\n" + toBeDeleted.size() + " orders will be PERMANENTLY DELETED.");
                System.out.println("This action cannot be undone!");
                System.out.print("Type 'DELETE' to confirm: ");
                String confirm = scanner.nextLine();
                
                if (confirm.equalsIgnoreCase("DELETE")) {
                    Transaction transaction = session.beginTransaction();
                    
                    // First delete order items (child records)
                    Query<?> deleteItemsQuery = session.createQuery(
                        "DELETE FROM OrderItem i " +
                        "WHERE i.orderid IN (" +
                        "  SELECT o.orderid FROM SalesOrder o " +
                        "  WHERE o.status = 'CANCELLED' " +
                        "  AND o.orderdate < :cutoffDate)");
                    
                    deleteItemsQuery.setParameter("cutoffDate", cutoffDate);
                    int deletedItemsCount = deleteItemsQuery.executeUpdate();
                    
                    // Then delete orders
                    Query<?> deleteOrdersQuery = session.createQuery(
                        "DELETE FROM SalesOrder o " +
                        "WHERE o.status = 'CANCELLED' " +
                        "AND o.orderdate < :cutoffDate");
                    
                    deleteOrdersQuery.setParameter("cutoffDate", cutoffDate);
                    int deletedOrdersCount = deleteOrdersQuery.executeUpdate();
                    
                    transaction.commit();
                    
                    System.out.println("✓ Bulk delete completed successfully!");
                    System.out.println("Deleted " + deletedOrdersCount + " cancelled orders.");
                    System.out.println("Deleted " + deletedItemsCount + " associated order items.");
                    System.out.println("Total " + (deletedOrdersCount + deletedItemsCount) + " records removed.");
                } else {
                    System.out.println("Bulk delete cancelled.");
                }
            }
        } catch (ParseException e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
        }
    }
    
    // ==================== HELPER METHODS ====================
    private static String getMonthName(int month) {
        String[] monthNames = {"January", "February", "March", "April", "May", "June",
                              "July", "August", "September", "October", "November", "December"};
        return (month >= 1 && month <= 12) ? monthNames[month - 1] : "Month " + month;
    }
    
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Please enter a number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return value;
    }
    
    private static double getDoubleInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input. Please enter a decimal number: ");
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine(); // consume newline
        return value;
    }
    
    private static int generateUniqueId(String tableName, String idColumn) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Integer> query = session.createNativeQuery(
                "SELECT COALESCE(MAX(" + idColumn + "), 0) FROM " + tableName, Integer.class);
            Integer maxId = query.uniqueResult();
            return maxId + 1;
        } catch (Exception e) {
            return (int) (System.currentTimeMillis() % 1000000);
        }
    }
}