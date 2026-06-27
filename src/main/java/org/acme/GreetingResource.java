package org.acme;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/currencies")
public class GreetingResource {

    @Inject
    CurrencyService service;
    @Inject
    ObjectMapper objectMapper;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/{name}")
    public String hello(String name) {
        return service.greet(name);
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Currency> findAll() {
        return service.findAll();
    }
}
