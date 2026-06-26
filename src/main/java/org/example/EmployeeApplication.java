package org.example;

import io.dropwizard.Application;
import io.dropwizard.setup.Bootstrap;
import io.dropwizard.setup.Environment;
import org.example.resource.EmployeeResource;

public class EmployeeApplication extends Application<EmployeeConfiguration> {
    public static void main(String[] args) throws Exception {
        new EmployeeApplication().run(args);
    }
    @Override
    public void initialize(Bootstrap<EmployeeConfiguration> bootstrap) {

    }

    @Override
    public void run(EmployeeConfiguration configuration, Environment environment) throws Exception {
        environment.jersey().register(new EmployeeResource());

        System.out.println("Employee Dropwizard App Started");
    }
}
