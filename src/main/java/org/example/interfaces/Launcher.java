package org.example.interfaces;

import javafx.application.Application;

/**
Clase lanzadora de la aplicación.
<p>
Se utiliza para poder ejecutar la aplicación JavaFX desde un JAR sin
problemas de módulos, delegando el arranque real en {@link AppG1}.
</p>*/
public class Launcher {
    public static void main(String[] args) {
        Application.launch(AppG1.class, args);}
}