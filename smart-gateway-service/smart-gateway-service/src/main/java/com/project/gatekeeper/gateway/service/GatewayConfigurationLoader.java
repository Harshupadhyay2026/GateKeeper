package com.project.gatekeeper.gateway.service;

import com.project.gatekeeper.gateway.client.ManagementApiClient;
import com.project.gatekeeper.gateway.responseDto.GatewayRoute;
import org.apache.catalina.Manager;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GatewayConfigurationLoader implements ApplicationRunner {

    private final ManagementApiClient managementApiClient;

    public GatewayConfigurationLoader(ManagementApiClient managementApiClient) {
        this.managementApiClient = managementApiClient;
    }
    @Override
    public void run(ApplicationArguments arguments) throws Exception {

        refresh();
    }
      public void refresh(){
          List<GatewayRoute> routes = managementApiClient.fetchActiveRoutes();

          //demo
          for(GatewayRoute route: routes){
              System.out.println("route: " + route.getTargetPathPrefix() );
          }
        }

}

