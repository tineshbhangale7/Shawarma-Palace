# 🌯 Shawarma Palace — Food Ordering System

### 🍽️ An Interactive Desktop Food Ordering Application

**A Java desktop application for customizing shawarma orders using an interactive graphical user interface.**

---

## 📖 Project Overview

**Shawarma Palace** is a desktop-based food ordering application developed using **Java, Swing, and AWT**.

The application provides an interactive graphical interface where users can select a shawarma category, choose a shawarma variety, adjust the spice level, and select additional fillings.

Once the user clicks the **Order** button, the application displays a summary of the selected options in a dialog box.

This project demonstrates how Java can be used to create graphical desktop applications with interactive components and event-driven programming.

> 💡 **Educational Project**
>
> This application is designed for learning Java GUI development and event handling. Orders are displayed locally in a dialog box.

---

## 🎬 Project Demonstration

Watch Shawarma Palace in action, including shawarma selection, spice customization, filling options, and order summary generation.



https://github.com/user-attachments/assets/16d093d6-9c02-4dc6-8d3d-67bc85fcb768



---

## ✨ Key Features

| Feature | Description |
|---|---|
| 🌯 **Shawarma Selection** | Choose from multiple shawarma varieties using a dropdown menu. |
| 🥬 **Vegetarian Selection** | Select Veg or Non Veg using radio buttons. |
| 🌶️ **Spice Customization** | Adjust the spice level using an interactive slider from 1 to 10. |
| 🧀 **Filling Selection** | Choose additional fillings using checkboxes. |
| 🛒 **Order Button** | Generate an order summary by clicking the Order button. |
| 📋 **Order Summary** | Display the selected category, shawarma variety, spice level, and fillings. |
| 🖥️ **Graphical Interface** | Interact with the application through a Java desktop window. |
| 🎨 **Custom Styling** | Uses configured fonts, component sizes, and background colors. |

---

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| ☕ **Java** | Core application programming language |
| 🖥️ **Java Swing** | Creates the graphical user interface |
| 🎨 **Java AWT** | Provides fonts, colors, and container functionality |
| ⚡ **Event Handling** | Responds to user interactions |
| 💻 **IntelliJ IDEA** | Supports Java development and execution |

---

## 🌯 Shawarma Menu

The application includes the following shawarma varieties.

| Menu Item | Description |
|---|---|
| 🍗 **Chicken Shawarma** | Chicken-based shawarma option |
| 🧀 **Paneer Shawarma** | Paneer-based shawarma option |
| 🥬 **Veg Shawarma** | Vegetarian shawarma option |
| 🧀 **Cheese Shawarma** | Cheese shawarma option |
| ⭐ **Special Shawarma** | Special shawarma menu option |

---

## 🌶️ Customization Options

### 🥗 1. Select Category

Users can choose between

- 🥬 **Veg**
- 🍗 **Non Veg**

The radio buttons are grouped using `ButtonGroup`, allowing only one category to be selected at a time.

### 🌯 2. Select Shawarma

A dropdown menu created using `JComboBox` allows users to select a shawarma variety.

### 🌶️ 3. Select Spice Level

A `JSlider` allows users to adjust the spice level.

| Setting | Value |
|---|---|
| **Minimum** | 1 |
| **Maximum** | 10 |
| **Default** | 5 |

### 🧀 4. Select Fillings

Users can select multiple additional fillings.

- 🧀 **Cheese**
- 🥣 **Tandoori Mayo**
- 🌶️ **Mexican Sauce**

Each filling is represented by a `JCheckBox`.

### 🛒 5. Place Order

Clicking the **Order** button collects the current selections and displays the order summary in a message dialog.

---

## 🏗️ Application Architecture

The application follows a simple event-driven desktop architecture.

