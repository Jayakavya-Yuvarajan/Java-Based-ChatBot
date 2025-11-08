package com.chatbot;

import java.io.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ChatbotServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        @SuppressWarnings("unchecked")
        List<String[]> chatHistory = (List<String[]>) session.getAttribute("chatHistory");
        if (chatHistory == null) chatHistory = new ArrayList<>();
        String userMessage = request.getParameter("message");
        if (userMessage != null && !userMessage.trim().isEmpty()) {
            String botReply = getBotReply(userMessage);
            chatHistory.add(new String[]{"user", userMessage});
            chatHistory.add(new String[]{"bot", botReply});
        }
        session.setAttribute("chatHistory", chatHistory);
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    private String getBotReply(String msg) {
        if (msg == null) return "Sorry, I didn't get your question.";
        String normalizedMsg = msg.toLowerCase().trim();

        // What is Java? / Define Java
        if (normalizedMsg.contains("what is java") ||
            normalizedMsg.contains("define java") ||
            normalizedMsg.contains("java meaning") ||
            normalizedMsg.contains("java explain") ||
            normalizedMsg.contains("introduction to java")) {
            return "Java is a high-level, object-oriented programming language created by Sun Microsystems in 1995. It is platform-independent thanks to the Java Virtual Machine (JVM), and widely used for applications ranging from enterprise systems to Android apps.";
        }

        // How does Java run
        if (normalizedMsg.contains("how java runs") ||
            normalizedMsg.contains("how to run java") ||
            normalizedMsg.contains("java execution process") ||
            normalizedMsg.contains("java workflow") ||
            normalizedMsg.contains("java compiler")) {
            return "Java code is compiled into bytecode files (.class), which are then executed by the JVM (Java Virtual Machine). This abstraction allows Java programs to run identically on any device with a JVM, ensuring portability.";
        }

        // Main features of Java
        if (normalizedMsg.contains("main features of java") ||
            normalizedMsg.contains("java key features") ||
            normalizedMsg.contains("java properties") ||
            normalizedMsg.contains("advantages of java")) {
            return "The main features of Java are: Object-Oriented, Platform Independent, Robust, Secure, Multithreaded, Distributed, and High Performance.";
        }

        // OOPs / Object-Oriented Programming in Java
        if (normalizedMsg.contains("oops") ||
            normalizedMsg.contains("object oriented programming") ||
            normalizedMsg.contains("oop concepts in java") ||
            normalizedMsg.contains("java oop") ||
            normalizedMsg.contains("object oriented features")) {
            return "OOPs in Java stands for Object-Oriented Programming System. It means organizing code into reusable objects, each with its state (fields) and behavior (methods), enabling modular and maintainable software development.";
        }

        // JVM / JDK / JRE
        if (normalizedMsg.contains("what is jvm") ||
            normalizedMsg.contains("define jvm") ||
            normalizedMsg.contains("jvm in java") ||
            normalizedMsg.contains("java virtual machine")) {
            return "JVM stands for Java Virtual Machine. It is an abstract machine that enables your Java programs to run on any device or operating system by interpreting compiled Java bytecode.";
        }
        if (normalizedMsg.contains("what is jdk") ||
            normalizedMsg.contains("define jdk") ||
            normalizedMsg.contains("jdk in java") ||
            normalizedMsg.contains("java development kit")) {
            return "JDK stands for Java Development Kit. It is a software development kit required to develop Java applications and applets. It includes JRE, a compiler, debugger, and other tools.";
        }
        if (normalizedMsg.contains("what is jre") ||
            normalizedMsg.contains("define jre") ||
            normalizedMsg.contains("jre in java") ||
            normalizedMsg.contains("java runtime environment")) {
            return "JRE stands for Java Runtime Environment. It is a set of software tools for the development of Java applications, providing JVM, core libraries, and other components to run Java applications.";
        }

        // Typecasting in Java
        if (normalizedMsg.contains("what is typecasting") ||
            normalizedMsg.contains("typecasting in java") ||
            normalizedMsg.contains("convert type java")) {
            return "Typecasting is the process of converting a variable from one type to another. In Java, there is implicit (widening) and explicit (narrowing) casting between primitive types.";
        }

        // Array in Java
        if (normalizedMsg.contains("declare array in java") ||
            normalizedMsg.contains("array in java") ||
            normalizedMsg.contains("java array syntax")) {
            return "Arrays in Java are used to store multiple values of the same type. Example: int[] myIntArray = new int[10]; creates an array of 10 integers.";
        }

        // Constructor in Java
        if (normalizedMsg.contains("what is constructor") ||
            normalizedMsg.contains("constructor in java") ||
            normalizedMsg.contains("java constructor")) {
            return "A constructor in Java is a block of code that is called when an instance of an object is created. It has the same name as the class and no return type.";
        }

        // Method Overloading
        if (normalizedMsg.contains("method overloading") ||
            normalizedMsg.contains("overloading in java") ||
            normalizedMsg.contains("java method same name")) {
            return "Method overloading in Java allows a class to have more than one method with the same name, differing by parameter lists. It is a form of compile-time polymorphism.";
        }

        // Package in Java
        if (normalizedMsg.contains("what is package") ||
            normalizedMsg.contains("package in java") ||
            normalizedMsg.contains("java package")) {
            return "A package in Java is a namespace that organizes a set of related classes and interfaces. It helps in preventing naming conflicts and makes searching/locating classes easier.";
        }

        // NLP in Java
        if (normalizedMsg.contains("nlp in java") ||
            normalizedMsg.contains("define nlp in java") ||
            normalizedMsg.contains("what is nlp")) {
            return "NLP (Natural Language Processing) in Java refers to using libraries such as Apache OpenNLP or Stanford CoreNLP to process and analyze human language data, such as text for tokenization, tagging, sentiment analysis, and more.";
        }

// Is Java platform-independent?
if (normalizedMsg.contains("platform independent") ||
    normalizedMsg.contains("java independent platform") ||
    normalizedMsg.contains("java everywhere") ||
    normalizedMsg.contains("java portability")) {
    return "Java is platform-independent because its compiled bytecode can run on any device that has a Java Virtual Machine (JVM), allowing 'write once, run anywhere.'";
}

// What is JIT compiler? / Just-In-Time compiler
if (normalizedMsg.contains("jit compiler") ||
    normalizedMsg.contains("just in time compiler") ||
    normalizedMsg.contains("java jit")) {
    return "JIT (Just-In-Time) compiler in Java improves performance by compiling bytecode into native machine code at runtime, which helps speed up execution.";
}

// What are variables in Java?
if (normalizedMsg.contains("variables in java") ||
    normalizedMsg.contains("java variable") ||
    normalizedMsg.contains("how to declare variable") ||
    normalizedMsg.contains("variable types java")) {
    return "Variables in Java are containers for data values. Each must be declared with a type, such as int, double, char—Java checks types at compile time.";
}

// What is main method in Java?
if (normalizedMsg.contains("main method") ||
    normalizedMsg.contains("public static void main") ||
    normalizedMsg.contains("java entry point") ||
    normalizedMsg.contains("main function java")) {
    return "The main method in Java is 'public static void main(String[] args)'. It is the entry point for program execution.";
}

// What are literals in Java?
if (normalizedMsg.contains("literals in java") ||
    normalizedMsg.contains("java constant value") ||
    normalizedMsg.contains("fixed value java")) {
    return "Literals are fixed values assigned to variables, like 10, 'A', 3.14, or \"Hello\" in Java.";
}

// What are operators in Java?
if (normalizedMsg.contains("operators in java") ||
    normalizedMsg.contains("java arithmetic operator") ||
    normalizedMsg.contains("java relational operator")) {
    return "Operators in Java perform operations on variables and values. Examples include +, -, *, /, ==, !=, >, <, &&, ||, !.";
}

// What are data types in Java?
if (normalizedMsg.contains("data types in java") ||
    normalizedMsg.contains("primitive types java") ||
    normalizedMsg.contains("reference types java")) {
    return "Java has primitive types like int, double, char, boolean, and reference types like arrays and objects.";
}

// What is a class/ object in Java?
if (normalizedMsg.contains("class in java") ||
    normalizedMsg.contains("object in java") ||
    normalizedMsg.contains("java class structure") ||
    normalizedMsg.contains("instance of class java")) {
    return "A class is a blueprint for objects. An object is an instance of a class, having fields (state) and methods (behavior).";
}

// What is inheritance in Java?
if (normalizedMsg.contains("inheritance in java") ||
    normalizedMsg.contains("java inheritance") ||
    normalizedMsg.contains("parent child class java")) {
    return "Inheritance lets one Java class acquire properties and methods from another. It promotes code reuse and hierarchical classification.";
}

// What is polymorphism in Java?
if (normalizedMsg.contains("polymorphism in java") ||
    normalizedMsg.contains("java polymorphism") ||
    normalizedMsg.contains("method overriding java")) {
    return "Polymorphism allows Java objects to take many forms. It enables methods to behave differently based on the object calling them, mainly through method overriding.";
}

// What is encapsulation in Java?
if (normalizedMsg.contains("encapsulation in java") ||
    normalizedMsg.contains("java encapsulation") ||
    normalizedMsg.contains("data hiding java")) {
    return "Encapsulation is the bundling of data and methods within a class, restricting direct access from outside and ensuring controlled modification.";
}

// What is abstraction in Java?
if (normalizedMsg.contains("abstraction in java") ||
    normalizedMsg.contains("abstract class java") ||
    normalizedMsg.contains("abstract method java")) {
    return "Abstraction in Java means hiding complex implementation and only showing essential features. Achieved via abstract classes and interfaces.";
}

// What is interface in Java?
if (normalizedMsg.contains("interface in java") ||
    normalizedMsg.contains("java interface usage") ||
    normalizedMsg.contains("implement interface java")) {
    return "An interface in Java is a contract that defines methods without implementation. Classes implement interfaces to share behavior.";
}

// What is static keyword in Java?
if (normalizedMsg.contains("static in java") ||
    normalizedMsg.contains("java static method") ||
    normalizedMsg.contains("static variable java")) {
    return "The static keyword in Java is used for variables and methods that belong to the class, not to specific objects.";
}

// What is final keyword in Java?
if (normalizedMsg.contains("final in java") ||
    normalizedMsg.contains("java final variable") ||
    normalizedMsg.contains("final class java")) {
    return "The final keyword in Java can be used with variables, methods, or classes to prevent modification, overriding, or inheritance.";
}

        // Common greetings and fallback
        if (normalizedMsg.contains("hi") || normalizedMsg.contains("hello"))
            return "Hello! How can I assist you today?";
        if (normalizedMsg.contains("how are you"))
            return "I'm just a bot, but I'm good! How are you?";
        if (normalizedMsg.contains("bye"))
            return "Goodbye! Have a great day!";

        return "Sorry, I don't understand yet.";
    }
}