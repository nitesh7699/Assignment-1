package org.example;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;

public class Activator implements BundleActivator {

    private ServiceRegistration<?> registration;

    @Override
    public void start(BundleContext context) {
        registration = context.registerService(
                DiscountService.class.getName(),
                new FivePercentDiscountService(),
                null
        );
        System.out.println("5% Discount Service registered");
    }

    @Override
    public void stop(BundleContext context) {
        registration.unregister();
    }
}
