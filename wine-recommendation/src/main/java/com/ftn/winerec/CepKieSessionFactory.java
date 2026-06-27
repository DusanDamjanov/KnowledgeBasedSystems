package com.ftn.winerec;

import org.kie.api.KieBase;
import org.kie.api.KieBaseConfiguration;
import org.kie.api.KieServices;
import org.kie.api.conf.EventProcessingOption;
import org.kie.api.io.ResourceType;
import org.kie.api.runtime.KieSession;
import org.kie.api.runtime.KieSessionConfiguration;
import org.kie.api.runtime.conf.ClockTypeOption;
import org.kie.internal.io.ResourceFactory;
import org.kie.internal.utils.KieHelper;

public class CepKieSessionFactory {

    public static KieSession createProfileCepSession() {
        KieServices kieServices = KieServices.Factory.get();

        KieHelper kieHelper = new KieHelper();
        kieHelper.addResource(
                ResourceFactory.newClassPathResource("rules/cep-profile-rules.drl"),
                ResourceType.DRL
        );

        KieBaseConfiguration kieBaseConfiguration = kieServices.newKieBaseConfiguration();
        kieBaseConfiguration.setOption(EventProcessingOption.STREAM);

        KieBase kieBase = kieHelper.build(kieBaseConfiguration);

        KieSessionConfiguration kieSessionConfiguration = kieServices.newKieSessionConfiguration();
        kieSessionConfiguration.setOption(ClockTypeOption.get("pseudo"));

        return kieBase.newKieSession(kieSessionConfiguration, null);
    }

    public static KieSession createPriceAlertCepSession() {
        KieServices kieServices = KieServices.Factory.get();

        KieHelper kieHelper = new KieHelper();
        kieHelper.addResource(
                ResourceFactory.newClassPathResource("rules/cep-price-alert-rules.drl"),
                ResourceType.DRL
        );

        KieBaseConfiguration kieBaseConfiguration = kieServices.newKieBaseConfiguration();
        kieBaseConfiguration.setOption(EventProcessingOption.STREAM);

        KieBase kieBase = kieHelper.build(kieBaseConfiguration);

        KieSessionConfiguration kieSessionConfiguration = kieServices.newKieSessionConfiguration();
        kieSessionConfiguration.setOption(ClockTypeOption.get("pseudo"));

        return kieBase.newKieSession(kieSessionConfiguration, null);
    }
}