package com.ericikeda.designpatterns;

import com.ericikeda.designpatterns.behavioral.strategy.CheckoutService;
import com.ericikeda.designpatterns.behavioral.strategy.PercentageDiscount;
import com.ericikeda.designpatterns.creational.singleton.AppConfig;
import com.ericikeda.designpatterns.structural.facade.AudioSystem;
import com.ericikeda.designpatterns.structural.facade.HomeTheaterFacade;
import com.ericikeda.designpatterns.structural.facade.Projector;
import com.ericikeda.designpatterns.structural.facade.StreamingPlayer;

import java.math.BigDecimal;

/**
 * Executa exemplos simples dos padrões implementados no módulo java-core.
 */
public class PatternExamples {

    public static void main(String[] args) {
        System.out.println("=== SINGLETON ===");
        System.out.println("Aplicação: " + AppConfig.getInstance().getApplicationName());
        System.out.println("Instância compartilhada: "
                + (AppConfig.getInstance() == AppConfig.getInstance()));

        System.out.println("\n=== STRATEGY ===");
        CheckoutService checkout = new CheckoutService(
                new PercentageDiscount(new BigDecimal("10"))
        );
        System.out.println("Total com 10% de desconto: R$ "
                + checkout.calculateFinalPrice(new BigDecimal("250.00")));

        System.out.println("\n=== FACADE ===");
        HomeTheaterFacade homeTheater = new HomeTheaterFacade(
                new AudioSystem(),
                new Projector(),
                new StreamingPlayer()
        );
        System.out.println(homeTheater.watchMovie("Interestelar"));
        System.out.println(homeTheater.endMovie());
    }
}
