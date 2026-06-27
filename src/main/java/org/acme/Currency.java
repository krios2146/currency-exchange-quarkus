package org.acme;

public class Currency {
    public Long id;
    public String code;
    public String fullName;
    public String sign;

    public Currency(Long id, String code, String fullName, String sign) {
        this.id = id;
        this.code = code;
        this.fullName = fullName;
        this.sign = sign;
    }
}
