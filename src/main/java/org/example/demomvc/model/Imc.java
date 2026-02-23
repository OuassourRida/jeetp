package org.example.demomvc.model;

public class Imc {
double poid ;
double taille;
String email ;

    public Imc(double poid, double taille) {
        this.poid = poid;
        this.taille = taille;
    }

    public Imc() {
    }
public double calImc(){
        return (poid/Math.pow(taille,2));
}
    public double getPoid() {
        return poid;
    }

    public void setPoid(double poid) {
        this.poid = poid;
    }

    public double getTaille() {
        return taille;
    }

    public void setTaille(double taille) {
        this.taille = taille;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