```text
┌───────────────────────────────────┐
│       Shawarma Palace GUI         │
│          Java Swing               │
└─────────────────┬─────────────────┘
                  │
                  ▼
┌───────────────────────────────────┐
│         User Selections           │
│                                   │
│  • Category                       │
│  • Shawarma Variety               │
│  • Spice Level                    │
│  • Fillings                       │
└─────────────────┬─────────────────┘
                  │
                  ▼
┌───────────────────────────────────┐
│          Order Button            │
│         Action Listener           │
└─────────────────┬─────────────────┘
                  │
                  ▼
┌───────────────────────────────────┐
│       Order Summary Dialog       │
│          JOptionPane             │
└───────────────────────────────────┘
```

---

## ⚙️ How the Application Works

### 🖥️ Step 1 — Initialize the Interface

The application creates a desktop window using `JFrame`.

Labels, radio buttons, dropdown menus, sliders, checkboxes, and the Order button are added to the window.

### 🥬 Step 2 — Collect Category Selection

The application checks whether the user has selected Veg or Non Veg.

### 🌯 Step 3 — Read the Shawarma Selection

The selected shawarma variety is retrieved from the `JComboBox`.

### 🌶️ Step 4 — Read the Spice Level

The application retrieves the current value of the `JSlider`.

### 🧀 Step 5 — Check Additional Fillings

The application checks which filling checkboxes are selected.

### 📋 Step 6 — Display the Order Summary

An action listener collects the selected values when the Order button is clicked.

The application displays the resulting summary using `JOptionPane.showMessageDialog()`.

---

## 🧩 Java Components Used

| Component | Purpose |
|---|---|
| `JFrame` | Creates the main application window |
| `JLabel` | Displays headings and instructions |
| `JRadioButton` | Provides category selection |
| `ButtonGroup` | Groups the category radio buttons |
| `JComboBox` | Displays the shawarma dropdown menu |
| `JSlider` | Controls the spice level |
| `JCheckBox` | Allows multiple filling selections |
| `JButton` | Provides the Order button |
| `JOptionPane` | Displays the order summary |
| `Font` | Controls font family, style, and size |
| `Color` | Sets the background color |
| `ActionListener` | Handles the Order button action |

---

## 💻 Programming Concepts Demonstrated

### ☕ Object-Oriented Programming

The application uses Java classes and objects to organize the interface.

### 🖥️ GUI Development

Java Swing components create the interactive desktop interface.

### ⚡ Event-Driven Programming

The Order button uses an action listener to respond to user clicks.

### 🔀 Conditional Statements

Conditional statements check the selected category and fillings.

### 📝 String Manipulation

The application combines selected values into a readable order summary.

### 📦 Arrays

A string array stores the available shawarma varieties for the dropdown menu.

---

## 📂 Project Structure

```text
Shawarma Palace/
│
├── src/
│   ├── Main.java
│   └── Shawarma.java
│
└── README.md
```

### 📁 File Responsibilities

| File | Description |
|---|---|
| 📄 `Shawarma.java` | Contains the Shawarma Palace GUI, menu options, order selection, and application entry class. |
| 📄 `Main.java` | Contains a separate introductory Java program. |
| 📝 `README.md` | Provides project documentation and setup instructions. |

---

## 🚀 Installation and Setup

Follow these steps to run Shawarma Palace locally.

### 📋 Requirements

| Requirement | Purpose |
|---|---|
| ☕ **Java Development Kit (JDK)** | Compiles and runs the application |
| 💻 **IntelliJ IDEA** | Optional IDE for running the project |
| ⌨️ **Terminal** | Optional command-line execution |

### 1️⃣ Open the Project

Download the project files and open the folder in IntelliJ IDEA or your preferred Java editor.

### 2️⃣ Configure Java

Make sure a JDK is installed and configured.

Check the installation with

```bash
java -version
```

### 3️⃣ Set the Entry Point

For compatibility with standard Java installations, update the entry method in `Shawarma.java` to

```java
class ShawarmaPalace {
    public static void main(String[] args) {
        new Shawarma();
    }
}
```

### 4️⃣ Run in IntelliJ IDEA

1. Open `Shawarma.java`.
2. Locate the `ShawarmaPalace` class.
3. Click the green **Run** button beside its main method.
4. The Shawarma Palace window will open.

---

## ⌨️ Run Using the Terminal

