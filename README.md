🚀 Craft Microservices: Customer & Order SystemA Spring Boot microservices monorepo demonstrating Service Discovery with Eureka, Inter-service Communication via Load-Balanced RestTemplate, and MongoDB persistence.🏗️ Project StructureThis is a Maven monorepo containing three modules:eureka-server: The Service Registry (Port: 8761)order-service: Manages product orders (Port: 8081)customer-service: Manages customers and orchestrates order creation (Port: 8080)🛠️ PrerequisitesJava 17 or higherMaven 3.8+MongoDB running locally on mongodb://localhost:27017🚦 Startup SequenceTo ensure proper service registration, follow this exact order:Start Eureka ServerNavigate to eureka-server and run: mvn spring-boot:runVerify at: http://localhost:8761Start Order ServiceNavigate to order-service and run: mvn spring-boot:runStart Customer ServiceNavigate to customer-service and run: mvn spring-boot:runNote: Both services should appear in the Eureka Dashboard under Instances currently registered.💾 Database ConfigurationEach service connects to its own dedicated MongoDB database:ServiceDatabaseCollectionOrder Serviceorders_databaseordersCustomer Servicecustomer_dbcustomer📡 API Endpoints & Testing1. Create a CustomerPOST http://localhost:8080/api/customersJSON{
    "name": "Hara Semay",
    "email": "hsy@craft.com"
}
2. Create an Order DirectlyPOST http://localhost:8081/api/ordersJSON{
    "customerId": "PASTE_CUSTOMER_ID_HERE",
    "product": "Tablet",
    "amount": 10
}
3. Inter-Service: Create Order via Customer ServiceThis endpoint uses RestTemplate with @LoadBalanced to communicate with order-service via its logical name.POST http://localhost:8080/api/customers/{customerId}/ordersJSON{
    "product": "Smart Phone",
    "amount": 45
}
🔗 Implementation Details: Inter-Service CommunicationThe Customer Service communicates with the Order Service using the service name registered in Eureka.The Load Balanced Bean:Java@Bean
@LoadBalanced
public RestTemplate restTemplate() {
    return new RestTemplate();
}
The Internal Call:Java// Logic inside CustomerController
String url = "http://order-service/api/orders"; 
restTemplate.postForObject(url, orderRequest, OrderResponse.class);
🔍 VerificationEureka: Check http://localhost:8761 to see CUSTOMER-SERVICE and ORDER-SERVICE status.MongoDB: Use MongoDB Compass or Shell to verify:use orders_database -> db.orders.find()use customer_db -> db.customer.find()
