package com.example;

@Route("")
@PageTitle("Main View")

public class MainView extends VerticalLayout {
    public MainView() {
        add(new H1("Hello, Vaadin with Spring Boot!"));
    }
}