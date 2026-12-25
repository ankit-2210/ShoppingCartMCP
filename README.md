# 🛒 AI-Powered Shopping Cart MCP Server

An AI-powered Shopping Cart Management System built using **Java, Spring Boot, Spring AI, Model Context Protocol (MCP), and MongoDB**. The application integrates with Claude Desktop, allowing users to interact with shopping cart functionalities through natural language conversations.

Instead of manually calling backend APIs, users can ask Claude to search products, add items to their cart, update quantities, and retrieve cart information using MCP tools exposed by the Spring Boot application.

---

## 🚀 Project Overview

The primary objective of this project is to demonstrate how traditional Spring Boot backend services can be integrated with AI applications using the **Model Context Protocol (MCP)**.

The application follows a modular architecture where Spring Boot exposes backend functionalities as MCP tools. Claude Desktop acts as the AI client, interprets user requests, selects the appropriate tools, and communicates with the backend through MCP.

### Key Highlights

- Developed a standalone MCP server using Spring Boot and Spring AI.
- Integrated Claude Desktop with the Spring Boot application using STDIO transport.
- Exposed product and shopping cart operations as MCP tools.
- Integrated MongoDB for persistent product and cart data storage.
- Enabled natural language interaction with backend services.
- Implemented a modular architecture separating tools, services, repositories, models, and configuration.

---

## 🏗️ System Architecture

The application follows a layered backend architecture with MCP as the communication layer between Claude Desktop and Spring Boot.

```mermaid
flowchart TD
    A["User"] --> B["Claude Desktop<br/>AI Assistant"]
    B <-->|"MCP Protocol - STDIO"| C["Spring Boot MCP Server"]

    C --> D["MCP Tool Layer"]

    D --> E["Product Tools"]
    D --> F["Shopping Cart Tools"]
    D --> G["Inventory Operations"]

    E --> H["Service Layer"]
    F --> H
    G --> H

    H --> I["Repository Layer"]

    I <--> J[("MongoDB")]

    J --> I
    I --> H
    H --> D
    D --> C
    C --> B
    B --> A
```

### Architecture Workflow

1. **User Interaction:** The user enters a natural language request in Claude Desktop.
2. **AI Processing:** Claude interprets the request and identifies the appropriate MCP tool.
3. **MCP Communication:** Claude communicates with the Spring Boot MCP server through STDIO.
4. **Tool Execution:** The MCP tool invokes the corresponding backend service.
5. **Business Logic:** The service processes the request and performs the required validations.
6. **Database Interaction:** The repository layer communicates with MongoDB.
7. **Response Generation:** The result is returned to Claude Desktop through MCP and presented to the user.

---

## ✨ Key Features

### 1. Product Management
- Search products using product IDs or keywords.
- Retrieve product information.
- Explore available products and their details.
- Access product catalog information.

### 2. Shopping Cart Management
- Add products to a shopping cart.
- Retrieve cart items for a particular user.
- Update product quantities.
- Remove products from the cart.
- Calculate cart item subtotals and totals.

### 3. Inventory Management
- Check product stock availability.
- Validate requested quantities against available stock.
- Handle insufficient stock scenarios.

### 4. AI Integration
- Integrated Claude Desktop with a custom Spring Boot MCP server.
- Exposed backend functionalities as AI-accessible tools.
- Enabled natural language interaction with backend services.
- Allowed the AI client to select and invoke relevant tools based on user intent.

---

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming language |
| Spring Boot 3.4.5 | Backend application framework |
| Spring AI 1.0.0 | AI and MCP integration |
| Model Context Protocol | Communication between AI clients and backend tools |
| MongoDB | NoSQL database |
| Spring Data MongoDB | Database integration |
| Maven | Dependency and build management |
| Claude Desktop | AI client for interacting with MCP tools |

---

## 📂 Project Structure

```text
shoppingcartmcp/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── mcp/
│   │   │           │
│   │   │           ├── config/
│   │   │           │   └── McpToolConfig.java
│   │   │           │
│   │   │           ├── model/
│   │   │           │   ├── Product.java
│   │   │           │   └── CartItem.java
│   │   │           │
│   │   │           ├── repository/
│   │   │           │
│   │   │           ├── service/
│   │   │           │
│   │   │           ├── tools/
│   │   │           │   └── ShoppingCartTools.java
│   │   │           │
│   │   │           └── ShoppingcartmcpApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
└── README.md
```

---

## ⚙️ Installation and Setup

### Prerequisites

Make sure the following software is installed:

- Java JDK 21
- Maven
- MongoDB
- Claude Desktop

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/shoppingcartmcp.git