Open a terminal in the `src` folder.

After updating the main method as shown above, compile the source file.

```bash
javac Shawarma.java
```

Run the application.

```bash
java ShawarmaPalace
```

The graphical application window should appear.

---

## 🎮 How to Use

1. 🥬 Select **Veg** or **Non Veg**.
2. 🌯 Choose a shawarma variety from the dropdown.
3. 🌶️ Adjust the spice level using the slider.
4. 🧀 Select any additional fillings.
5. 🛒 Click **Order**.
6. 📋 Review the order summary in the dialog box.

### 🧾 Example Order Summary

```text
Veg
Paneer Shawarma
Spicyness level : 5
Cheese
Tandoori Mayo
```

---

## 🎨 Interface Design

The application uses a desktop window with a configured size of **800 × 550 pixels**.

The interface includes

- **Application Heading** — Displays Shawarma King.
- **Category Selection** — Provides Veg and Non Veg radio buttons.
- **Menu Dropdown** — Displays available shawarma varieties.
- **Spice Slider** — Allows selection of a spice level.
- **Filling Checkboxes** — Supports multiple filling selections.
- **Order Button** — Opens the order summary dialog.
- **Background Styling** — Uses a yellow background and Calibri fonts.

---

## 🔧 Customization

### 🌯 Add More Menu Items

Update the `menu` array in `Shawarma.java`.

```java
String[] menu = {
    "Chicken Shawarma",
    "Paneer Shawarma",
    "Veg Shawarma",
    "Cheese Shawarma",
    "Special Shawarma"
};
```

### 🌶️ Change the Spice Range

Modify the slider configuration.

```java
JSlider s1 = new JSlider(1, 10, 5);
```

### 🎨 Change the Background Color

Modify the RGB values.

```java
c.setBackground(new Color(255, 255, 80));
```

### 🧀 Add More Fillings

Create additional checkboxes using `JCheckBox` and include their values in the order summary logic.

---

## 🎯 Learning Outcomes

Building this project helped me practice

- ☕ **Java Programming** — Working with classes, objects, and methods.
- 🖥️ **Java Swing** — Developing graphical desktop interfaces.
- 🎨 **Java AWT** — Managing fonts, colors, and containers.
- ⚡ **Event Handling** — Responding to button clicks.
- 🔀 **Conditional Logic** — Processing user selections.
- 📦 **Arrays** — Managing menu options.
- 📝 **String Handling** — Generating readable order summaries.
- 🛠️ **GUI Design** — Arranging interactive components.

---

## 🚀 Future Improvements

Possible enhancements include

| Improvement | Description |
|---|---|
| 💰 **Price Calculation** | Calculate prices based on menu items and fillings. |
| 🛒 **Shopping Cart** | Allow users to add multiple items to an order. |
| 🔄 **Reset Button** | Clear selected options after an order. |
| ✅ **Input Validation** | Require a category selection before submitting. |
| 📋 **Order History** | Store previous order summaries. |
| 🗄️ **Database Integration** | Save orders using a database. |
| 🎨 **Modern Interface** | Improve the layout and visual styling. |
| 📱 **Web Version** | Develop a browser-based interface using web technologies. |

---

## 💡 Project Highlights

- **Interactive Interface** — Provides multiple controls for customizing orders.
- **Flexible Selection** — Supports different shawarma varieties and fillings.
- **Event Handling** — Generates an order summary when the button is clicked.
- **Lightweight Application** — Uses standard Java desktop libraries.
- **Educational Value** — Demonstrates practical GUI programming concepts.

---

## 👨‍💻 Author

**Tinesh Bhangale**

**Project** — Shawarma Palace

**Technologies** — Java, Swing, and AWT

**Project Type** — Desktop Food Ordering Application

---

## 💜 Thank You

Thank you for exploring **Shawarma Palace**!

This project represents my learning journey in Java GUI development, event handling, and interactive application design.

⭐ If you find this project useful, consider giving the repository a star.

---

**🌯 Shawarma Palace**

*Built with Java Swing and AWT.*
