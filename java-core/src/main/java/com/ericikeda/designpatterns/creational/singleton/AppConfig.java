package com.ericikeda.designpatterns.creational.singleton;

/**
 * Exemplo do padrão Singleton usando a técnica Initialization-on-demand holder.
 *
 * A classe interna só é carregada quando getInstance() é chamado pela primeira vez.
 * A inicialização de classes pela JVM garante segurança entre múltiplas threads.
 */
public final class AppConfig {

    private final String applicationName;

    private AppConfig() {
        this.applicationName = "Java Design Patterns";
    }

    private static class InstanceHolder {
        private static final AppConfig INSTANCE = new AppConfig();
    }

    public static AppConfig getInstance() {
        return InstanceHolder.INSTANCE;
    }

    public String getApplicationName() {
        return applicationName;
    }
}