cd shoppingcartmcp
```

### 2. Configure MongoDB

Make sure MongoDB is running locally.

Configure the MongoDB connection in `application.properties`:

```properties
spring.data.mongodb.uri=mongodb://localhost:27017/cart-db
```

### 3. Configure the MCP Server

The application uses STDIO transport to communicate with Claude Desktop.

Add the following configuration to `application.properties`:

```properties
spring.application.name=shoppingcartmcp

spring.ai.mcp.server.type=SYNC
spring.ai.mcp.server.enabled=true
spring.ai.mcp.server.stdio=true
spring.ai.mcp.server.name=shopping-cart-server
spring.ai.mcp.server.version=1.0.0

spring.main.web-application-type=none
spring.main.banner-mode=off
```

**Note:** STDIO transport requires standard output to remain dedicated to MCP protocol communication. Avoid printing application logs or debug messages to standard output.

### 4. Build the Application

```bash
mvn clean package -DskipTests
```

### 5. Run the Application

```bash
java -jar target/shoppingcartmcp-0.0.1-SNAPSHOT.jar
```

Claude Desktop can also launch the application automatically using its MCP configuration.

---

## 🔌 Claude Desktop Integration

To connect the Spring Boot MCP server with Claude Desktop:

### Step 1: Locate the Configuration File

On Windows, open:

```text
%APPDATA%\Claude\claude_desktop_config.json
```

### Step 2: Add MCP Server Configuration

```json
{
  "mcpServers": {
    "shopping-cart": {
      "command": "C:\\Program Files\\Java\\jdk-21\\bin\\java.exe",
      "args": [
        "-jar",
        "C:\\SpringAI\\shoppingcartmcp\\target\\shoppingcartmcp-0.0.1-SNAPSHOT.jar"
      ]
    }
  }
}
```

Update the Java executable and JAR paths according to your local installation.

### Step 3: Restart Claude Desktop

1. Save the configuration file.
2. Completely close Claude Desktop.
3. Restart Claude Desktop.
4. Navigate to Settings → Developer.
5. Verify that the Shopping Cart MCP server is listed and connected.
6. Check the available MCP tools.

---

## 💬 Example AI Interactions

Once connected, users can interact with the shopping cart through natural language.

### Product Search

**Prompt:**

```text
Find an iPhone in the product catalog.
Show its price, product ID, and available stock.
```

### Add Products to Cart

**Prompt:**

```text
Add 2 iPhones to my cart using userId USER-001.
Show the updated cart and calculate the total.
```

### Update Cart

**Prompt:**

```text
Show my current shopping cart.
Update the iPhone quantity to 3.
Calculate the updated cart total.
```

### Remove Products

**Prompt:**

```text
Remove the iPhone from my cart.
Show the remaining cart items.
```

### Stock Validation

**Prompt:**

```text
Check the stock availability of IPHONE-001.
Can I add 25 units to my cart?
```

*Example prompts assume the corresponding MCP tools and backend operations have been implemented.*

---

## 🧠 Understanding Model Context Protocol (MCP)

Model Context Protocol (MCP) is an open protocol that standardizes how AI applications communicate with external tools and data sources.

In this project:

- **MCP Host:** Claude Desktop.
- **MCP Client:** The MCP client integrated into Claude Desktop.
- **MCP Server:** Custom Spring Boot application.
- **MCP Tools:** Product and shopping cart operations exposed by the backend.
- **Transport:** STDIO.

MCP allows the AI client to discover available tools and invoke them with structured arguments without requiring direct database access.

---

## 🎯 Learning Outcomes

Through this project, I explored:

- Building backend applications using Java and Spring Boot.
- Integrating Spring AI with Model Context Protocol.
- Exposing Java methods as MCP tools.
- Connecting external AI clients with custom backend services.
- Working with MongoDB and Spring Data MongoDB.
- Designing modular backend architectures.
- Understanding AI tool calling and natural language-driven workflows.

---

## 🔮 Future Enhancements

- User authentication and authorization using Spring Security and JWT.
- Order creation and order history management.
- Payment gateway integration.
- Coupon and discount management.
- Advanced product recommendation using AI.
- Order confirmation and notification services.
- Deployment using Docker and cloud infrastructure.

---

## 👨‍💻 Author

**Ankit Agarwal**

Java Backend Developer | Spring Boot | Spring AI | AI Integration

---

⭐ If you find this project interesting, feel free to explore the repository and share your feedback.


<img width="1400" height="764" alt="shoppingcartmcp" src="https://github.com/user-attachments/assets/c94a0250-d626-4df4-8408-ecf964f0cc91" />


