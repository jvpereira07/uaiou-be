package com.uaiou.backend.domain.entities.business.deliveryPerson.driverLicense;


import java.util.Objects;

public final class DriverLicense {

    private static final int LENGTH = 11;

    private final String value;

    public DriverLicense(String value) {

        Objects.requireNonNull(
                value,
                "CNH cannot be null."
        );

        String normalized =
                normalize(value);

        validate(normalized);

        this.value = normalized;
    }

    public static DriverLicense of(String value) {
        return new DriverLicense(value);
    }

    private String normalize(String value) {

        StringBuilder result =
                new StringBuilder();

        for(char c : value.toCharArray()){

            if(Character.isDigit(c)){
                result.append(c);
            }
        }

        return result.toString();
    }

    private void validate(String cnh){

        if(cnh.length() != LENGTH){
            throw new IllegalArgumentException(
                    "CNH must have 11 digits."
            );
        }

        // evita 11111111111, 22222222222...
        if(cnh.chars().distinct().count() == 1){
            throw new IllegalArgumentException(
                    "invalid CNH."
            );
        }

        if(!isValidCNH(cnh)){
            throw new IllegalArgumentException(
                    "invalid CNH."
            );
        }
    }

    private boolean isValidCNH(String cnh){

        int sum = 0;

        for(int i = 0, weight = 9;
            i < 9;
            i++, weight--){

            sum +=
                    (cnh.charAt(i)-'0')
                            * weight;
        }

        int firstDigit = sum % 11;
        int discount = 0;

        if(firstDigit == 10){
            firstDigit = 0;
            discount = 2;
        }

        sum = 0;

        for(int i = 0, weight = 1;
            i < 9;
            i++, weight++){

            sum +=
                    (cnh.charAt(i)-'0')
                            * weight;
        }

        int secondDigit =
                (sum % 11);

        if(secondDigit == 10){
            secondDigit = 0;
        }

        secondDigit -= discount;

        if(secondDigit < 0){
            secondDigit += 11;
        }

        return firstDigit ==
                (cnh.charAt(9)-'0')
                &&
                secondDigit ==
                        (cnh.charAt(10)-'0');
    }

    public String value(){
        return value;
    }

    public String formatted(){

        return value.substring(0,3)
                + " "
                + value.substring(3,6)
                + " "
                + value.substring(6,11);
    }

    @Override
    public boolean equals(Object o){

        if(this == o)
            return true;

        if(!(o instanceof DriverLicense other))
            return false;

        return value.equals(other.value);
    }

    @Override
    public int hashCode(){
        return Objects.hash(value);
    }

    @Override
    public String toString(){
        return formatted();
    }
}
