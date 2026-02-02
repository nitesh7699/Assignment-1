package org.example;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;

public class Activator implements BundleActivator {

    @Override
    public void start(BundleContext context) throws Exception {
        ServiceReference<?> ref =
                context.getServiceReference(DiscountService.class.getName());

        if (ref != null) {
            DiscountService service =
                    (DiscountService) context.getService(ref);

            double finalAmount = service.applyDiscount(1000);
            System.out.println("Final amount after discount: " + finalAmount);
        }
    }

    @Override
    public void stop(BundleContext context) {
        System.out.println("Consumer stopped");
    }
}
