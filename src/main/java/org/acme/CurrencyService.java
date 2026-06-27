package org.acme;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class CurrencyService {

    @Inject
    CurrencyRepository currencyRepository;

    public String greet(String name) {
        return "xdd" + name;
    }

    public List<Currency> findAll() {
        return currencyRepository.findAll();
    }
}
